package com.tencent.mm.plugin.finder.assist;

import wq4.h40;
import wq4.z05;

/* loaded from: classes3.dex */
public abstract class n9 {
    public static final h40 a(z05 z05Var) {
        kotlin.jvm.internal.o.g(z05Var, "<this>");
        if (z05Var.getInteger(10) == 1) {
            try {
                h40 h40Var = new h40();
                com.tencent.mm.protobuf.g byteString = z05Var.getByteString(11);
                h40Var.parseFrom(byteString != null ? byteString.g() : null);
                return h40Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("ProductFuncObject", "getFirstCouponInfoInJumpInfo " + e16, null);
            }
        }
        return null;
    }
}
