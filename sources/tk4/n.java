package tk4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f365262d;

    public n(q qVar) {
        this.f365262d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f365262d;
        d dVar = qVar.f365273b;
        if (dVar != null) {
            kotlin.jvm.internal.o.d(dVar);
            if (dVar.f365232a.f247396a instanceof Activity) {
                m2.j(qVar.f365272a, "startKeepScreenOn", null);
                try {
                    d dVar2 = qVar.f365273b;
                    kotlin.jvm.internal.o.d(dVar2);
                    Context context = dVar2.f365232a.f247396a;
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    ((Activity) context).getWindow().addFlags(128);
                } catch (Exception e16) {
                    m2.e(qVar.f365272a, "startKeepScreenOn exception", e16);
                }
            }
        }
    }
}
