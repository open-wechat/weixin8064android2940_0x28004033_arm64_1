package com.tencent.mm.pluginsdk.model;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class l3 {

    /* renamed from: a */
    public static volatile l3 f179067a;

    public static l3 a() {
        if (f179067a == null) {
            synchronized (l3.class) {
                if (f179067a == null) {
                    f179067a = new l3();
                }
            }
        }
        return f179067a;
    }

    public k3 b(int i16, Bundle bundle) {
        return i16 != 1 ? i16 != 2 ? new g3() : new n0(bundle) : new p3();
    }
}
