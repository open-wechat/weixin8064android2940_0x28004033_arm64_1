package com.tencent.mm.app;

/* loaded from: classes6.dex */
public enum o2 implements bf0.a {
    INSTANCE;

    @Override // bf0.a
    public void a(int i16, String str, String str2, Object... objArr) {
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j(str, str2, objArr);
            return;
        }
        if (i16 == 5) {
            com.tencent.mm.sdk.platformtools.m2.s(str, str2, objArr);
        } else if (i16 == 6) {
            com.tencent.mm.sdk.platformtools.m2.e(str, str2, objArr);
        } else {
            if (i16 != 7) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e(str, str2, objArr);
        }
    }
}
