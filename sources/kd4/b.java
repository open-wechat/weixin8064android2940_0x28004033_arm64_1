package kd4;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public int f288538b;

    /* renamed from: c, reason: collision with root package name */
    public long f288539c;

    /* renamed from: d, reason: collision with root package name */
    public long f288540d;

    /* renamed from: g, reason: collision with root package name */
    public String f288543g;

    /* renamed from: h, reason: collision with root package name */
    public long f288544h;

    /* renamed from: i, reason: collision with root package name */
    public long f288545i;

    /* renamed from: j, reason: collision with root package name */
    public String f288546j;

    /* renamed from: a, reason: collision with root package name */
    public String f288537a = "";

    /* renamed from: e, reason: collision with root package name */
    public String f288541e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f288542f = "";

    /* renamed from: k, reason: collision with root package name */
    public boolean f288547k = true;

    public final b a() {
        if (this.f288547k) {
            this.f288538b++;
            this.f288547k = false;
            long j16 = this.f288544h;
            boolean z16 = x8.f182599a;
            e(System.currentTimeMillis() - j16);
            this.f288540d += System.currentTimeMillis() - this.f288544h;
        }
        return this;
    }

    public final b b() {
        this.f288538b++;
        long j16 = this.f288544h;
        boolean z16 = x8.f182599a;
        e(System.currentTimeMillis() - j16);
        this.f288540d += System.currentTimeMillis() - this.f288544h;
        return this;
    }

    public final c c() {
        return new c(this.f288537a, this.f288538b, this.f288539c, this.f288540d, this.f288541e, this.f288542f, this.f288543g);
    }

    public final b d(long j16) {
        this.f288541e += '_' + j16;
        boolean z16 = x8.f182599a;
        this.f288544h = System.currentTimeMillis();
        return this;
    }

    public final b e(long j16) {
        this.f288542f += '_' + j16;
        this.f288545i = j16;
        this.f288539c = Math.max(j16, this.f288539c);
        return this;
    }

    public final b f(String side) {
        o.g(side, "side");
        this.f288537a = side;
        return this;
    }

    public final b g(String tag) {
        o.g(tag, "tag");
        this.f288543g = tag;
        return this;
    }
}
