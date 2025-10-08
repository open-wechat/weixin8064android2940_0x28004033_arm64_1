package com.tencent.mm.plugin.finder.live.plugin;

import wq4.p02;

/* loaded from: classes3.dex */
public final class vk0 {

    /* renamed from: a, reason: collision with root package name */
    public final z52.h f108752a;

    /* renamed from: b, reason: collision with root package name */
    public p02 f108753b;

    public vk0(z52.h giftInfo, p02 p02Var) {
        kotlin.jvm.internal.o.g(giftInfo, "giftInfo");
        this.f108752a = giftInfo;
        this.f108753b = p02Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk0)) {
            return false;
        }
        vk0 vk0Var = (vk0) obj;
        return kotlin.jvm.internal.o.b(this.f108752a, vk0Var.f108752a) && kotlin.jvm.internal.o.b(this.f108753b, vk0Var.f108753b);
    }

    public int hashCode() {
        int iHashCode = this.f108752a.hashCode() * 31;
        p02 p02Var = this.f108753b;
        return iHashCode + (p02Var == null ? 0 : p02Var.hashCode());
    }

    public String toString() {
        return "PrepareRewardSendInfo(giftInfo=" + this.f108752a + ", prepareResp=" + this.f108753b + ')';
    }
}
