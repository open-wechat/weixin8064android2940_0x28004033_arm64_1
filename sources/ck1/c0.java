package ck1;

import android.content.Context;

/* loaded from: classes12.dex */
public class c0 extends vw4.c {

    /* renamed from: e */
    public static vw4.b f24443e;

    /* renamed from: d */
    public String f24444d;

    public c0(Object obj) {
        super(1, obj);
    }

    @Override // vw4.c
    public void a(Context context, vw4.a aVar, Object... objArr) {
        Object obj = this.f387032b;
        if (obj instanceof String) {
            this.f24444d = (String) obj;
        }
    }

    @Override // vw4.c
    public vw4.a b() {
        return new b0();
    }

    @Override // vw4.c
    public vw4.b c() {
        if (f24443e == null) {
            f24443e = new a0(this);
        }
        return f24443e;
    }
}
