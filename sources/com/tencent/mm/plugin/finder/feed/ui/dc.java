package com.tencent.mm.plugin.finder.feed.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class dc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePrecheckLicenseUI f104182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI) {
        super(0);
        this.f104182d = finderLivePrecheckLicenseUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new xb(new WeakReference(this.f104182d));
    }
}
