package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import wq4.j47;

/* loaded from: classes3.dex */
public final class c6 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f111407a;

    /* renamed from: b, reason: collision with root package name */
    public final p62.l0 f111408b;

    /* renamed from: c, reason: collision with root package name */
    public final j47 f111409c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f111410d;

    /* renamed from: e, reason: collision with root package name */
    public final WxRecyclerView f111411e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f111412f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f111413g;

    /* renamed from: h, reason: collision with root package name */
    public int f111414h;

    public c6(ViewGroup root, p62.l0 l0Var, j47 j47Var, di5.l callback) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f111407a = root;
        this.f111408b = l0Var;
        this.f111409c = j47Var;
        this.f111410d = callback;
        View viewFindViewById = root.findViewById(R.id.jzv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById;
        this.f111411e = wxRecyclerView;
        this.f111412f = (TextView) root.findViewById(R.id.qgx);
        wxRecyclerView.f(new z5(this));
    }
}
