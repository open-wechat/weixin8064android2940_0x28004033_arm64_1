package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import x52.nl;

/* loaded from: classes.dex */
public final class l8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostHelperUI f121779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(FinderLivePostHelperUI finderLivePostHelperUI) {
        super(1);
        this.f121779d = finderLivePostHelperUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FinderLivePostHelperUI finderLivePostHelperUI = this.f121779d;
        if (zBooleanValue) {
            Intent intent = new Intent();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PRECHECK_BOOLEAN_SYNC, Boolean.TRUE);
            nl.f420402a.s(1);
            intent.putExtra("PRECHECK_RESULT", 1);
            finderLivePostHelperUI.setResult(-1, intent);
        }
        finderLivePostHelperUI.finish();
        return oh5.f0.f319900a;
    }
}
