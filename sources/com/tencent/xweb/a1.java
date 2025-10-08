package com.tencent.xweb;

/* loaded from: classes6.dex */
public class a1 implements zf5.e {

    /* renamed from: b, reason: collision with root package name */
    public static a1 f204194b;

    /* renamed from: a, reason: collision with root package name */
    public zf5.e f204195a;

    public static synchronized a1 c() {
        if (f204194b == null) {
            f204194b = new a1();
        }
        return f204194b;
    }

    @Override // zf5.e
    public void a() {
        zf5.e eVar = this.f204195a;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // zf5.e
    public void b(String str) {
        zf5.e eVar = this.f204195a;
        if (eVar != null) {
            eVar.b(str);
        }
    }
}
