package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class v10 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final String f108608p;

    /* renamed from: q, reason: collision with root package name */
    public final RelativeLayout f108609q;

    /* renamed from: r, reason: collision with root package name */
    public final View f108610r;

    /* renamed from: s, reason: collision with root package name */
    public final View f108611s;

    /* renamed from: t, reason: collision with root package name */
    public final View f108612t;

    /* renamed from: u, reason: collision with root package name */
    public final View f108613u;

    /* renamed from: v, reason: collision with root package name */
    public di5.a f108614v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108608p = "FinderLiveOptionPanelPlugin";
        RelativeLayout relativeLayout = (RelativeLayout) root.findViewById(R.id.pob);
        this.f108609q = relativeLayout;
        View viewFindViewById = root.findViewById(R.id.f8f);
        this.f108610r = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.f8i);
        this.f108611s = viewFindViewById2;
        WeImageView weImageView = (WeImageView) root.findViewById(R.id.f8j);
        WeImageView weImageView2 = (WeImageView) root.findViewById(R.id.f8g);
        this.f108612t = root.findViewById(R.id.isg);
        View viewFindViewById3 = root.findViewById(R.id.f41246t01);
        this.f108613u = viewFindViewById3;
        WeImageView weImageView3 = (WeImageView) root.findViewById(R.id.f41247t02);
        if (v0()) {
            relativeLayout.post(new o10(this));
        } else {
            root.post(new n10(root));
        }
        relativeLayout.setTranslationY(com.tencent.mm.ui.nk.b(root.getContext()).y);
        root.setOnClickListener(new p10(this));
        viewFindViewById.setOnClickListener(new q10(this, root));
        viewFindViewById2.setOnClickListener(new r10(this));
        viewFindViewById3.setOnClickListener(new t10(this, root));
        if (com.tencent.mm.ui.oj.C()) {
            weImageView.r(Color.parseColor("#ffffff"), 0.8f);
            weImageView2.r(Color.parseColor("#ffffff"), 0.8f);
            weImageView3.r(Color.parseColor("#ffffff"), 0.8f);
        } else {
            weImageView.r(Color.parseColor("#000000"), 0.8f);
            weImageView2.r(Color.parseColor("#000000"), 0.8f);
            weImageView3.r(Color.parseColor("#000000"), 0.8f);
        }
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        s1();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        this.f108609q.animate().translationY(com.tencent.mm.ui.nk.b(this.f3734d.getContext()).y).setDuration(200L).setListener(new u10(this)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t1(di5.a r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.v10.t1(di5.a):void");
    }
}
