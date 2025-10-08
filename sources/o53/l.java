package o53;

import ah0.v;
import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import dz0.a8;
import iw1.f0;
import java.util.HashMap;
import pp2.i9;
import v52.f1;
import wq4.mx3;
import wq4.zg0;
import wq4.zx3;
import xp4.l3;
import zb5.e0;

/* loaded from: classes4.dex */
public class l extends p53.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f316679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f316680f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f316681g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f316682h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i16, l3 l3Var, Long l16, Long l17, String str, String str2) {
        super(i16, l3Var);
        this.f316679e = l16;
        this.f316680f = l17;
        this.f316681g = str;
        this.f316682h = str2;
    }

    @Override // p53.a
    public void a(View view) {
        i9 i9Var = (i9) n0.c(i9.class);
        Long l16 = this.f316679e;
        long jLongValue = l16.longValue();
        Long l17 = this.f316680f;
        ((a8) i9Var).Ca(jLongValue, l17.longValue(), "", -1, -1, -1L, "temp_17", -1, -1, "", "", System.currentTimeMillis(), -1, "", "");
        zx3 zx3Var = new zx3();
        zx3Var.set(0, Long.valueOf(l16.longValue()));
        zx3Var.set(1, Long.valueOf(l17.longValue()));
        zx3Var.set(2, this.f316681g);
        zx3Var.set(3, "");
        zx3Var.set(4, "");
        zx3Var.set(5, "");
        zx3Var.set(6, null);
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        zg0Var.set(6, new mx3());
        ((mx3) zg0Var.getCustom(6)).set(8, this.f316682h);
        ((f1) ((e0) n0.c(e0.class))).sa(a3.f181960a, null, zx3Var, true, zg0Var, null);
        HashMap map = new HashMap();
        map.put("view_id", "chat_room_live_red_packet");
        map.put("liveId", v.t(l17.longValue()));
        map.put("feedId", v.t(l16.longValue()));
        map.put("comment_scene", "temp_17");
        map.put("finder_username", "");
        map.put("session_buffer", "");
        map.put("behaviour_session_id", ((by1.g) ((f0) n0.c(f0.class))).ya());
        ((by1.g) ((f0) n0.c(f0.class))).getClass();
        map.put("finder_context_id", fx1.b.c());
        ((by1.g) ((f0) n0.c(f0.class))).getClass();
        map.put("finder_tab_context_id", fx1.b.d());
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", map, 26236);
    }
}
