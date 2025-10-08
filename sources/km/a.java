package km;

import java.util.Calendar;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public Calendar f291343a;

    /* renamed from: b, reason: collision with root package name */
    public int f291344b;

    /* renamed from: c, reason: collision with root package name */
    public int f291345c;

    /* renamed from: d, reason: collision with root package name */
    public int f291346d;

    /* renamed from: e, reason: collision with root package name */
    public long f291347e;

    /* renamed from: f, reason: collision with root package name */
    public long f291348f;

    public a(int i16, int i17, int i18) {
        this.f291346d = i16;
        this.f291345c = i17;
        this.f291344b = i18;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (aVar.f291344b == this.f291344b && aVar.f291345c == this.f291345c && aVar.f291346d == this.f291346d) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "{ year: " + this.f291346d + ", month: " + this.f291345c + ", day: " + this.f291344b + " }";
    }

    public a(long j16) {
        this.f291347e = j16;
        if (this.f291343a == null) {
            this.f291343a = Calendar.getInstance();
        }
        this.f291343a.setTimeInMillis(j16);
        this.f291345c = this.f291343a.get(2);
        this.f291346d = this.f291343a.get(1);
        this.f291344b = this.f291343a.get(5);
    }
}
