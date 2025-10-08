package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369806d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369807e;

    /* renamed from: f */
    public final /* synthetic */ int f369808f;

    /* renamed from: g */
    public final /* synthetic */ int f369809g;

    /* renamed from: h */
    public final /* synthetic */ int f369810h;

    public m(s sVar, i8 i8Var, int i16, int i17, int i18) {
        this.f369806d = sVar;
        this.f369807e = i8Var;
        this.f369808f = i16;
        this.f369809g = i17;
        this.f369810h = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369806d;
        i8 i8Var = this.f369807e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        HashMap mapH = c1.h(new oh5.l("pic_video_is_ori", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 0)), new oh5.l("video_pic_save_type", Integer.valueOf(this.f369808f)), new oh5.l("has_origin_visual", Integer.valueOf(((Boolean) lVarAa.f319907d).booleanValue() ? 1 : 0)), new oh5.l("is_origin_expired", Integer.valueOf(s.fa(sVar, i8Var) ? 1 : 0)), new oh5.l("pic_video_open_type", Integer.valueOf(this.f369809g)), new oh5.l("view_type", Integer.valueOf(this.f369810h)));
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("chat_video_pic_save", "view_clk", mapH, 32337);
    }
}
