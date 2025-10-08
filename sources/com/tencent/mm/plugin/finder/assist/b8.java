package com.tencent.mm.plugin.finder.assist;

import gf5.a20;
import gf5.jx;
import gf5.m20;
import wq4.eb2;

/* loaded from: classes2.dex */
public final class b8 {

    /* renamed from: a, reason: collision with root package name */
    public static final b8 f96558a = new b8();

    public final jx a(eb2 radio) {
        a20 from;
        kotlin.jvm.internal.o.g(radio, "radio");
        com.tencent.mm.protobuf.g byteString = radio.getByteString(1);
        if (com.tencent.mm.sdk.platformtools.x8.M0(byteString != null ? byteString.f181696a : null)) {
            return null;
        }
        try {
            m20 from2 = new m20().parseFrom(byteString != null ? byteString.f181696a : null);
            com.tencent.mm.protobuf.g byteString2 = radio.getByteString(2);
            if (com.tencent.mm.sdk.platformtools.x8.M0(byteString2 != null ? byteString2.f181696a : null)) {
                from = null;
            } else {
                a20 a20Var = new a20();
                com.tencent.mm.protobuf.g byteString3 = radio.getByteString(2);
                from = a20Var.parseFrom(byteString3 != null ? byteString3.f181696a : null);
            }
            x74.l lVar = x74.l.f421331a;
            kotlin.jvm.internal.o.d(from2);
            return lVar.a(from2, from);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FinderTingDataConvert", "tingItemFromListenPlayableInfoBuff ex " + e16.getMessage(), null);
            return null;
        }
    }
}
