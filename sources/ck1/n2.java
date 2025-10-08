package ck1;

import android.content.Context;

/* loaded from: classes12.dex */
public class n2 extends vw4.c {

    /* renamed from: d, reason: collision with root package name */
    public static vw4.b f24520d;

    public n2(Object obj) {
        super(0, obj);
        this.f387033c = true;
    }

    @Override // vw4.c
    public void a(Context context, vw4.a aVar, Object... objArr) {
    }

    @Override // vw4.c
    public vw4.a b() {
        return new m2();
    }

    @Override // vw4.c
    public vw4.b c() {
        if (f24520d == null) {
            f24520d = new l2(this);
        }
        return f24520d;
    }
}
