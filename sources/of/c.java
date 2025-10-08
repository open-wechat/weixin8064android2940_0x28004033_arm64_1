package of;

import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.widget.input.j2;
import com.tencent.mm.plugin.appbrand.widget.input.t3;

/* loaded from: classes12.dex */
public class c implements j2 {

    /* renamed from: d */
    public boolean f319228d = false;

    /* renamed from: e */
    public final /* synthetic */ h f319229e;

    public c(h hVar) {
        this.f319229e = hVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
        this.f319228d = z16;
        h hVar = this.f319229e;
        ha haVar = hVar.f319246a;
        if (haVar == null || haVar.a() == null || hVar.f319246a.a().getContentView() == null || ze.c.f444400a.b()) {
            b(z16);
        } else {
            if (hVar.f319254i) {
                return;
            }
            hVar.f319254i = true;
            hVar.f319246a.a().getContentView().postDelayed(new Runnable() { // from class: of.c$$a
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.f319230d;
                    h hVar2 = cVar.f319229e;
                    if (hVar2.f319252g) {
                        cVar.b(cVar.f319228d);
                    }
                    hVar2.f319254i = false;
                }
            }, 250L);
        }
    }

    public final void b(final boolean z16) {
        h hVar = this.f319229e;
        t3 t3VarB = hVar.b();
        if (t3VarB != null) {
            EditText editText = hVar.f319249d;
            if (editText != null) {
                if (z16) {
                    t3VarB.f86419w = editText;
                } else {
                    t3VarB.f(editText);
                }
            }
            t3VarB.d(z16 ? hVar.f319251f : 0);
        }
        ze.c.f444400a.a(hVar.f319246a.a(), hVar.f319246a.b(), new ze.b(z16 ? hVar.f319251f : 0, hVar.c(hVar.f319251f), Integer.valueOf(hVar.f319253h), new di5.a() { // from class: of.c$$c
            @Override // di5.a
            public final Object invoke() {
                h hVar2 = this.f319233d.f319229e;
                boolean z17 = z16;
                hVar2.onKeyboardHeightChanged(z17, z17 ? hVar2.f319251f : 0, false);
                return null;
            }
        }));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(final int i16) {
        int i17;
        h hVar = this.f319229e;
        boolean z16 = (i16 == 0 || (i17 = hVar.f319251f) == 0 || i16 == i17) ? false : true;
        hVar.f319251f = i16;
        if (z16) {
            ze.c.f444400a.a(hVar.f319246a.a(), hVar.f319246a.b(), new ze.b(i16, hVar.c(i16), Integer.valueOf(hVar.f319253h), new di5.a() { // from class: of.c$$b
                @Override // di5.a
                public final Object invoke() {
                    c cVar = this.f319231d;
                    cVar.getClass();
                    int i18 = i16;
                    cVar.f319229e.onKeyboardHeightChanged(i18 > 0, i18, false);
                    return null;
                }
            }));
        }
        t3 t3VarB = hVar.b();
        if (t3VarB != null) {
            t3VarB.d(i16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public int getHeight() {
        return this.f319229e.f319251f;
    }
}
