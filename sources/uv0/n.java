package uv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import rg0.j1;

/* loaded from: classes8.dex */
public class n implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f376225d;

    public n(o oVar) {
        this.f376225d = oVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        o oVar = this.f376225d;
        String str2 = oVar.f376228b;
        if (str2 != null && ((b) n1Var).f376192h.equals(str2)) {
            j1.d().s(240, oVar.f376230d);
            if (i17 == 0) {
                if (h.f376217h == null) {
                    h.f376217h = new h();
                }
                h.f376217h.getClass();
                j1.i();
                Integer numValueOf = Integer.valueOf(x8.q1((Integer) j1.u().d().l(16646145, null)));
                if (numValueOf.intValue() < 0) {
                    numValueOf = 0;
                }
                j1.i();
                j1.u().d().w(16646145, Integer.valueOf(numValueOf.intValue() + 1));
            }
            z7 z7VarA = z7.a(oVar.f376228b);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            try {
                try {
                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                    if (z2VarO.a()) {
                        z2VarO.f199952a.e(z2VarO.f199953b);
                    }
                } catch (Exception e16) {
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.SpeexUploadCore", "exception:%s", c4.c(e16));
                }
            } finally {
                o.b().c();
                oVar.f376228b = null;
            }
        }
    }
}
