package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f161292a;

    /* renamed from: b, reason: collision with root package name */
    public final mv5 f161293b;

    public h2(String snsId, mv5 comment) {
        kotlin.jvm.internal.o.g(snsId, "snsId");
        kotlin.jvm.internal.o.g(comment, "comment");
        this.f161292a = snsId;
        this.f161293b = comment;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
            return true;
        }
        if (!(obj instanceof h2)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
            return false;
        }
        h2 h2Var = (h2) obj;
        if (!kotlin.jvm.internal.o.b(this.f161292a, h2Var.f161292a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f161293b, h2Var.f161293b);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
        int iHashCode = (this.f161292a.hashCode() * 31) + this.f161293b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
        String str = "SnsCommentMediaLoadItem(snsId=" + this.f161292a + ", comment=" + this.f161293b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
        return str;
    }
}
