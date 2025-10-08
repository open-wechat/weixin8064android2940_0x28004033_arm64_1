package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f4 f98370d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98371e;

    /* renamed from: f */
    public final /* synthetic */ View f98372f;

    /* renamed from: g */
    public final /* synthetic */ ImageView f98373g;

    /* renamed from: h */
    public final /* synthetic */ TextView f98374h;

    /* renamed from: i */
    public final /* synthetic */ ImageView f98375i;

    /* renamed from: m */
    public final /* synthetic */ TextView f98376m;

    /* renamed from: n */
    public final /* synthetic */ View f98377n;

    /* renamed from: o */
    public final /* synthetic */ View f98378o;

    /* renamed from: p */
    public final /* synthetic */ int f98379p;

    public n3(f4 f4Var, c75.s0 s0Var, View view, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2, View view2, View view3, int i16) {
        this.f98370d = f4Var;
        this.f98371e = s0Var;
        this.f98372f = view;
        this.f98373g = imageView;
        this.f98374h = textView;
        this.f98375i = imageView2;
        this.f98376m = textView2;
        this.f98377n = view2;
        this.f98378o = view3;
        this.f98379p = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        f4 f4Var = this.f98370d;
        c75.s0 s0Var = this.f98371e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View feedCommentLayout = this.f98372f;
        kotlin.jvm.internal.o.f(feedCommentLayout, "$feedCommentLayout");
        ImageView avatarIv = this.f98373g;
        kotlin.jvm.internal.o.f(avatarIv, "$avatarIv");
        TextView nickNameTv = this.f98374h;
        kotlin.jvm.internal.o.f(nickNameTv, "$nickNameTv");
        ImageView imageView = this.f98375i;
        TextView textView = this.f98376m;
        View viewN = s0Var.n(R.id.c85);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        f4Var.B(context, feedCommentLayout, avatarIv, nickNameTv, imageView, textView, (TextView) viewN, s0Var.n(R.id.a_z), (TextView) s0Var.n(R.id.aa0), (TextView) s0Var.n(R.id.tr7), s0Var.n(R.id.lo4), s0Var.n(R.id.kr), (TextView) s0Var.n(R.id.ed9), this.f98377n, (TextView) s0Var.n(R.id.l23), (TextView) s0Var.n(R.id.jfu), s0Var.n(R.id.tjx));
        com.tencent.mm.ui.kj kjVar = new com.tencent.mm.ui.kj(feedCommentLayout);
        feedCommentLayout.setTouchDelegate(kjVar);
        View view = this.f98378o;
        if (view != null) {
            view.post(new m3(view, this.f98379p, kjVar));
        }
    }
}
