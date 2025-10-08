package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class c5 extends zk2.r6 implements e72.j, e72.o, e72.l, e72.m {

    /* renamed from: d */
    public final ViewGroup f111399d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.live.plugin.i f111400e;

    /* renamed from: f */
    public final View f111401f;

    /* renamed from: g */
    public final ImageView f111402g;

    /* renamed from: h */
    public final View f111403h;

    /* renamed from: i */
    public boolean f111404i;

    /* renamed from: m */
    public final String f111405m;

    public c5(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f111399d = root;
        this.f111400e = basePlugin;
        View viewFindViewById = root.findViewById(R.id.el7);
        this.f111401f = viewFindViewById;
        ImageView imageView = (ImageView) root.findViewById(R.id.el6);
        this.f111402g = imageView;
        View viewFindViewById2 = root.findViewById(R.id.j6s);
        this.f111403h = viewFindViewById2;
        TextView textView = (TextView) root.findViewById(R.id.iys);
        this.f111404i = true;
        this.f111405m = "anchorlive.bottom.lottery.redpacket";
        Drawable drawable = root.getContext().getResources().getDrawable(R.raw.icons_filled_prize);
        com.tencent.mm.ui.gk.f(drawable, root.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
        imageView.setImageDrawable(drawable);
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.lottery.redpacket", viewFindViewById2, null, textView, 8, null);
        viewFindViewById.setOnClickListener(new b5(this));
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        xc2.e.f422337a.j(this.f111405m, false);
    }

    @Override // e72.h, e72.o
    public void c() throws JSONException {
        ViewGroup viewGroup = this.f111399d;
        if (viewGroup.getVisibility() != 0 || this.f111404i) {
            this.f111404i = false;
            xc2.e.f422337a.j(this.f111405m, false);
        }
        this.f111404i = true;
        viewGroup.setVisibility(0);
    }

    @Override // e72.j, e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_filled_prize), Integer.valueOf(R.string.nkz));
    }

    @Override // e72.h, e72.o
    public void e() {
        this.f111399d.setVisibility(8);
    }

    @Override // e72.j, e72.m
    public void f(int i16) {
        this.f111401f.performClick();
    }

    @Override // e72.h, e72.o
    public boolean g() {
        return md2.k4.f304092a.C1(this.f111400e.S0());
    }

    @Override // zk2.r6
    public View i() {
        return this.f111401f;
    }

    @Override // zk2.r6
    public ImageView j() {
        ImageView luckyMoneyIcon = this.f111402g;
        kotlin.jvm.internal.o.f(luckyMoneyIcon, "luckyMoneyIcon");
        return luckyMoneyIcon;
    }

    @Override // e72.h, e72.o
    public int type() {
        return 6;
    }
}
