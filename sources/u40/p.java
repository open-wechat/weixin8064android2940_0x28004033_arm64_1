package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369824d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369825e;

    /* renamed from: f */
    public final /* synthetic */ int f369826f;

    /* renamed from: g */
    public final /* synthetic */ float f369827g;

    /* renamed from: h */
    public final /* synthetic */ float f369828h;

    public p(s sVar, i8 i8Var, int i16, float f16, float f17) {
        this.f369824d = sVar;
        this.f369825e = i8Var;
        this.f369826f = i16;
        this.f369827g = f16;
        this.f369828h = f17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369824d;
        i8 i8Var = this.f369825e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[1] = new oh5.l("view_type", Integer.valueOf(this.f369826f));
        lVarArr[2] = new oh5.l("origin_type", Integer.valueOf(s.da(sVar, i8Var)));
        lVarArr[3] = new oh5.l("is_origin_expired", Integer.valueOf(s.fa(sVar, i8Var) ? 1 : 0));
        lVarArr[4] = new oh5.l("before_speed_select", Float.valueOf(this.f369827g));
        lVarArr[5] = new oh5.l("speed_select", Float.valueOf(this.f369828h));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("video_speed", "view_clk", mapH, 32337);
    }
}
