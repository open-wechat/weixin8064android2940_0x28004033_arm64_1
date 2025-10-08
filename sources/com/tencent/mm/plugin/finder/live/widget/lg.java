package com.tencent.mm.plugin.finder.live.widget;

import java.util.Set;

/* loaded from: classes3.dex */
public final class lg implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ah f112424d;

    public lg(ah ahVar) {
        this.f112424d = ahVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFansModifyGiftWidget", "[landScapeKeyBoardObserve] show:" + bool, null);
        if (bool.booleanValue()) {
            return;
        }
        Set set = ah.H;
        this.f112424d.e();
    }
}
