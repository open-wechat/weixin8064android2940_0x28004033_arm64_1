package qr1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final /* synthetic */ class e$$j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f339282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f339283e;

    public /* synthetic */ e$$j(e eVar, WeakReference weakReference) {
        this.f339282d = eVar;
        this.f339283e = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        e eVar = this.f339282d;
        eVar.getClass();
        WeakReference weakReference = this.f339283e;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        bs1.a aVar = eVar.f339250e;
        if (aVar.contains(view)) {
            return;
        }
        Number number = (Number) ((HashMap) eVar.f339257o).get(br1.a.m(view));
        if (number != null && number.intValue() > 50) {
            m2.e("Amoeba.ViewExposeMonitor", "viewId : %s add too much, please check or contact enricwu!", br1.a.m(view));
            if (zr1.a.j() && !ym5.a.b(eVar.f339268z, br1.a.m(view))) {
                nh5.a.h(String.format("viewId : %s add too much, please check or contact enricwu!", br1.a.m(view)));
                throw null;
            }
            eVar.Ba(br1.a.m(view));
        }
        aVar.add(view);
        eVar.ma(view);
        eVar.ya(1, 0L);
    }
}
