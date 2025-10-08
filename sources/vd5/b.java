package vd5;

import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f381157a;

    /* renamed from: b, reason: collision with root package name */
    public float f381158b;

    /* renamed from: c, reason: collision with root package name */
    public float f381159c;

    /* renamed from: d, reason: collision with root package name */
    public long f381160d;

    /* renamed from: e, reason: collision with root package name */
    public long f381161e;

    /* renamed from: f, reason: collision with root package name */
    public float f381162f;

    /* renamed from: g, reason: collision with root package name */
    public float f381163g;

    /* renamed from: h, reason: collision with root package name */
    public float f381164h;

    /* renamed from: i, reason: collision with root package name */
    public float f381165i;

    /* renamed from: j, reason: collision with root package name */
    public final ConcurrentLinkedQueue f381166j;

    public b(String str) {
        this.f381158b = 0.0f;
        this.f381159c = 0.0f;
        this.f381160d = 0L;
        this.f381161e = 0L;
        this.f381162f = 0.0f;
        this.f381163g = 0.0f;
        this.f381164h = 1.0f;
        this.f381165i = 0.0f;
        this.f381166j = new ConcurrentLinkedQueue();
        this.f381157a = str;
    }

    public boolean a() {
        return this.f381160d >= 5000 || this.f381159c >= 0.5f;
    }

    public String toString() {
        return this.f381157a + " " + this.f381159c + " " + a() + " " + this.f381166j.size();
    }

    public b(String str, float f16, long j16) {
        this.f381158b = 0.0f;
        this.f381159c = 0.0f;
        this.f381160d = 0L;
        this.f381161e = 0L;
        this.f381162f = 0.0f;
        this.f381163g = 0.0f;
        this.f381164h = 1.0f;
        this.f381165i = 0.0f;
        this.f381166j = new ConcurrentLinkedQueue();
        this.f381157a = str;
        this.f381159c = f16;
        this.f381160d = j16;
    }
}
