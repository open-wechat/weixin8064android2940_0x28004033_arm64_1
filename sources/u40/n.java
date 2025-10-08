package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369811d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369812e;

    /* renamed from: f */
    public final /* synthetic */ String f369813f;

    /* renamed from: g */
    public final /* synthetic */ int f369814g;

    /* renamed from: h */
    public final /* synthetic */ int f369815h;

    public n(s sVar, i8 i8Var, String str, int i16, int i17) {
        this.f369811d = sVar;
        this.f369812e = i8Var;
        this.f369813f = str;
        this.f369814g = i16;
        this.f369815h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369811d;
        i8 i8Var = this.f369812e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[1] = new oh5.l("view_type", Integer.valueOf(this.f369814g));
        lVarArr[2] = new oh5.l("origin_type", Integer.valueOf(s.da(sVar, i8Var)));
        lVarArr[3] = new oh5.l("clk_play_status", Integer.valueOf(this.f369815h));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc(this.f369813f, "view_clk", mapH, 32337);
    }
}
