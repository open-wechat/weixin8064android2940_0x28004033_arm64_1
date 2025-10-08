package gd5;

/* loaded from: classes15.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public int f237616a;

    /* renamed from: b, reason: collision with root package name */
    public String f237617b;

    public k(int i16, String str) {
        this(i16);
        if (l.b(str)) {
            return;
        }
        this.f237617b = str;
    }

    public boolean a() {
        return this.f237616a == 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof k) && ((k) obj).f237616a == this.f237616a;
    }

    public String toString() {
        return "SoterCoreResult{errCode=" + this.f237616a + ", errMsg='" + this.f237617b + "'}";
    }

    public k(int i16) {
        this.f237616a = i16;
        if (i16 == 0) {
            this.f237617b = "ok";
        } else if (i16 != 2) {
            this.f237617b = "errmsg not specified";
        } else {
            this.f237617b = "device not support soter";
        }
    }
}
