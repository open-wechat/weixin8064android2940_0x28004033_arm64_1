package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369795d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369796e;

    /* renamed from: f */
    public final /* synthetic */ int f369797f;

    /* renamed from: g */
    public final /* synthetic */ int f369798g;

    /* renamed from: h */
    public final /* synthetic */ boolean f369799h;

    public k(s sVar, i8 i8Var, int i16, int i17, boolean z16) {
        this.f369795d = sVar;
        this.f369796e = i8Var;
        this.f369797f = i16;
        this.f369798g = i17;
        this.f369799h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369795d;
        i8 i8Var = this.f369796e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("pic_video_open_type", Integer.valueOf(this.f369797f));
        lVarArr[1] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[2] = new oh5.l("view_type", Integer.valueOf(this.f369798g));
        lVarArr[3] = new oh5.l("origin_type", Integer.valueOf(s.da(sVar, i8Var)));
        lVarArr[4] = new oh5.l("clk_win_btn", Integer.valueOf(!this.f369799h ? 1 : 0));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("resave_win", "view_clk", mapH, 32337);
    }
}
