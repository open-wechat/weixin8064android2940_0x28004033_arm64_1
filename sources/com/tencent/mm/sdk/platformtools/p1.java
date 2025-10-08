package com.tencent.mm.sdk.platformtools;

import com.tencent.stubs.logger.Log;

/* loaded from: classes11.dex */
public class p1 implements Log.Logger {

    /* renamed from: a, reason: collision with root package name */
    public static final v55.d1 f182417a = new o1();

    public p1(o1 o1Var) {
    }

    @Override // com.tencent.stubs.logger.Log.Logger
    public boolean isLoggable(String str, int i16) {
        return true;
    }

    @Override // com.tencent.stubs.logger.Log.Logger
    public void println(int i16, String str, String str2) {
        if (i16 == 4) {
            m2.j(str, str2, null);
        } else if (i16 == 5) {
            m2.s(str, str2, null);
        } else {
            if (i16 != 6) {
                return;
            }
            m2.e(str, str2, null);
        }
    }
}
