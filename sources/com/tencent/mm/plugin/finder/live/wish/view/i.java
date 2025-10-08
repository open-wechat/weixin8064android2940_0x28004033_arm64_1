package com.tencent.mm.plugin.finder.live.wish.view;

import android.content.Context;
import android.view.View;
import b32.a1;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import oh5.f0;
import pp2.f5;
import pp2.m9;
import wq4.wo1;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f113855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f113856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(w wVar, View view) {
        super(0);
        this.f113855d = wVar;
        this.f113856e = view;
    }

    @Override // di5.a
    public Object invoke() {
        FinderJumpInfo finderJumpInfo;
        wo1 wo1Var = this.f113855d.f113894k;
        if (wo1Var != null && (finderJumpInfo = (FinderJumpInfo) wo1Var.getCustom(5)) != null) {
            ((f5) n0.c(f5.class)).getClass();
            a1 a1Var = a1.f11528a;
            Context context = this.f113856e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            m9.e(a1Var, context, finderJumpInfo, null, null, false, 28, null);
        }
        return f0.f319900a;
    }
}
