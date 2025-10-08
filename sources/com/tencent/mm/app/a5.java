package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class a5 extends x4 {

    /* renamed from: b */
    public final int f50643b;

    /* renamed from: c */
    public final String f50644c;

    /* renamed from: d */
    public final String f50645d;

    public a5(int i16, String str, String str2) {
        super(null);
        this.f50643b = i16;
        this.f50644c = str;
        this.f50645d = str2;
    }

    @Override // com.tencent.mm.app.x4
    public void a() {
        String str = this.f50645d;
        String str2 = this.f51254a;
        String str3 = this.f50644c;
        int i16 = this.f50643b;
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PendingLogAndReport", "[%s @ %s] %s", str3, str2, str);
        } else if (i16 == 5) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PendingLogAndReport", "[%s @ %s] %s", str3, str2, str);
        } else {
            if (i16 != 6) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PendingLogAndReport", "[%s @ %s] %s", str3, str2, str);
        }
    }
}
