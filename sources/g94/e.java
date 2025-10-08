package g94;

import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.concurrent.atomic.AtomicBoolean;
import rg0.j1;
import tw4.e1;
import wq4.vi6;

/* loaded from: classes9.dex */
public class e implements u0 {

    /* renamed from: d */
    public final d f236869d;

    /* renamed from: e */
    public final Context f236870e;

    /* renamed from: g */
    public boolean f236872g;

    /* renamed from: h */
    public final int f236873h;

    /* renamed from: i */
    public Runnable f236874i;

    /* renamed from: m */
    public Runnable f236875m;

    /* renamed from: n */
    public final AtomicBoolean f236876n = new AtomicBoolean(false);

    /* renamed from: f */
    public r3 f236871f = null;

    public e(Context context, int i16, d dVar) {
        this.f236870e = context;
        this.f236869d = dVar;
        this.f236873h = i16;
    }

    public void a() {
        if (this.f236872g) {
            c cVar = new c(this);
            this.f236875m = cVar;
            x3.i(cVar, 200L);
        }
        a aVar = new a(this);
        this.f236874i = aVar;
        x3.i(aVar, 60000L);
        j1.n().f345592b.a(4071, this);
        j1.n().f345592b.g(new j(this.f236873h));
    }

    public final void b(boolean z16, vi6 vi6Var) {
        d dVar = this.f236869d;
        if (dVar != null) {
            v vVar = ((u) dVar).f236900b;
            if (vi6Var == null || !z16) {
                vVar.a();
            } else {
                vVar.b(vi6Var);
            }
        }
    }

    public final void c() {
        if (this.f236872g) {
            Runnable runnable = this.f236875m;
            if (runnable != null) {
                x3.l(runnable);
            }
            r3 r3Var = this.f236871f;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f236871f = null;
            }
        }
        x3.l(this.f236874i);
        j1.n().f345592b.s(4071, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "onSceneEnd, errType = " + i16 + ", errCode = " + i17 + "," + str, null);
        if (!(n1Var instanceof j) || n1Var.getType() != 4071) {
            m2.s("MicroMsg.CheckFinderManagerSwithFun", "not expected action,  type = " + n1Var.getType(), null);
            return;
        }
        c();
        if (i16 == 0 && i17 == 0) {
            b(true, (vi6) ((j) n1Var).f236881e.f66621b.f66604a);
            return;
        }
        if (!x8.K0(str)) {
            e1.r(this.f236870e, str, "");
        }
        b(false, null);
    }
}
