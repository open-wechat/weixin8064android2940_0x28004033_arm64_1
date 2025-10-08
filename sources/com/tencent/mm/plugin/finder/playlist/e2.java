package com.tencent.mm.plugin.finder.playlist;

import wq4.ss0;

/* loaded from: classes2.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f115389a;

    /* renamed from: b, reason: collision with root package name */
    public final String f115390b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f115391c;

    /* renamed from: d, reason: collision with root package name */
    public ss0 f115392d;

    /* renamed from: e, reason: collision with root package name */
    public final qi2.m f115393e;

    /* renamed from: f, reason: collision with root package name */
    public final String f115394f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f115395g;

    public e2(long j16, String nonceId, boolean z16, ss0 ss0Var, qi2.m mVar, String authorUsername) {
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(authorUsername, "authorUsername");
        this.f115389a = j16;
        this.f115390b = nonceId;
        this.f115391c = z16;
        this.f115392d = ss0Var;
        this.f115393e = mVar;
        this.f115394f = authorUsername;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return this.f115389a == e2Var.f115389a && kotlin.jvm.internal.o.b(this.f115390b, e2Var.f115390b) && this.f115391c == e2Var.f115391c && kotlin.jvm.internal.o.b(this.f115392d, e2Var.f115392d) && kotlin.jvm.internal.o.b(this.f115393e, e2Var.f115393e) && kotlin.jvm.internal.o.b(this.f115394f, e2Var.f115394f);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f115389a) * 31) + this.f115390b.hashCode()) * 31) + Boolean.hashCode(this.f115391c)) * 31;
        ss0 ss0Var = this.f115392d;
        int iHashCode2 = (iHashCode + (ss0Var == null ? 0 : ss0Var.hashCode())) * 31;
        qi2.m mVar = this.f115393e;
        return ((iHashCode2 + (mVar != null ? mVar.hashCode() : 0)) * 31) + this.f115394f.hashCode();
    }

    public String toString() {
        return "FinderPlayListInitParam(feedId=" + this.f115389a + ", nonceId=" + this.f115390b + ", isSelfFeed=" + this.f115391c + ", collectionInfo=" + this.f115392d + ", paidCollectionData=" + this.f115393e + ", authorUsername=" + this.f115394f + ')';
    }
}
