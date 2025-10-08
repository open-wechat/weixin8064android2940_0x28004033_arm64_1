package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369837d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369838e;

    /* renamed from: f */
    public final /* synthetic */ int f369839f;

    /* renamed from: g */
    public final /* synthetic */ int f369840g;

    /* renamed from: h */
    public final /* synthetic */ int f369841h;

    public r(s sVar, i8 i8Var, int i16, int i17, int i18) {
        this.f369837d = sVar;
        this.f369838e = i8Var;
        this.f369839f = i16;
        this.f369840g = i17;
        this.f369841h = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369837d;
        i8 i8Var = this.f369838e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("pic_video_menu_open_type", Integer.valueOf(this.f369839f));
        lVarArr[1] = new oh5.l("pic_video_open_type", Integer.valueOf(this.f369840g));
        lVarArr[2] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[3] = new oh5.l("view_type", Integer.valueOf(this.f369841h));
        lVarArr[4] = new oh5.l("origin_type", Integer.valueOf(i8Var.J0() == 1 ? 2 : 1));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("view_origin_btn", "view_exp", mapH, 32337);
    }
}
