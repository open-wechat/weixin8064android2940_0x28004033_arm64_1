package com.tencent.mm.protobuf;

import di5.l;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f181694d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        o.f(str, "format(...)");
        return str;
    }
}
