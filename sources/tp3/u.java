package tp3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.o7;

/* loaded from: classes.dex */
public final class u implements oq4.k {
    @Override // oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        if (intent == null) {
            return false;
        }
        ComponentName component = intent.getComponent();
        if (!kotlin.jvm.internal.o.b("com.tencent.mm.ui.LauncherUI", component != null ? component.getClassName() : null)) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("intercept jump launcherUI called context:");
        sb6.append(context);
        sb6.append(" intent:");
        sb6.append(intent);
        sb6.append(" stack:");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.SwitchAccountActivityInterceptor", sb6.toString(), null);
        return false;
    }
}
