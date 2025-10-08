package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.autogen.mmdata.rpt.FinderCommentResourceLoadingStruct;
import wq4.e30;

/* loaded from: classes13.dex */
public final class w0 implements oj0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f99121a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99122b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f99123c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f99124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e30 f99125e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f99126f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f99127g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f99128h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f99129i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f99130j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f99131k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f99132l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f99133m;

    public w0(l1 l1Var, c75.s0 s0Var, long j16, long j17, e30 e30Var, ViewGroup viewGroup, View view, View view2, View view3, long j18, kotlin.jvm.internal.h0 h0Var, String str, kotlin.jvm.internal.g0 g0Var) {
        this.f99121a = l1Var;
        this.f99122b = s0Var;
        this.f99123c = j16;
        this.f99124d = j17;
        this.f99125e = e30Var;
        this.f99126f = viewGroup;
        this.f99127g = view;
        this.f99128h = view2;
        this.f99129i = view3;
        this.f99130j = j18;
        this.f99131k = h0Var;
        this.f99132l = str;
        this.f99133m = g0Var;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        l1.n(this.f99121a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "imageLoader: download:" + z16, null);
        FinderCommentResourceLoadingStruct finderCommentResourceLoadingStruct = new FinderCommentResourceLoadingStruct();
        finderCommentResourceLoadingStruct.q(ah0.v.t(this.f99124d));
        finderCommentResourceLoadingStruct.p(ah0.v.t(this.f99123c));
        finderCommentResourceLoadingStruct.f53840f = 2L;
        finderCommentResourceLoadingStruct.f53841g = !z16 ? 1L : 0L;
        finderCommentResourceLoadingStruct.f53842h = System.currentTimeMillis() - this.f99130j;
        finderCommentResourceLoadingStruct.f53843i = finderCommentResourceLoadingStruct.b("Url", (String) this.f99131k.f292782d, true);
        finderCommentResourceLoadingStruct.f53846l = finderCommentResourceLoadingStruct.b("Token", this.f99132l, true);
        finderCommentResourceLoadingStruct.f53844j = this.f99133m.f292780d;
        finderCommentResourceLoadingStruct.k();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(2091L, z16 ? 2L : 3L, 1L, false);
        l1 l1Var = this.f99121a;
        c75.s0 s0Var = this.f99122b;
        long j16 = this.f99123c;
        long j17 = this.f99124d;
        e30 e30Var = this.f99125e;
        ViewGroup loadLayout = this.f99126f;
        kotlin.jvm.internal.o.f(loadLayout, "$loadLayout");
        View loadProgress = this.f99127g;
        kotlin.jvm.internal.o.f(loadProgress, "$loadProgress");
        View loadFailIcon = this.f99128h;
        kotlin.jvm.internal.o.f(loadFailIcon, "$loadFailIcon");
        View loadFailText = this.f99129i;
        kotlin.jvm.internal.o.f(loadFailText, "$loadFailText");
        l1.o(l1Var, s0Var, j16, j17, e30Var, loadLayout, loadProgress, loadFailIcon, loadFailText, z16);
    }
}
