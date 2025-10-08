package com.tencent.mm.plugin.finder.service;

import nt0.wa;
import nt0.z7;

/* loaded from: classes7.dex */
public final class w2 implements wa {
    public w2() {
        oh5.h.a(v2.f118799d);
    }

    @Override // nt0.wa
    public z7 Ec() {
        return new u2();
    }

    @Override // nt0.wa
    public boolean Of(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return i16 == 2 || com.tencent.mm.storage.d3.L3(str) || com.tencent.mm.storage.d3.O3(str) || com.tencent.mm.storage.d3.N3(str);
    }
}
