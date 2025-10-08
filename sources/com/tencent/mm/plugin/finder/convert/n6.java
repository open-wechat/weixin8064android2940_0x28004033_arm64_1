package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a7 f98382d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98383e;

    /* renamed from: f */
    public final /* synthetic */ View f98384f;

    /* renamed from: g */
    public final /* synthetic */ ImageView f98385g;

    /* renamed from: h */
    public final /* synthetic */ TextView f98386h;

    /* renamed from: i */
    public final /* synthetic */ ImageView f98387i;

    /* renamed from: m */
    public final /* synthetic */ TextView f98388m;

    /* renamed from: n */
    public final /* synthetic */ View f98389n;

    /* renamed from: o */
    public final /* synthetic */ View f98390o;

    /* renamed from: p */
    public final /* synthetic */ int f98391p;

    public n6(a7 a7Var, c75.s0 s0Var, View view, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2, View view2, View view3, int i16) {
        this.f98382d = a7Var;
        this.f98383e = s0Var;
        this.f98384f = view;
        this.f98385g = imageView;
        this.f98386h = textView;
        this.f98387i = imageView2;
        this.f98388m = textView2;
        this.f98389n = view2;
        this.f98390o = view3;
        this.f98391p = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        a7 a7Var = this.f98382d;
        c75.s0 s0Var = this.f98383e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View mainArea = this.f98384f;
        kotlin.jvm.internal.o.f(mainArea, "$mainArea");
        ImageView avatarIv = this.f98385g;
        kotlin.jvm.internal.o.f(avatarIv, "$avatarIv");
        TextView nickNameTv = this.f98386h;
        kotlin.jvm.internal.o.f(nickNameTv, "$nickNameTv");
        ImageView imageView = this.f98387i;
        TextView textView = this.f98388m;
        View viewN = s0Var.n(R.id.c85);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        a7Var.B(context, mainArea, avatarIv, nickNameTv, imageView, textView, (TextView) viewN, s0Var.n(R.id.a_z), (TextView) s0Var.n(R.id.aa0), (TextView) s0Var.n(R.id.tr7), s0Var.n(R.id.lo4), s0Var.n(R.id.kr), (TextView) s0Var.n(R.id.ed9), this.f98389n, (TextView) s0Var.n(R.id.l23), (TextView) s0Var.n(R.id.jfu), s0Var.n(R.id.tjx));
        com.tencent.mm.ui.kj kjVar = new com.tencent.mm.ui.kj(mainArea);
        mainArea.setTouchDelegate(kjVar);
        View view = this.f98390o;
        if (view != null) {
            view.post(new m6(view, this.f98391p, kjVar));
        }
    }
}
