package bd4;

import android.content.Intent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import java.util.HashMap;
import r53.i3;
import rg0.j1;

@ym.c(exportInterface = zm.a.class)
/* loaded from: classes7.dex */
public final class a0 extends ym.n implements zm.a {

    /* renamed from: e, reason: collision with root package name */
    public final s53.z f14533e = new z(this);

    @Override // ym.l
    public void H() {
        ((u1) ((i3) j1.s(i3.class))).Ka().cb(this.f14533e);
    }

    @Override // ym.d
    public void L() {
        HashMap map = new HashMap();
        map.put("view_id", "msg_push_close");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 26804);
    }

    @Override // ym.d
    public void M() {
        HashMap map = new HashMap();
        map.put("view_id", "set_msg_push_unread");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 26804);
    }

    @Override // ym.d
    public void N() {
        HashMap map = new HashMap();
        map.put("view_id", "msg_blank_half_screen");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 26804);
    }

    @Override // ym.l
    public void y() {
        Intent intent = ((nx4.c) this.f437739d).f315264l.getIntent();
        intent.getLongExtra("roomKey", 0L);
        intent.getIntExtra("roomId", 0);
        if (((nx4.c) this.f437739d).k() == 9) {
            ((u1) ((i3) j1.s(i3.class))).Ka().s0(this.f14533e, null);
            HashMap map = new HashMap();
            map.put("page_id", 30063);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", map, 26804);
        }
    }
}
