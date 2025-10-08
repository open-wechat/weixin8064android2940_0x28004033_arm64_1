package tg5;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f364355a;

    /* renamed from: b, reason: collision with root package name */
    public final long f364356b;

    /* renamed from: c, reason: collision with root package name */
    public final int f364357c;

    /* renamed from: d, reason: collision with root package name */
    public final int f364358d;

    public b(long j16, long j17, int i16, int i17) {
        this.f364355a = j16;
        this.f364356b = j17;
        this.f364357c = i16;
        this.f364358d = i17;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LyricCharacter -> ");
        sb6.append("mStartTime:" + this.f364355a);
        sb6.append(", mDuration:" + this.f364356b);
        sb6.append(", mStart:" + this.f364357c);
        sb6.append(", mEnd:" + this.f364358d);
        return sb6.toString();
    }
}
