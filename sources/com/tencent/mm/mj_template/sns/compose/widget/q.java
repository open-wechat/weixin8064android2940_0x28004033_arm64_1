package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final di5.p f66076a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f66077b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f66078c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f66079d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f66080e;

    /* renamed from: f, reason: collision with root package name */
    public final int f66081f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f66082g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f66083h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f66084i;

    /* renamed from: j, reason: collision with root package name */
    public final v0.g0 f66085j;

    public q(di5.p contentCompose, di5.a targetHeightPxOnOpenGetter, di5.a targetHeightPxOnCloseGetter, di5.a availableScreenHeightPxGetter, boolean z16, int i16, di5.l lVar, di5.l lVar2, di5.l lVar3, v0.g0 customEasing) {
        kotlin.jvm.internal.o.g(contentCompose, "contentCompose");
        kotlin.jvm.internal.o.g(targetHeightPxOnOpenGetter, "targetHeightPxOnOpenGetter");
        kotlin.jvm.internal.o.g(targetHeightPxOnCloseGetter, "targetHeightPxOnCloseGetter");
        kotlin.jvm.internal.o.g(availableScreenHeightPxGetter, "availableScreenHeightPxGetter");
        kotlin.jvm.internal.o.g(customEasing, "customEasing");
        this.f66076a = contentCompose;
        this.f66077b = targetHeightPxOnOpenGetter;
        this.f66078c = targetHeightPxOnCloseGetter;
        this.f66079d = availableScreenHeightPxGetter;
        this.f66080e = z16;
        this.f66081f = i16;
        this.f66082g = lVar;
        this.f66083h = lVar2;
        this.f66084i = lVar3;
        this.f66085j = customEasing;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f66076a, qVar.f66076a) && kotlin.jvm.internal.o.b(this.f66077b, qVar.f66077b) && kotlin.jvm.internal.o.b(this.f66078c, qVar.f66078c) && kotlin.jvm.internal.o.b(this.f66079d, qVar.f66079d) && this.f66080e == qVar.f66080e && this.f66081f == qVar.f66081f && kotlin.jvm.internal.o.b(this.f66082g, qVar.f66082g) && kotlin.jvm.internal.o.b(this.f66083h, qVar.f66083h) && kotlin.jvm.internal.o.b(this.f66084i, qVar.f66084i) && kotlin.jvm.internal.o.b(this.f66085j, qVar.f66085j);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f66076a.hashCode() * 31) + this.f66077b.hashCode()) * 31) + this.f66078c.hashCode()) * 31) + this.f66079d.hashCode()) * 31) + Boolean.hashCode(this.f66080e)) * 31) + Integer.hashCode(this.f66081f)) * 31;
        di5.l lVar = this.f66082g;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        di5.l lVar2 = this.f66083h;
        int iHashCode3 = (iHashCode2 + (lVar2 == null ? 0 : lVar2.hashCode())) * 31;
        di5.l lVar3 = this.f66084i;
        return ((iHashCode3 + (lVar3 != null ? lVar3.hashCode() : 0)) * 31) + this.f66085j.hashCode();
    }

    public String toString() {
        return "ArgumentsForAnimationValueBottomSheetContent(contentCompose=" + this.f66076a + ", targetHeightPxOnOpenGetter=" + this.f66077b + ", targetHeightPxOnCloseGetter=" + this.f66078c + ", availableScreenHeightPxGetter=" + this.f66079d + ", isVisible=" + this.f66080e + ", animDuration=" + this.f66081f + ", animStartCallback=" + this.f66082g + ", animFinishCallback=" + this.f66083h + ", onRemainHeightUpdate=" + this.f66084i + ", customEasing=" + this.f66085j + ')';
    }

    public /* synthetic */ q(di5.p pVar, di5.a aVar, di5.a aVar2, di5.a aVar3, boolean z16, int i16, di5.l lVar, di5.l lVar2, di5.l lVar3, v0.g0 g0Var, int i17, kotlin.jvm.internal.i iVar) {
        this(pVar, aVar, aVar2, aVar3, z16, (i17 & 32) != 0 ? 300 : i16, lVar, lVar2, lVar3, (i17 & 512) != 0 ? v0.i0.f377476b : g0Var);
    }
}
