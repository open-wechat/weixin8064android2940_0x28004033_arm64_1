package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369770d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369771e;

    public e(s sVar, i8 i8Var) {
        this.f369770d = sVar;
        this.f369771e = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369770d;
        i8 i8Var = this.f369771e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        HashMap mapH = c1.h(new oh5.l("pic_video_is_ori", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 0)), new oh5.l("pic_video_with_original", 0), new oh5.l("has_origin_visual", Integer.valueOf(((Boolean) lVarAa.f319907d).booleanValue() ? 1 : 0)), new oh5.l("chat_visual_send_ts", Long.valueOf(i8Var.getCreateTime())));
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("wx_chat_pic_video", "view_clk", mapH, 32337);
    }
}
