package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostHelperUI f121605d;

    /* renamed from: e */
    public final /* synthetic */ String f121606e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(FinderLivePostHelperUI finderLivePostHelperUI, String str) {
        super(1);
        this.f121605d = finderLivePostHelperUI;
        this.f121606e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FinderLivePostHelperUI finderLivePostHelperUI = this.f121605d;
        if (zBooleanValue) {
            FinderLivePostHelperUI.V6(finderLivePostHelperUI, this.f121606e, 10000);
        } else {
            finderLivePostHelperUI.setResult(-1, new Intent());
            finderLivePostHelperUI.finish();
            finderLivePostHelperUI.overridePendingTransition(0, 0);
        }
        return oh5.f0.f319900a;
    }
}
