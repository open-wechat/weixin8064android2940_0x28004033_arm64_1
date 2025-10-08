package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.lf0;
import org.json.JSONException;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class oz extends zk2.r6 implements e72.o, e72.l, e72.m {

    /* renamed from: d */
    public final ViewGroup f112767d;

    /* renamed from: e */
    public final aj0.c f112768e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.live.plugin.i f112769f;

    /* renamed from: g */
    public boolean f112770g;

    public oz(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112767d = root;
        this.f112768e = statusMonitor;
        this.f112769f = basePlugin;
        root.setVisibility(8);
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        k();
    }

    @Override // e72.o
    public void c() throws JSONException {
        ViewGroup viewGroup = this.f112767d;
        if (viewGroup.getVisibility() != 0) {
            k();
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_game_add), Integer.valueOf(R.string.e50));
    }

    @Override // e72.o
    public void e() {
        k20 k20Var;
        this.f112767d.setVisibility(8);
        lf0 lf0Var = (lf0) this.f112769f.W0(lf0.class);
        if (lf0Var == null || (k20Var = lf0Var.f107320s) == null) {
            return;
        }
        k20Var.k(false);
    }

    @Override // e72.m
    public void f(int i16) {
        this.f112767d.performClick();
    }

    @Override // e72.o
    public boolean g() {
        Boolean bool = (Boolean) ((zd2.v0) this.f112769f.P0(zd2.v0.class)).R5.getValue();
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // zk2.r6
    public View i() {
        return this.f112767d.findViewById(R.id.gp8);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f112767d.findViewById(R.id.gp9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final void k() throws JSONException {
        ok1 ok1Var = ((zd2.v0) this.f112769f.P0(zd2.v0.class)).C2;
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.sd((yc2.p0) mVarC, 1, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
    }

    @Override // e72.o
    public int type() {
        return 11;
    }
}
