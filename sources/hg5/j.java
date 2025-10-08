package hg5;

import com.tencent.xweb.b2;
import com.tencent.xweb.c2;
import com.tencent.xwebsdk.BuildConfig;
import gg5.o0;
import gg5.t0;

/* loaded from: classes6.dex */
public class j implements b2 {

    /* renamed from: a, reason: collision with root package name */
    public final t f261521a;

    /* renamed from: b, reason: collision with root package name */
    public final h f261522b;

    /* renamed from: c, reason: collision with root package name */
    public final o0 f261523c;

    /* renamed from: d, reason: collision with root package name */
    public final dg5.n f261524d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f261525e;

    public j(t tVar, h hVar, o0 o0Var, dg5.m mVar) {
        dg5.n nVar = new dg5.n();
        this.f261524d = nVar;
        this.f261521a = tVar;
        this.f261522b = hVar;
        this.f261523c = o0Var;
        nVar.f211257g = mVar;
        if (hVar != null) {
            nVar.f211252b = hVar.m();
            nVar.f211253c = hVar.f261519a;
        }
        if (o0Var == null) {
            this.f261525e = false;
            return;
        }
        nVar.f211254d = o0Var.f247046m.f247011e;
        boolean z16 = o0Var.f247043j;
        nVar.f211255e = z16 ? 2 : 1;
        nVar.f211256f = o0Var.f247040g;
        this.f261525e = z16;
    }

    @Override // com.tencent.xweb.b2
    public void a(int i16) {
        String strM = this.f261522b.m();
        if (t0.f247072c == null) {
            return;
        }
        int i17 = this.f261525e ? 51 : 60;
        if (BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO.equals(strM)) {
            t0.f247072c.b(577L, 185L, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_PPT.equals(strM)) {
            t0.f247072c.b(1068L, i17, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_PDF.equals(strM)) {
            t0.f247072c.b(1071L, i17, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_WORD.equals(strM)) {
            t0.f247072c.b(1069L, i17, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_EXCEL.equals(strM)) {
            t0.f247072c.b(1070L, i17, 1L);
        } else if (BuildConfig.PLUGIN_NAME_OFFICE.equals(strM)) {
            t0.f247072c.b(1544L, i17, 1L);
        } else if (BuildConfig.PLUGIN_NAME_TXT.equals(strM)) {
            t0.f247072c.b(1889L, i17, 1L);
        }
    }

    @Override // com.tencent.xweb.b2
    public void b(int i16) {
        String strM = this.f261522b.m();
        t tVar = this.f261521a;
        if (tVar.f261543g.f261537a == 3 && tVar.k() && tVar.f261551o.equals(strM)) {
            tVar.f261552p.b(i16);
        }
    }

    @Override // com.tencent.xweb.b2
    public void c(c2 c2Var) {
        h hVar = this.f261522b;
        this.f261521a.l(hVar.m(), -1);
        dg5.n nVar = this.f261524d;
        nVar.f211258h = c2Var;
        if (c2Var != null && c2Var.f204216f > 0) {
            nVar.f211259i = System.currentTimeMillis() - c2Var.f204216f;
        }
        nVar.f211251a = -2;
        dg5.o.b(nVar);
        t0.h(hVar.m(), this.f261525e);
        b.a(hVar.m()).Q(null);
    }

    @Override // com.tencent.xweb.b2
    public void d(c2 c2Var) {
        dg5.n nVar = this.f261524d;
        nVar.f211258h = c2Var;
        if (c2Var != null && c2Var.f204216f > 0) {
            nVar.f211259i = System.currentTimeMillis() - c2Var.f204216f;
        }
        h hVar = this.f261522b;
        String strM = hVar.m();
        if (t0.f247072c != null) {
            int i16 = this.f261525e ? 52 : 61;
            if (BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO.equals(strM)) {
                t0.f247072c.b(577L, 186L, 1L);
            } else if (BuildConfig.PLUGIN_NAME_PPT.equals(strM)) {
                t0.f247072c.b(1068L, i16, 1L);
            } else if (BuildConfig.PLUGIN_NAME_PDF.equals(strM)) {
                t0.f247072c.b(1071L, i16, 1L);
            } else if (BuildConfig.PLUGIN_NAME_WORD.equals(strM)) {
                t0.f247072c.b(1069L, i16, 1L);
            } else if (BuildConfig.PLUGIN_NAME_EXCEL.equals(strM)) {
                t0.f247072c.b(1070L, i16, 1L);
            } else if (BuildConfig.PLUGIN_NAME_OFFICE.equals(strM)) {
                t0.f247072c.b(1544L, i16, 1L);
            } else if (BuildConfig.PLUGIN_NAME_TXT.equals(strM)) {
                t0.f247072c.b(1889L, i16, 1L);
            }
        }
        b.a(hVar.m()).Q(null);
        new i(this).e(new Void[0]);
    }

    @Override // com.tencent.xweb.b2
    public void e() {
        h hVar = this.f261522b;
        this.f261521a.l(hVar.m(), -3);
        t0.h(hVar.m(), this.f261525e);
        b.a(hVar.m()).Q(null);
    }
}
