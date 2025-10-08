package bu0;

/* loaded from: classes8.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f17881a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17882b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17883c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17884d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17885e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17886f;

    public l(long j16, String frameSetName, String frameSetData, int i16, String cardId, int i17) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(frameSetData, "frameSetData");
        kotlin.jvm.internal.o.g(cardId, "cardId");
        this.f17881a = j16;
        this.f17882b = frameSetName;
        this.f17883c = frameSetData;
        this.f17884d = i16;
        this.f17885e = cardId;
        this.f17886f = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f17881a == lVar.f17881a && kotlin.jvm.internal.o.b(this.f17882b, lVar.f17882b) && kotlin.jvm.internal.o.b(this.f17883c, lVar.f17883c) && this.f17884d == lVar.f17884d && kotlin.jvm.internal.o.b(this.f17885e, lVar.f17885e) && this.f17886f == lVar.f17886f;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.f17881a) * 31) + this.f17882b.hashCode()) * 31) + this.f17883c.hashCode()) * 31) + Integer.hashCode(this.f17884d)) * 31) + this.f17885e.hashCode()) * 31) + Integer.hashCode(this.f17886f);
    }

    public String toString() {
        return "BizDynamicCardInfo(msgId=" + this.f17881a + ", frameSetName=" + this.f17882b + ", frameSetData=" + this.f17883c + ", pos=" + this.f17884d + ", cardId=" + this.f17885e + ", subPos=" + this.f17886f + ')';
    }
}
