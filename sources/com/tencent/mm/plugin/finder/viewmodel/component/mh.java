package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class mh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ sh f127108d;

    /* renamed from: e */
    public final /* synthetic */ FinderThumbPlayerProxy f127109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh(sh shVar, FinderThumbPlayerProxy finderThumbPlayerProxy) {
        super(0);
        this.f127108d = shVar;
        this.f127109e = finderThumbPlayerProxy;
    }

    @Override // di5.a
    public Object invoke() {
        sh shVar = this.f127108d;
        shVar.n(true, 1);
        xm2.n9 fullSeekBar = shVar.getFullSeekBar();
        if (fullSeekBar != null) {
            fullSeekBar.v("HorizontalPlaySpeedChange");
        }
        this.f127109e.play();
        return oh5.f0.f319900a;
    }
}
