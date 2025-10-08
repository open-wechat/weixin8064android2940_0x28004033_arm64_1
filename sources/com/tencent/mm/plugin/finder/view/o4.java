package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;

/* loaded from: classes2.dex */
public final class o4 {

    /* renamed from: a */
    public final FinderItem f124714a;

    /* renamed from: b */
    public final boolean f124715b;

    /* renamed from: c */
    public final long f124716c;

    /* renamed from: d */
    public final boolean f124717d;

    /* renamed from: e */
    public final boolean f124718e;

    /* renamed from: f */
    public final ld0 f124719f;

    public o4(FinderItem feedObj, boolean z16, long j16, boolean z17, boolean z18, ld0 ld0Var) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        this.f124714a = feedObj;
        this.f124715b = z16;
        this.f124716c = j16;
        this.f124717d = z17;
        this.f124718e = z18;
        this.f124719f = ld0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return kotlin.jvm.internal.o.b(this.f124714a, o4Var.f124714a) && this.f124715b == o4Var.f124715b && this.f124716c == o4Var.f124716c && this.f124717d == o4Var.f124717d && this.f124718e == o4Var.f124718e && kotlin.jvm.internal.o.b(this.f124719f, o4Var.f124719f);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f124714a.hashCode() * 31) + Boolean.hashCode(this.f124715b)) * 31) + Long.hashCode(this.f124716c)) * 31) + Boolean.hashCode(this.f124717d)) * 31) + Boolean.hashCode(this.f124718e)) * 31;
        ld0 ld0Var = this.f124719f;
        return iHashCode + (ld0Var == null ? 0 : ld0Var.hashCode());
    }

    public String toString() {
        return "DrawerOpenData(feedObj=" + this.f124714a + ", isSingleMode=" + this.f124715b + ", refCommentId=" + this.f124716c + ", blinkRefComment=" + this.f124717d + ", showFooter=" + this.f124718e + ", replyCommentObj=" + this.f124719f + ')';
    }
}
