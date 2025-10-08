package wx4;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f418061a;

    /* renamed from: b, reason: collision with root package name */
    public final BallInfo f418062b;

    /* renamed from: c, reason: collision with root package name */
    public final String f418063c;

    public q(long j16, BallInfo ballInfo, String talker) {
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f418061a = j16;
        this.f418062b = ballInfo;
        this.f418063c = talker;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f418061a == qVar.f418061a && kotlin.jvm.internal.o.b(this.f418062b, qVar.f418062b) && kotlin.jvm.internal.o.b(this.f418063c, qVar.f418063c);
    }

    public int hashCode() {
        return (((Long.hashCode(this.f418061a) * 31) + this.f418062b.hashCode()) * 31) + this.f418063c.hashCode();
    }

    public String toString() {
        return "ImageFloatBallData(msgId=" + this.f418061a + ", ballInfo=" + this.f418062b + ", talker=" + this.f418063c + ')';
    }
}
