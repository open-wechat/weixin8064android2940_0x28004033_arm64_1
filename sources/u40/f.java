package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369772d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369773e;

    /* renamed from: f */
    public final /* synthetic */ int f369774f;

    /* renamed from: g */
    public final /* synthetic */ int f369775g;

    public f(s sVar, i8 i8Var, int i16, int i17) {
        this.f369772d = sVar;
        this.f369773e = i8Var;
        this.f369774f = i16;
        this.f369775g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369772d;
        i8 i8Var = this.f369773e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[1] = new oh5.l("view_type", Integer.valueOf(this.f369774f));
        lVarArr[2] = new oh5.l("feedback_type", Integer.valueOf(this.f369775g));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).lc("clk_full_image_feedback", mapH, 32337);
    }
}
