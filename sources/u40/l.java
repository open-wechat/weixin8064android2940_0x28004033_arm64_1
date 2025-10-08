package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369800d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369801e;

    /* renamed from: f */
    public final /* synthetic */ int f369802f;

    /* renamed from: g */
    public final /* synthetic */ int f369803g;

    public l(s sVar, i8 i8Var, int i16, int i17) {
        this.f369800d = sVar;
        this.f369801e = i8Var;
        this.f369802f = i16;
        this.f369803g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369800d;
        i8 i8Var = this.f369801e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("pic_video_open_type", Integer.valueOf(this.f369802f));
        lVarArr[1] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[2] = new oh5.l("view_type", Integer.valueOf(this.f369803g));
        lVarArr[3] = new oh5.l("origin_type", Integer.valueOf(s.da(sVar, i8Var)));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("resave_win", "view_exp", mapH, 32337);
    }
}
