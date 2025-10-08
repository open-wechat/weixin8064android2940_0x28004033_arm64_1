package com.tencent.mm.sdk.platformtools;

import java.util.HashSet;

/* loaded from: classes11.dex */
public class u6 implements eh.d {
    @Override // eh.d
    public void loadLibrary(String str) {
        if (((HashSet) v6.f182557b).contains(str)) {
            eo.d0.o(str);
        } else {
            eo.d0.n(str);
        }
    }
}
