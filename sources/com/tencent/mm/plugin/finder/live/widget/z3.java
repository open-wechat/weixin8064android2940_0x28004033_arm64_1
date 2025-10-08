package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class z3 extends zk2.r6 implements e72.j {

    /* renamed from: d */
    public final ViewGroup f113759d;

    /* renamed from: e */
    public final aj0.c f113760e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.live.plugin.i f113761f;

    /* renamed from: g */
    public final String f113762g;

    /* renamed from: h */
    public boolean f113763h;

    /* renamed from: i */
    public final View f113764i;

    /* renamed from: m */
    public final String f113765m;

    /* renamed from: n */
    public boolean f113766n;

    /* renamed from: o */
    public boolean f113767o;

    public z3(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f113759d = root;
        this.f113760e = statusMonitor;
        this.f113761f = basePlugin;
        this.f113762g = "Finder.FinderLiveAnchorGameEntranceWidget";
        this.f113763h = true;
        View viewFindViewById = root.findViewById(R.id.gp_);
        this.f113764i = viewFindViewById;
        TextView textView = (TextView) root.findViewById(R.id.gp7);
        this.f113765m = "anchorlive.bottom.game";
        root.setVisibility(8);
        ViewParent parent = root.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        viewGroup.setClipToPadding(false);
        viewGroup.setClipChildren(false);
        root.setOnClickListener(new x3(this));
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.game", viewFindViewById, null, textView, 8, null);
    }

    @Override // e72.h, e72.o
    public void c() throws JSONException {
        ViewGroup viewGroup = this.f113759d;
        if (viewGroup.getVisibility() == 8 && this.f113763h) {
            xc2.e.f422337a.j(this.f113765m, false);
            this.f113763h = false;
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.j, e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_filled_game_add), Integer.valueOf(R.string.e50));
    }

    @Override // e72.h, e72.o
    public void e() {
        this.f113759d.setVisibility(8);
    }

    @Override // e72.j, e72.m
    public void f(int i16) {
        this.f113759d.performClick();
    }

    @Override // e72.h, e72.o
    public boolean g() {
        return this.f113766n;
    }

    @Override // zk2.r6
    public View i() {
        return this.f113759d.findViewById(R.id.tz);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f113759d.findViewById(R.id.u0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    @Override // e72.h, e72.o
    public int type() {
        return 11;
    }
}
