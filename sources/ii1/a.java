package ii1;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes10.dex */
public final class a extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final BallInfo f270188d;

    /* renamed from: e, reason: collision with root package name */
    public int f270189e;

    public a(BallInfo floatBallInfo, int i16) {
        kotlin.jvm.internal.o.g(floatBallInfo, "floatBallInfo");
        this.f270188d = floatBallInfo;
        this.f270189e = i16;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        a other = (a) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this.f270188d, other.f270188d);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        a other = (a) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f270189e, other.f270189e);
    }

    @Override // pb3.a, c75.c
    public int h() {
        return 0;
    }

    @Override // pb3.d
    public String v() {
        StringBuilder sb6 = new StringBuilder();
        BallInfo ballInfo = this.f270188d;
        sb6.append(ballInfo.f87637g);
        sb6.append('-');
        sb6.append(ballInfo.f87634d);
        return sb6.toString();
    }
}
