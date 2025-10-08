package qr1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import lq1.y;

/* loaded from: classes14.dex */
public final /* synthetic */ class e$$p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f339295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f339296e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f339297f;

    public /* synthetic */ e$$p(e eVar, WeakReference weakReference, y yVar) {
        this.f339295d = eVar;
        this.f339296e = weakReference;
        this.f339297f = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        e eVar = this.f339295d;
        eVar.getClass();
        WeakReference weakReference = this.f339296e;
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
        bs1.b bVar = eVar.f339252g;
        bVar.a();
        bVar.a();
        boolean zB = bVar.b(view);
        List list = bVar.f17721a;
        int i16 = bVar.f17722b;
        if (zB) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                WeakReference weakReference2 = (WeakReference) it.next();
                if (weakReference2 != null && weakReference2.get() == view) {
                    it.remove();
                }
            }
            if (view.getTag(i16) != null) {
                view.setTag(i16, null);
            }
        }
        view.setTag(i16, this.f339297f);
        ((ArrayList) list).add(new WeakReference(view));
        eVar.ma(view);
        eVar.ya(1, 0L);
    }
}
