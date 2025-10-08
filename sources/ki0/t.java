package ki0;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class t implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public String f289670d;

    /* renamed from: e, reason: collision with root package name */
    public int f289671e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f289672f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f289673g;

    /* renamed from: h, reason: collision with root package name */
    public int f289674h;

    /* renamed from: i, reason: collision with root package name */
    public String f289675i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f289676m;

    /* renamed from: n, reason: collision with root package name */
    public int f289677n;

    public t(String str) {
        this.f289671e = 0;
        this.f289672f = false;
        this.f289673g = true;
        this.f289674h = 50;
        this.f289675i = "";
        this.f289676m = false;
        this.f289670d = str;
    }

    public String a() {
        return this.f289670d;
    }

    public void b(int i16) {
        this.f289677n = i16;
    }

    public String toString() {
        return "RemoteUserConfig{mUserName='" + this.f289670d + "', mSeatPosition=" + this.f289677n + '}';
    }

    public t(String str, int i16) {
        this.f289672f = false;
        this.f289673g = true;
        this.f289674h = 50;
        this.f289675i = "";
        this.f289676m = false;
        this.f289670d = str;
        this.f289671e = i16;
    }
}
