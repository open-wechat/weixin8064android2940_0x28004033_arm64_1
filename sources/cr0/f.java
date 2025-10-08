package cr0;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f extends h {

    /* renamed from: a, reason: collision with root package name */
    public final String f205478a;

    /* renamed from: b, reason: collision with root package name */
    public final long f205479b;

    /* renamed from: c, reason: collision with root package name */
    public final int f205480c;

    /* renamed from: d, reason: collision with root package name */
    public final long f205481d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f205482e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f205483f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f205484g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String templateId, long j16, int i16, long j17, com.tencent.mm.protobuf.g gVar, boolean z16, boolean z17) {
        super(null);
        o.g(templateId, "templateId");
        this.f205478a = templateId;
        this.f205479b = j16;
        this.f205480c = i16;
        this.f205481d = j17;
        this.f205482e = gVar;
        this.f205483f = z16;
        this.f205484g = z17;
    }

    public String toString() {
        return "Normal(templateId='" + this.f205478a + "', templateTabId=" + this.f205479b + ", templatePosition=" + this.f205480c + ", templateVersion=" + this.f205481d + ", sessionBuffer=" + this.f205482e + ", isFavorite=" + this.f205483f + ", isAIGC=" + this.f205484g + ')';
    }
}
