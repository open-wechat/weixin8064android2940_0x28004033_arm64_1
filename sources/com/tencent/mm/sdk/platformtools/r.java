package com.tencent.mm.sdk.platformtools;

import java.io.PrintWriter;
import java.io.Writer;

/* loaded from: classes11.dex */
public class r implements com.tencent.mm.app.z3 {
    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        if (th6 instanceof OutOfMemoryError) {
            t.b(new PrintWriter((Writer) new s(), false), 1048576L, -1);
        }
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
    }
}
