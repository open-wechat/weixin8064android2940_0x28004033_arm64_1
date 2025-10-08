package qe2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import md2.k4;
import org.json.JSONException;
import pp2.qa;
import y62.zn;
import zk2.r6;

/* loaded from: classes.dex */
public final class d extends r6 implements e72.o, e72.l, e72.m {

    /* renamed from: d */
    public final ViewGroup f336107d;

    /* renamed from: e */
    public final aj0.c f336108e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.live.plugin.i f336109f;

    /* renamed from: g */
    public final String f336110g;

    /* renamed from: h */
    public boolean f336111h;

    /* renamed from: i */
    public final String f336112i;

    /* renamed from: m */
    public final String f336113m;

    /* renamed from: n */
    public final String f336114n;

    /* renamed from: o */
    public final View f336115o;

    public d(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f336107d = root;
        this.f336108e = statusMonitor;
        this.f336109f = basePlugin;
        this.f336110g = "Finder.FinderLiveAnchorLotteryEntranceWidget";
        this.f336111h = true;
        this.f336112i = "anchorlive.bottom.lottery";
        this.f336113m = "anchorlive.bottom.lottery.lottery";
        this.f336114n = "anchorlive.bottom.lottery.redpacket";
        View viewFindViewById = root.findViewById(R.id.f87);
        viewFindViewById = viewFindViewById == null ? root : viewFindViewById;
        this.f336115o = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(this));
        View viewFindViewById2 = root.findViewById(R.id.isg);
        TextView textView = (TextView) root.findViewById(R.id.ir7);
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.lottery", viewFindViewById2, null, textView, 8, null);
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        l();
    }

    @Override // e72.o
    public void c() throws JSONException {
        boolean z16 = this.f336111h;
        ViewGroup viewGroup = this.f336107d;
        if (z16 && viewGroup.getVisibility() != 0) {
            this.f336111h = false;
            l();
            if (((zd2.v0) this.f336109f.P0(zd2.v0.class)).Q) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f336110g, "prepare lottery panel for assistant!", null);
                ld2.u.a(this.f336109f, kotlinx.coroutines.p1.f293216c, null, new c(this, null), 2, null);
            }
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_filled_reward_new), Integer.valueOf(R.string.dol));
    }

    @Override // e72.o
    public void e() {
        this.f336107d.setVisibility(8);
    }

    @Override // e72.m
    public void f(int i16) {
        this.f336115o.performClick();
    }

    @Override // e72.o
    public boolean g() {
        return ((zd2.v0) this.f336109f.P0(zd2.v0.class)).Q;
    }

    @Override // zk2.r6
    public View i() {
        return this.f336107d.findViewById(R.id.f87);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f336107d.findViewById(R.id.f8c);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final void k() throws JSONException, NumberFormatException {
        if (this.f336108e.getLiveRole() == 1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433880e, "");
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.T, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        zn znVar = (zn) this.f336109f.T0(zn.class);
        if (znVar != null) {
            znVar.P3();
        }
    }

    public final void l() throws JSONException {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, yc2.r1.T, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        xc2.e.f422337a.j(this.f336112i, false);
    }

    @Override // e72.o
    public int type() {
        return 6;
    }

    @Override // e72.o
    public boolean u() {
        return !k4.f304092a.A1();
    }
}
