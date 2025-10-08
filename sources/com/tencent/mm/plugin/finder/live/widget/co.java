package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class co extends zk2.r6 implements e72.j, e72.o, e72.l, e72.m {

    /* renamed from: d */
    public final ViewGroup f111464d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.live.plugin.i f111465e;

    /* renamed from: f */
    public boolean f111466f;

    /* renamed from: g */
    public final String f111467g;

    /* renamed from: h */
    public final View f111468h;

    /* renamed from: i */
    public boolean f111469i;

    public co(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f111464d = root;
        this.f111465e = basePlugin;
        this.f111466f = true;
        this.f111467g = "anchorlive.bottom.multiangle";
        View viewFindViewById = root.findViewById(R.id.jv5);
        this.f111468h = viewFindViewById;
        TextView textView = (TextView) root.findViewById(R.id.jv4);
        this.f111469i = true;
        root.setOnClickListener(new bo(this));
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.multiangle", viewFindViewById, textView, null, 16, null);
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        ec2.r.b(ec2.r.f220444a, 2, null, null, 6, null);
        xc2.e.f422337a.j(this.f111467g, false);
    }

    @Override // e72.h, e72.o
    public void c() throws JSONException {
        this.f111464d.setVisibility(0);
        if (this.f111466f) {
            this.f111466f = false;
            ec2.r.b(ec2.r.f220444a, 2, null, null, 6, null);
            xc2.e.f422337a.j(this.f111467g, false);
        }
    }

    @Override // e72.j, e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_perspective), Integer.valueOf(R.string.mir));
    }

    @Override // e72.h, e72.o
    public void e() {
        this.f111464d.setVisibility(8);
    }

    @Override // e72.j, e72.m
    public void f(int i16) {
        this.f111464d.performClick();
    }

    @Override // e72.h, e72.o
    public boolean g() {
        return this.f111469i && ((zd2.x6) this.f111465e.P0(zd2.x6.class)).f444335i.size() > 1;
    }

    @Override // zk2.r6
    public View i() {
        return this.f111464d.findViewById(R.id.fcm);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f111464d.findViewById(R.id.fcn);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    @Override // e72.h, e72.o
    public int type() {
        return 12;
    }
}
