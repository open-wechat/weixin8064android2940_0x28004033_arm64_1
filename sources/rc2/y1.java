package rc2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.DiffMutableLiveData;
import md2.j4;
import md2.k4;
import qb2.nc;
import tw4.u7;
import wq4.jx1;
import wq4.sd5;
import y62.gr;
import zk2.r6;

/* loaded from: classes.dex */
public final class y1 extends r6 implements e72.o, e72.l, e72.m {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f344334d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f344335e;

    /* renamed from: f, reason: collision with root package name */
    public final String f344336f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f344337g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f344338h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f344339i;

    public y1(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f344334d = root;
        this.f344335e = basePlugin;
        this.f344336f = "FinderLivePromoteFixedEntranceWidget";
        this.f344337g = oh5.h.a(new n1(this));
        this.f344338h = oh5.h.a(new l1(this));
        this.f344339i = oh5.h.a(new k1(this));
    }

    public static final void k(y1 y1Var, di5.a aVar) {
        j1 j1Var;
        y1Var.getClass();
        k4 k4Var = k4.f304092a;
        Context contextM = y1Var.m();
        kotlin.jvm.internal.o.f(contextM, "<get-context>(...)");
        if (!(k4Var.Z1(contextM) && !k4Var.A1())) {
            aVar.invoke();
            return;
        }
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore == null || (j1Var = (j1) liveRoomControllerStore.controller(j1.class)) == null) {
            return;
        }
        j1Var.K3(new x1(aVar));
    }

    @Override // e72.l
    public void F(int i16) {
        o();
    }

    @Override // e72.o
    public void c() {
        ViewGroup viewGroup = this.f344334d;
        if (viewGroup.getVisibility() != 0) {
            o();
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_link), Integer.valueOf(R.string.mis));
    }

    @Override // e72.o
    public void e() {
        this.f344334d.setVisibility(8);
    }

    @Override // e72.m
    public void f(int i16) {
        this.f344334d.performClick();
    }

    @Override // e72.o
    public boolean g() {
        DiffMutableLiveData diffMutableLiveData;
        j1 j1Var = (j1) this.f344335e.T0(j1.class);
        return ((j1Var == null || (diffMutableLiveData = j1Var.f344227q) == null) ? null : (jx1) diffMutableLiveData.getValue()) != null;
    }

    @Override // zk2.r6
    public View i() {
        return this.f344334d.findViewById(R.id.lc8);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f344334d.findViewById(R.id.lc9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final tb2.e l() {
        return (tb2.e) ((oh5.n) this.f344339i).getValue();
    }

    public final Context m() {
        return (Context) ((oh5.n) this.f344338h).getValue();
    }

    public final void n(jx1 jx1Var, Long l16, di5.l lVar) {
        if (j4.f304079a.E()) {
            u7.makeText(m(), "getJumpInfo!!", 0).show();
        }
        zd2.x0 x0Var = (zd2.x0) l().a(zd2.x0.class);
        long j16 = x0Var.f444313m;
        long j17 = x0Var.f444317q.getLong(0);
        int integer = jx1Var.getInteger(1);
        Context contextM = m();
        kotlin.jvm.internal.o.f(contextM, "<get-context>(...)");
        String strE = np2.c.e(contextM);
        byte[] bArr = ((zd2.x0) l().a(zd2.x0.class)).f444314n;
        String string = jx1Var.getString(4);
        if (string == null) {
            string = "";
        }
        String str = string;
        com.tencent.mm.protobuf.g byteString = jx1Var.getByteString(2);
        new i62.s(j16, j17, integer, strE, bArr, str, new com.tencent.mm.protobuf.g(byteString != null ? byteString.g() : null), k4.f304092a.j1(l(), l16), ((zd2.x0) l().a(zd2.x0.class)).f444322v, null, 512, null).j().K(new m1(this, jx1Var, lVar));
    }

    public final void o() {
        gr grVar;
        DiffMutableLiveData diffMutableLiveData;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f344335e;
        j1 j1Var = (j1) iVar.T0(j1.class);
        jx1 jx1Var = (j1Var == null || (diffMutableLiveData = j1Var.f344227q) == null) ? null : (jx1) diffMutableLiveData.getValue();
        if (jx1Var == null || (grVar = (gr) iVar.T0(gr.class)) == null) {
            return;
        }
        sd5 sd5Var = new sd5();
        sd5Var.set(0, Long.valueOf(jx1Var.getLong(0)));
        sd5Var.set(2, 1);
        sd5Var.set(1, 3);
        sd5Var.set(3, jx1Var.getByteString(5));
        grVar.O3(sd5Var);
    }

    @Override // e72.o
    public int type() {
        return 19;
    }
}
