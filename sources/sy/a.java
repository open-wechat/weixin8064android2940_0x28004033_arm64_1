package sy;

import android.webkit.ValueCallback;
import di5.p;
import gf5.d6;
import gf5.e6;
import gf5.f6;

/* loaded from: classes7.dex */
public final class a implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ np.a f359525a;

    /* renamed from: b */
    public final /* synthetic */ d f359526b;

    public a(np.a aVar, d dVar) {
        this.f359525a = aVar;
        this.f359526b = dVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        p pVar = this.f359525a.f313047c;
        if (pVar != null) {
            d6 d6Var = new d6();
            d6Var.f239209d = f6.EcsOpenPlatform_Native;
            boolean[] zArr = d6Var.f239213h;
            zArr[1] = true;
            d6Var.f239210e = this.f359526b.f284618a;
            zArr[2] = true;
            d6Var.f239211f = str;
            zArr[3] = true;
            pVar.invoke(e6.EcsOpenEventType_wxaExit, d6Var);
        }
    }
}
