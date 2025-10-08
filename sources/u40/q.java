package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369832d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369833e;

    /* renamed from: f */
    public final /* synthetic */ int f369834f;

    /* renamed from: g */
    public final /* synthetic */ int f369835g;

    /* renamed from: h */
    public final /* synthetic */ int f369836h;

    public q(s sVar, i8 i8Var, int i16, int i17, int i18) {
        this.f369832d = sVar;
        this.f369833e = i8Var;
        this.f369834f = i16;
        this.f369835g = i17;
        this.f369836h = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369832d;
        i8 i8Var = this.f369833e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("pic_video_menu_open_type", Integer.valueOf(this.f369834f));
        lVarArr[1] = new oh5.l("pic_video_open_type", Integer.valueOf(this.f369835g));
        lVarArr[2] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[3] = new oh5.l("view_type", Integer.valueOf(this.f369836h));
        lVarArr[4] = new oh5.l("origin_type", Integer.valueOf(s.da(sVar, i8Var)));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("view_origin_btn", "view_clk", mapH, 32337);
    }
}
