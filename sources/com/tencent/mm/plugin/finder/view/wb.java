package com.tencent.mm.plugin.finder.view;

import wq4.ym2;

/* loaded from: classes2.dex */
public final class wb {

    /* renamed from: a, reason: collision with root package name */
    public final ym2 f125251a;

    /* renamed from: b, reason: collision with root package name */
    public final String f125252b;

    public wb(ym2 coupon, String noticeId) {
        kotlin.jvm.internal.o.g(coupon, "coupon");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        this.f125251a = coupon;
        this.f125252b = noticeId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) obj;
        return kotlin.jvm.internal.o.b(this.f125251a, wbVar.f125251a) && kotlin.jvm.internal.o.b(this.f125252b, wbVar.f125252b);
    }

    public int hashCode() {
        return (this.f125251a.hashCode() * 31) + this.f125252b.hashCode();
    }

    public String toString() {
        return "SuccessDialogData(coupon=" + this.f125251a + ", noticeId=" + this.f125252b + ')';
    }
}
