package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f165114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o94.y f165115e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ra f165116f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kr2 f165117g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f165118h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(y1 y1Var, o94.y yVar, ra raVar, kr2 kr2Var, View view) {
        super(0);
        this.f165114d = y1Var;
        this.f165115e = yVar;
        this.f165116f = raVar;
        this.f165117g = kr2Var;
        this.f165118h = view;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("popwindow onDismiss isClickOnBubbleTab:");
        y1 y1Var = this.f165114d;
        sb6.append(y1Var.f165133e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryTabBubbleUIC", sb6.toString(), null);
        boolean z16 = y1Var.f165133e;
        o94.y yVar = this.f165115e;
        if (!z16) {
            yVar.a(1, "", this.f165116f, this.f165117g);
        }
        y1Var.f165132d = yVar;
        this.f165118h.postDelayed(new v1(y1Var), 250L);
        return oh5.f0.f319900a;
    }
}
