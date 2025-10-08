package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class hn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm f106901d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn(dm dmVar) {
        super(0);
        this.f106901d = dmVar;
    }

    @Override // di5.a
    public Object invoke() {
        MMPAGView mMPAGView = this.f106901d.f106412n.f106544f;
        if (mMPAGView != null) {
            mMPAGView.d();
        }
        return oh5.f0.f319900a;
    }
}
