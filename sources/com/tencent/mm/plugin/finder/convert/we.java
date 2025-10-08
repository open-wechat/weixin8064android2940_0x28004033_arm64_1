package com.tencent.mm.plugin.finder.convert;

import android.animation.AnimatorSet;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class we extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f99181d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f99182e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe f99183f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(boolean z16, ViewGroup viewGroup, xe xeVar) {
        super(1);
        this.f99181d = z16;
        this.f99182e = viewGroup;
        this.f99183f = xeVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AnimatorSet animatorSet = (AnimatorSet) obj;
        if (!this.f99181d && animatorSet != null) {
            ViewGroup viewGroup = this.f99182e;
            animatorSet.addListener(new ve(viewGroup, viewGroup, this.f99183f));
        }
        if (animatorSet != null) {
            animatorSet.start();
        }
        return oh5.f0.f319900a;
    }
}
