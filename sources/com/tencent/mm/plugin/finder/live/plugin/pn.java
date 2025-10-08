package com.tencent.mm.plugin.finder.live.plugin;

import wq4.m02;

/* loaded from: classes3.dex */
public final class pn {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f107872a;

    /* renamed from: b, reason: collision with root package name */
    public final String f107873b;

    /* renamed from: c, reason: collision with root package name */
    public final m02 f107874c;

    /* renamed from: d, reason: collision with root package name */
    public final int f107875d;

    public pn(tb2.e buContext, String sendGiftTargetUserName, m02 giftExtInfo, int i16) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(sendGiftTargetUserName, "sendGiftTargetUserName");
        kotlin.jvm.internal.o.g(giftExtInfo, "giftExtInfo");
        this.f107872a = buContext;
        this.f107873b = sendGiftTargetUserName;
        this.f107874c = giftExtInfo;
        this.f107875d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn)) {
            return false;
        }
        pn pnVar = (pn) obj;
        return kotlin.jvm.internal.o.b(this.f107872a, pnVar.f107872a) && kotlin.jvm.internal.o.b(this.f107873b, pnVar.f107873b) && kotlin.jvm.internal.o.b(this.f107874c, pnVar.f107874c) && this.f107875d == pnVar.f107875d;
    }

    public int hashCode() {
        return (((((this.f107872a.hashCode() * 31) + this.f107873b.hashCode()) * 31) + this.f107874c.hashCode()) * 31) + Integer.hashCode(this.f107875d);
    }

    public String toString() {
        return "LocalGiftMsgParams(buContext=" + this.f107872a + ", sendGiftTargetUserName=" + this.f107873b + ", giftExtInfo=" + this.f107874c + ", pk_extra_times_multi_100=" + this.f107875d + ')';
    }
}
