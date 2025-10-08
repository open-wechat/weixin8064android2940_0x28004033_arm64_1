package ji1;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallSizeAndPosInfo;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final BallInfo f280147a;

    /* renamed from: b, reason: collision with root package name */
    public final BallSizeAndPosInfo f280148b;

    public c(BallInfo info, BallSizeAndPosInfo ballSizeAndPos) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(ballSizeAndPos, "ballSizeAndPos");
        this.f280147a = info;
        this.f280148b = ballSizeAndPos;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f280147a, cVar.f280147a) && kotlin.jvm.internal.o.b(this.f280148b, cVar.f280148b);
    }

    public int hashCode() {
        return (this.f280147a.hashCode() * 31) + this.f280148b.hashCode();
    }

    public String toString() {
        return "FloatBallClickBallInfo(info=" + this.f280147a + ", ballSizeAndPos=" + this.f280148b + ')';
    }
}
