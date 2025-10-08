package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protobuf.j;
import wq4.bi4;

/* loaded from: classes2.dex */
public class NativeInfo extends e {
    public NativeInfo() {
        super(new j[]{j.c(1, "native_type", 2, false, 0), j.c(2, "necessary_params", 1, false, null), j.c(3, "necessary_params_bytes", 6, false, null), j.b(4, "next_object_info", 8, false, bi4.class, null)});
        this.__printBytes = true;
    }

    public static NativeInfo create() {
        return new NativeInfo();
    }

    public final int getNative_type() {
        return getInteger(0);
    }

    public final String getNecessary_params() {
        return getString(1);
    }

    public final g getNecessary_params_bytes() {
        return getByteString(2);
    }

    public final bi4 getNext_object_info() {
        return (bi4) getCustom(3);
    }

    public final NativeInfo setNative_type(int i16) {
        set(0, Integer.valueOf(i16));
        return this;
    }

    public final NativeInfo setNecessary_params(String str) {
        set(1, str);
        return this;
    }

    public final NativeInfo setNecessary_params_bytes(g gVar) {
        set(2, gVar);
        return this;
    }

    public final NativeInfo setNext_object_info(bi4 bi4Var) {
        set(3, bi4Var);
        return this;
    }
}
