package ck1;

import android.content.Context;

/* loaded from: classes12.dex */
public class y1 extends vw4.c {

    /* renamed from: h */
    public static vw4.b f24574h;

    /* renamed from: d */
    public String f24575d;

    /* renamed from: e */
    public final long f24576e;

    /* renamed from: f */
    public final String f24577f;

    /* renamed from: g */
    public final int f24578g;

    public y1(Object obj, long j16, int i16, String str) {
        super(2, obj);
        this.f24576e = j16;
        this.f24577f = str;
        this.f24578g = i16;
    }

    @Override // vw4.c
    public void a(Context context, vw4.a aVar, Object... objArr) {
        this.f24575d = "";
    }

    @Override // vw4.c
    public vw4.a b() {
        return new x1();
    }

    @Override // vw4.c
    public vw4.b c() {
        if (f24574h == null) {
            f24574h = new w1(this);
        }
        return f24574h;
    }
}
