package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.playlist.FinderPlayListDrawer;

/* loaded from: classes2.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPlayListDrawer f127467d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(FinderPlayListDrawer finderPlayListDrawer) {
        super(1);
        this.f127467d = finderPlayListDrawer;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderPlayListDrawer finderPlayListDrawer = this.f127467d;
        if (finderPlayListDrawer != null) {
            finderPlayListDrawer.t(it);
        }
        return oh5.f0.f319900a;
    }
}
