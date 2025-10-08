package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;

/* loaded from: classes3.dex */
public final class zl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ dm f109317d;

    /* renamed from: e */
    public final /* synthetic */ Integer f109318e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl(dm dmVar, Integer num) {
        super(0);
        this.f109317d = dmVar;
        this.f109318e = num;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveGiftTextView finderLiveGiftTextView = this.f109317d.f106412n.f106545g;
        if (finderLiveGiftTextView != null) {
            finderLiveGiftTextView.setText("x" + this.f109318e);
        }
        return oh5.f0.f319900a;
    }
}
