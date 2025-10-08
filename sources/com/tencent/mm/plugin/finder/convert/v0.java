package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import wq4.e30;

/* loaded from: classes2.dex */
public final class v0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f99046a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99047b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f99048c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f99049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e30 f99050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f99051f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f99052g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f99053h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f99054i;

    public v0(l1 l1Var, c75.s0 s0Var, long j16, long j17, e30 e30Var, ViewGroup viewGroup, View view, View view2, View view3) {
        this.f99046a = l1Var;
        this.f99047b = s0Var;
        this.f99048c = j16;
        this.f99049d = j17;
        this.f99050e = e30Var;
        this.f99051f = viewGroup;
        this.f99052g = view;
        this.f99053h = view2;
        this.f99054i = view3;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        l1.n(this.f99046a);
        StringBuilder sb6 = new StringBuilder("imageLoader: result:");
        sb6.append(bitmap != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
        l1 l1Var = this.f99046a;
        c75.s0 s0Var = this.f99047b;
        long j16 = this.f99048c;
        long j17 = this.f99049d;
        e30 e30Var = this.f99050e;
        ViewGroup loadLayout = this.f99051f;
        kotlin.jvm.internal.o.f(loadLayout, "$loadLayout");
        View loadProgress = this.f99052g;
        kotlin.jvm.internal.o.f(loadProgress, "$loadProgress");
        View loadFailIcon = this.f99053h;
        kotlin.jvm.internal.o.f(loadFailIcon, "$loadFailIcon");
        View loadFailText = this.f99054i;
        kotlin.jvm.internal.o.f(loadFailText, "$loadFailText");
        l1.o(l1Var, s0Var, j16, j17, e30Var, loadLayout, loadProgress, loadFailIcon, loadFailText, bitmap != null);
    }
}
