package wa0;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import ph5.n0;

@cv4.b
/* loaded from: classes.dex */
public final class f0 extends bv4.w implements h94.z {

    /* renamed from: d, reason: collision with root package name */
    public final Set f390051d = Collections.synchronizedSet(new LinkedHashSet());

    /* renamed from: e, reason: collision with root package name */
    public boolean f390052e;

    public Context aa() {
        Set set = this.f390051d;
        kotlin.jvm.internal.o.d(set);
        Activity activity = (Activity) n0.h0(set);
        if (activity != null) {
            return activity;
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }
}
