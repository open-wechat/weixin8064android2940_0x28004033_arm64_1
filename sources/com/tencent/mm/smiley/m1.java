package com.tencent.mm.smiley;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class m1 {
    public m1(kotlin.jvm.internal.i iVar) {
    }

    public final s1 a() {
        if (s1.f182885n == null) {
            synchronized (s1.class) {
                if (s1.f182885n == null) {
                    Context context = a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    s1.f182885n = new s1(context, null);
                    if (a3.q()) {
                        m2.j("MicroMsg.QQSmileyManager", "checkNewEmoji", null);
                    }
                }
            }
        }
        s1 s1Var = s1.f182885n;
        kotlin.jvm.internal.o.d(s1Var);
        return s1Var;
    }
}
