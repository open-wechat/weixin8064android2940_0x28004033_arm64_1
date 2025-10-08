package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;

/* loaded from: classes2.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikeDrawer f126184d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(FinderLikeDrawer finderLikeDrawer) {
        super(1);
        this.f126184d = finderLikeDrawer;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderLikeDrawer finderLikeDrawer = this.f126184d;
        if (finderLikeDrawer != null) {
            finderLikeDrawer.t(it);
        }
        return oh5.f0.f319900a;
    }
}
