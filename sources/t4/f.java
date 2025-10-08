package t4;

import androidx.lifecycle.c1;
import androidx.lifecycle.f1;
import t0.o;

/* loaded from: classes11.dex */
public class f extends c1 {

    /* renamed from: f, reason: collision with root package name */
    public static final f1 f360735f = new e();

    /* renamed from: d, reason: collision with root package name */
    public final o f360736d = new o();

    /* renamed from: e, reason: collision with root package name */
    public boolean f360737e = false;

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        o oVar = this.f360736d;
        int iH = oVar.h();
        for (int i16 = 0; i16 < iH; i16++) {
            c cVar = (c) oVar.i(i16);
            androidx.loader.content.e eVar = cVar.f360728f;
            eVar.cancelLoad();
            eVar.abandon();
            d dVar = cVar.f360730h;
            if (dVar != null) {
                cVar.removeObserver(dVar);
                if (dVar.f360734f) {
                    dVar.f360733e.onLoaderReset(dVar.f360732d);
                }
            }
            eVar.unregisterListener(cVar);
            eVar.reset();
        }
        int i17 = oVar.f360079g;
        Object[] objArr = oVar.f360078f;
        for (int i18 = 0; i18 < i17; i18++) {
            objArr[i18] = null;
        }
        oVar.f360079g = 0;
        oVar.f360076d = false;
    }
}
