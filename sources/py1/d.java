package py1;

import ah0.v;
import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes11.dex */
public final class d implements s45.c {

    /* renamed from: b, reason: collision with root package name */
    public static final d f331822b = new d();

    @Override // s45.c
    public void a(s75.l result) {
        kotlin.jvm.internal.o.g(result, "result");
        v.J(null, new c(result));
    }

    @Override // s45.c
    public void b(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        try {
            x3.h(new b(activity, System.nanoTime(), 6));
        } catch (Throwable th6) {
            m2.n("ActivityStartReportHelper", th6, "handleActivityOnCreate err", new Object[0]);
        }
    }
}
