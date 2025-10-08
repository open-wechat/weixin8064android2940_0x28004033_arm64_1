package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.accessibility.uitl.AccUtil;

@cv4.b
/* loaded from: classes6.dex */
public final class j extends bv4.w implements l2 {

    /* renamed from: d, reason: collision with root package name */
    public final at4.g f85235d = AccUtil.INSTANCE.getListenersOwner();

    @Override // com.tencent.mm.plugin.appbrand.utils.l2
    public boolean isEnable() {
        return AccUtil.INSTANCE.isAccessibilityEnabled();
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.l2
    public at4.g r8() {
        return this.f85235d;
    }
}
