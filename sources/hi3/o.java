package hi3;

import wq4.oh0;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final l f261956a;

    /* renamed from: b, reason: collision with root package name */
    public final String f261957b;

    /* renamed from: c, reason: collision with root package name */
    public final String f261958c;

    /* renamed from: d, reason: collision with root package name */
    public final String f261959d;

    /* renamed from: e, reason: collision with root package name */
    public final long f261960e;

    /* renamed from: f, reason: collision with root package name */
    public final String f261961f;

    /* renamed from: g, reason: collision with root package name */
    public final oh0 f261962g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f261963h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f261964i;

    /* renamed from: j, reason: collision with root package name */
    public final String f261965j;

    /* renamed from: k, reason: collision with root package name */
    public final String f261966k;

    /* renamed from: l, reason: collision with root package name */
    public final int f261967l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f261968m;

    public o(l lVar, String str, String str2, String str3, long j16, String str4, oh0 oh0Var, com.tencent.mm.protobuf.g gVar, boolean z16, String authorName, String authorImageURL, int i16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        l rvType = (i17 & 1) != 0 ? l.f261950f : lVar;
        String templateId = (i17 & 2) != 0 ? "" : str;
        String displayName = (i17 & 4) != 0 ? "" : str2;
        String templateDescUrl = (i17 & 8) != 0 ? "" : str3;
        long j17 = (i17 & 16) != 0 ? 0L : j16;
        String previewImageUrl = (i17 & 32) == 0 ? str4 : "";
        oh0 oh0Var2 = (i17 & 64) != 0 ? null : oh0Var;
        com.tencent.mm.protobuf.g gVar2 = (i17 & 128) == 0 ? gVar : null;
        kotlin.jvm.internal.o.g(rvType, "rvType");
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(displayName, "displayName");
        kotlin.jvm.internal.o.g(templateDescUrl, "templateDescUrl");
        kotlin.jvm.internal.o.g(previewImageUrl, "previewImageUrl");
        kotlin.jvm.internal.o.g(authorName, "authorName");
        kotlin.jvm.internal.o.g(authorImageURL, "authorImageURL");
        this.f261956a = rvType;
        this.f261957b = templateId;
        this.f261958c = displayName;
        this.f261959d = templateDescUrl;
        this.f261960e = j17;
        this.f261961f = previewImageUrl;
        this.f261962g = oh0Var2;
        this.f261963h = gVar2;
        this.f261964i = z16;
        this.f261965j = authorName;
        this.f261966k = authorImageURL;
        this.f261967l = i16;
        this.f261968m = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f261956a == oVar.f261956a && kotlin.jvm.internal.o.b(this.f261957b, oVar.f261957b) && kotlin.jvm.internal.o.b(this.f261958c, oVar.f261958c) && kotlin.jvm.internal.o.b(this.f261959d, oVar.f261959d) && this.f261960e == oVar.f261960e && kotlin.jvm.internal.o.b(this.f261961f, oVar.f261961f) && kotlin.jvm.internal.o.b(this.f261962g, oVar.f261962g) && kotlin.jvm.internal.o.b(this.f261963h, oVar.f261963h) && this.f261964i == oVar.f261964i && kotlin.jvm.internal.o.b(this.f261965j, oVar.f261965j) && kotlin.jvm.internal.o.b(this.f261966k, oVar.f261966k) && this.f261967l == oVar.f261967l && this.f261968m == oVar.f261968m;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f261956a.hashCode() * 31) + this.f261957b.hashCode()) * 31) + this.f261958c.hashCode()) * 31) + this.f261959d.hashCode()) * 31) + Long.hashCode(this.f261960e)) * 31) + this.f261961f.hashCode()) * 31;
        oh0 oh0Var = this.f261962g;
        int iHashCode2 = (iHashCode + (oh0Var == null ? 0 : oh0Var.hashCode())) * 31;
        com.tencent.mm.protobuf.g gVar = this.f261963h;
        return ((((((((((iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f261964i)) * 31) + this.f261965j.hashCode()) * 31) + this.f261966k.hashCode()) * 31) + Integer.hashCode(this.f261967l)) * 31) + Boolean.hashCode(this.f261968m);
    }

    public String toString() {
        return "ImproveRecordMaasTemplateItem(rvType=" + this.f261956a + ", templateId=" + this.f261957b + ", displayName=" + this.f261958c + ", templateDescUrl=" + this.f261959d + ", templateDescVersion=" + this.f261960e + ", previewImageUrl=" + this.f261961f + ", eventInfo=" + this.f261962g + ", sessionBuffer=" + this.f261963h + ", isFavorite=" + this.f261964i + ", authorName=" + this.f261965j + ", authorImageURL=" + this.f261966k + ", cameraPosition=" + this.f261967l + ", isAIGC=" + this.f261968m + ')';
    }
}
