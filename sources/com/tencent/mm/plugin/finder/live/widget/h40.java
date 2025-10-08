package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.y60;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h40 extends zk2.r6 implements View.OnClickListener, e72.o, e72.l, e72.m {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f111956d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f111957e;

    public h40(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f111956d = root;
        this.f111957e = basePlugin;
        root.setOnClickListener(this);
    }

    @Override // e72.l
    public void F(int i16) {
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        yc2.g4[] g4VarArr = yc2.g4.f433900d;
        p0Var.gf(String.valueOf(1));
    }

    @Override // e72.o
    public void c() {
        ViewGroup viewGroup = this.f111956d;
        if (viewGroup.getVisibility() != 0) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.g4[] g4VarArr = yc2.g4.f433900d;
            p0Var.gf(String.valueOf(1));
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_vr), Integer.valueOf(R.string.miu));
    }

    @Override // e72.o
    public void e() {
        this.f111956d.setVisibility(8);
    }

    @Override // e72.m
    public void f(int i16) {
        k();
    }

    @Override // e72.o
    public boolean g() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111957e;
        return !((zd2.v0) iVar.P0(zd2.v0.class)).Q && ((zd2.v0) iVar.P0(zd2.v0.class)).e5();
    }

    @Override // zk2.r6
    public View i() {
        return this.f111956d.findViewById(R.id.fqk);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f111956d.findViewById(R.id.fql);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final void k() {
        y60 y60Var = (y60) this.f111957e.W0(y60.class);
        if (y60Var != null) {
            y60.z1(y60Var, Boolean.TRUE, null, 2, null);
        }
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        yc2.g4[] g4VarArr = yc2.g4.f433900d;
        p0Var.gf(String.valueOf(2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorVrEntranceWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.p_k) {
            k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorVrEntranceWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // e72.o
    public int type() {
        return 17;
    }
}
