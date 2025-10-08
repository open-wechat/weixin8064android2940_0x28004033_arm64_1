package m83;

import android.content.Context;
import android.os.SystemClock;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import r53.i3;

/* loaded from: classes13.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f303533d;

    /* renamed from: e */
    public final /* synthetic */ String f303534e;

    public w(z zVar, String str) {
        this.f303533d = zVar;
        this.f303534e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f303533d;
        RelativeLayout relativeLayout = zVar.f303549a;
        StringBuilder sb6 = new StringBuilder();
        Context context = zVar.f303558j;
        Long lValueOf = null;
        sb6.append(context != null ? context.getString(R.string.b6r) : null);
        sb6.append(',');
        o3 o3VarFa = ((u1) ((i3) rg0.j1.s(i3.class))).fa();
        String str = this.f303534e;
        d3 d3VarN = o3VarFa.n(str, true);
        sb6.append(d3VarN != null ? d3VarN.S0() : null);
        relativeLayout.setContentDescription(sb6.toString());
        if (kotlin.jvm.internal.o.b(zVar.f303556h, str)) {
            return;
        }
        if (str != null) {
            boolean z16 = x8.f182599a;
            lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
        }
        zVar.f303557i = lValueOf;
        zVar.f303555g = str;
        zVar.f303556h = str;
        zVar.f303557i = Long.valueOf(SystemClock.elapsedRealtime());
    }
}
