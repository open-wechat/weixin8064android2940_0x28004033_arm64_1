package of;

import android.os.Build;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.widget.input.t3;

/* loaded from: classes12.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t3 f319236d;

    /* renamed from: e */
    public final /* synthetic */ g f319237e;

    /* renamed from: f */
    public final /* synthetic */ h f319238f;

    public e(h hVar, t3 t3Var, g gVar) {
        this.f319238f = hVar;
        this.f319236d = t3Var;
        this.f319237e = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f319238f;
        if (hVar.f319252g) {
            this.f319236d.a(this.f319237e.f319241b);
            if (Build.VERSION.SDK_INT < 33) {
                ze.c cVar = ze.c.f444400a;
                t tVarA = hVar.f319246a.a();
                l lVarB = hVar.f319246a.b();
                int i16 = hVar.f319251f;
                cVar.a(tVarA, lVarB, new ze.b(i16, hVar.c(i16), Integer.valueOf(hVar.f319253h), new di5.a() { // from class: of.e$$a
                    @Override // di5.a
                    public final Object invoke() {
                        h hVar2 = this.f319239d.f319238f;
                        hVar2.onKeyboardHeightChanged(true, hVar2.f319252g ? hVar2.f319251f : 0, false);
                        return null;
                    }
                }));
            }
        }
    }
}
