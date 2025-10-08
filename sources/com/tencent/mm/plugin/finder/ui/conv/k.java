package com.tencent.mm.plugin.finder.ui.conv;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f121345a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderConvSearchFeedFragment f121346b;

    /* renamed from: c, reason: collision with root package name */
    public final b f121347c;

    /* renamed from: d, reason: collision with root package name */
    public final View f121348d;

    /* renamed from: e, reason: collision with root package name */
    public final String f121349e;

    /* renamed from: f, reason: collision with root package name */
    public String f121350f;

    /* renamed from: g, reason: collision with root package name */
    public FinderRefreshLayout f121351g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerAdapter f121352h;

    /* renamed from: i, reason: collision with root package name */
    public WxRecyclerView f121353i;

    /* renamed from: j, reason: collision with root package name */
    public FrameLayout f121354j;

    /* renamed from: k, reason: collision with root package name */
    public View f121355k;

    /* renamed from: l, reason: collision with root package name */
    public View f121356l;

    /* renamed from: m, reason: collision with root package name */
    public View f121357m;

    /* renamed from: n, reason: collision with root package name */
    public View f121358n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f121359o;

    /* renamed from: p, reason: collision with root package name */
    public final jd0 f121360p;

    /* renamed from: q, reason: collision with root package name */
    public i75.c f121361q;

    public k(Activity context, FinderConvSearchFeedFragment fragment, b presenter, View view, String conversation) {
        o.g(context, "context");
        o.g(fragment, "fragment");
        o.g(presenter, "presenter");
        o.g(conversation, "conversation");
        this.f121345a = context;
        this.f121346b = fragment;
        this.f121347c = presenter;
        this.f121348d = view;
        this.f121349e = conversation;
        this.f121350f = "";
        this.f121360p = new c(new d(this));
    }

    public final View a(int i16) {
        View view = this.f121348d;
        View viewFindViewById = view != null ? view.findViewById(i16) : null;
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        View viewFindViewById2 = this.f121345a.findViewById(i16);
        o.f(viewFindViewById2, "findViewById(...)");
        return viewFindViewById2;
    }

    public final WxRecyclerView b() {
        WxRecyclerView wxRecyclerView = this.f121353i;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        o.o("recyclerView");
        throw null;
    }

    public final FinderRefreshLayout c() {
        FinderRefreshLayout finderRefreshLayout = this.f121351g;
        if (finderRefreshLayout != null) {
            return finderRefreshLayout;
        }
        o.o("rlLayout");
        throw null;
    }
}
