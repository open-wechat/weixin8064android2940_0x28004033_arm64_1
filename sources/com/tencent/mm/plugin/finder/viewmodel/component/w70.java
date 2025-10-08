package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class w70 {

    /* renamed from: a, reason: collision with root package name */
    public final BaseFinderFeed f128163a;

    /* renamed from: b, reason: collision with root package name */
    public v70 f128164b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f128165c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f128166d;

    public w70(BaseFinderFeed item, v70 showState, boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        showState = (i16 & 2) != 0 ? v70.f128074d : showState;
        z16 = (i16 & 4) != 0 ? false : z16;
        z17 = (i16 & 8) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(showState, "showState");
        this.f128163a = item;
        this.f128164b = showState;
        this.f128165c = z16;
        this.f128166d = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w70)) {
            return false;
        }
        w70 w70Var = (w70) obj;
        return kotlin.jvm.internal.o.b(this.f128163a, w70Var.f128163a) && this.f128164b == w70Var.f128164b && this.f128165c == w70Var.f128165c && this.f128166d == w70Var.f128166d;
    }

    public int hashCode() {
        return (((((this.f128163a.hashCode() * 31) + this.f128164b.hashCode()) * 31) + Boolean.hashCode(this.f128165c)) * 31) + Boolean.hashCode(this.f128166d);
    }

    public String toString() {
        return "TingEntryShowInfo(item=" + this.f128163a + ", showState=" + this.f128164b + ", isOpeningTing=" + this.f128165c + ", hasReportedRestSlideUp=" + this.f128166d + ')';
    }
}
