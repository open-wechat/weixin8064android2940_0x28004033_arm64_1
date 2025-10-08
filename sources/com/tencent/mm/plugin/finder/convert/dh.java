package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class dh {

    /* renamed from: a, reason: collision with root package name */
    public final sf2.l1 f97630a;

    /* renamed from: b, reason: collision with root package name */
    public final BaseFinderFeed f97631b;

    /* renamed from: c, reason: collision with root package name */
    public final int f97632c;

    /* renamed from: d, reason: collision with root package name */
    public final int f97633d;

    /* renamed from: e, reason: collision with root package name */
    public final int f97634e;

    public dh(sf2.l1 placeHolderFeed, BaseFinderFeed recommendPlayFeed, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(placeHolderFeed, "placeHolderFeed");
        kotlin.jvm.internal.o.g(recommendPlayFeed, "recommendPlayFeed");
        this.f97630a = placeHolderFeed;
        this.f97631b = recommendPlayFeed;
        this.f97632c = i16;
        this.f97633d = i17;
        this.f97634e = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dh)) {
            return false;
        }
        dh dhVar = (dh) obj;
        return kotlin.jvm.internal.o.b(this.f97630a, dhVar.f97630a) && kotlin.jvm.internal.o.b(this.f97631b, dhVar.f97631b) && this.f97632c == dhVar.f97632c && this.f97633d == dhVar.f97633d && this.f97634e == dhVar.f97634e;
    }

    public int hashCode() {
        return (((((((((int) this.f97630a.getItemId()) * 31) + this.f97631b.hashCode()) * 31) + Integer.hashCode(this.f97632c)) * 31) + Integer.hashCode(this.f97633d)) * 31) + Integer.hashCode(this.f97634e);
    }

    public String toString() {
        return "SocialHotViewTag(placeHolderFeed=" + this.f97630a + ", recommendPlayFeed=" + this.f97631b + ", placeHolderPosition=" + this.f97632c + ", targetTabType=" + this.f97633d + ", showType=" + this.f97634e + ')';
    }
}
