package com.tencent.mm.plugin.multitalk.model;

import k83.a5;

/* loaded from: classes13.dex */
public interface k {
    static /* synthetic */ void a(k kVar, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNickName");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        ((a5) kVar).r(str, z16);
    }
}
