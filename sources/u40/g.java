package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369777d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369778e;

    /* renamed from: f */
    public final /* synthetic */ int f369779f;

    /* renamed from: g */
    public final /* synthetic */ int f369780g;

    public g(s sVar, i8 i8Var, int i16, int i17) {
        this.f369777d = sVar;
        this.f369778e = i8Var;
        this.f369779f = i16;
        this.f369780g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369777d;
        i8 i8Var = this.f369778e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("view_type", Integer.valueOf(this.f369779f));
        lVarArr[1] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[2] = new oh5.l("pic_video_open_type", Integer.valueOf(this.f369780g));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("ChatPicVideoItemPage", "view_exp", mapH, 32337);
    }
}
