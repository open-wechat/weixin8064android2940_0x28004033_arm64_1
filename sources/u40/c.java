package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369756d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369757e;

    /* renamed from: f */
    public final /* synthetic */ int f369758f;

    /* renamed from: g */
    public final /* synthetic */ int f369759g;

    /* renamed from: h */
    public final /* synthetic */ int f369760h;

    /* renamed from: i */
    public final /* synthetic */ int f369761i;

    public c(s sVar, i8 i8Var, int i16, int i17, int i18, int i19) {
        this.f369756d = sVar;
        this.f369757e = i8Var;
        this.f369758f = i16;
        this.f369759g = i17;
        this.f369760h = i18;
        this.f369761i = i19;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369756d;
        i8 i8Var = this.f369757e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("pic_video_menu_open_type", Integer.valueOf(this.f369758f));
        lVarArr[1] = new oh5.l("pic_video_open_type", Integer.valueOf(this.f369759g));
        lVarArr[2] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[3] = new oh5.l("view_type", Integer.valueOf(this.f369760h));
        lVarArr[4] = new oh5.l("pic_video_menu_btn", Integer.valueOf(this.f369761i));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("chat_pic_video_menu_btn", "view_clk", mapH, 32337);
    }
}
