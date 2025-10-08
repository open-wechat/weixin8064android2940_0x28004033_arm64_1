package b12;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vz1.d2;
import vz1.o1;
import w02.x0;
import wq4.al0;
import wq4.cl0;
import wq4.jl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class l implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f10913a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10914b;

    public l(d2 d2Var, Context context) {
        this.f10913a = d2Var;
        this.f10914b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() throws ClassNotFoundException {
        boolean z16;
        jl0 jl0Var;
        d2 d2Var = this.f10913a;
        zk0 zk0VarG = o1.G(d2Var);
        if (zk0VarG == null) {
            m2.e("MicroMsg.FavItemLogic", "goPlayView, but dataitem is null , exit", null);
            return;
        }
        al0 al0Var = zk0VarG.A1;
        Context context = this.f10914b;
        if (al0Var == null || (jl0Var = al0Var.f394877x) == null) {
            m2.s("MicroMsg.FavItemLogic", "handleMpVideoItem favMpMsgItem is null", null);
            z16 = false;
        } else {
            z16 = true;
            x0.l(context, jl0Var, zk0VarG, true);
        }
        if (z16) {
            return;
        }
        cl0 cl0Var = zk0VarG.F1;
        if (cl0Var != null && (!x8.K0(cl0Var.f396531d) || !x8.K0(zk0VarG.F1.f396534g))) {
            m2.j("MicroMsg.FavItemLogic", "it is ad sight.use sight play", null);
            Intent intent = new Intent();
            intent.putExtra("key_detail_info_id", d2Var.field_localId);
            intent.putExtra("key_detail_data_id", zk0VarG.T);
            intent.putExtra("key_detail_can_delete", false);
            ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
            o1.C0(context, ".ui.detail.FavoriteFileDetailUI", intent, null);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_detail_info_id", d2Var.field_localId);
        ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
        intent2.putExtra("key_detail_fav_path", o1.x(zk0VarG));
        intent2.putExtra("key_detail_fav_thumb_path", o1.U(zk0VarG));
        intent2.putExtra("key_detail_fav_video_duration", zk0VarG.f416120y);
        intent2.putExtra("key_detail_statExtStr", zk0VarG.I1);
        intent2.putExtra("key_detail_msg_uuid", zk0VarG.f416086h2);
        intent2.putExtra("show_share", false);
        ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
        o1.C0(context, ".ui.detail.FavoriteVideoPlayUI", intent2, null);
    }
}
