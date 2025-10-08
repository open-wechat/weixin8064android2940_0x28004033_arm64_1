package cb1;

import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public final class j implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d */
    public final /* synthetic */ v f21563d;

    /* renamed from: e */
    public final /* synthetic */ l f21564e;

    public j(v vVar, l lVar) {
        this.f21563d = vVar;
        this.f21564e = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public final void onDestroy() {
        p5 page = this.f21564e.f21587d;
        v vVar = this.f21563d;
        l lVar = null;
        if (kotlin.jvm.internal.o.b(page, vVar.f21694l)) {
            vVar.f21694l = null;
        }
        m mVar = vVar.f21693k;
        mVar.getClass();
        kotlin.jvm.internal.o.g(page, "page");
        SparseArray sparseArray = mVar.f21613a;
        int iIndexOfKey = sparseArray.indexOfKey(page.hashCode());
        if (iIndexOfKey >= 0) {
            lVar = (l) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (lVar != null) {
            lVar.r();
        }
    }
}
