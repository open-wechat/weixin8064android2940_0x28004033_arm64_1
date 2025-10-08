package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public interface e9 {
    Object parseDelimitedFrom(InputStream inputStream);

    Object parseDelimitedFrom(InputStream inputStream, t4 t4Var);

    Object parseFrom(d0 d0Var);

    Object parseFrom(d0 d0Var, t4 t4Var);

    Object parseFrom(y yVar);

    Object parseFrom(y yVar, t4 t4Var);

    Object parseFrom(InputStream inputStream);

    Object parseFrom(InputStream inputStream, t4 t4Var);

    Object parseFrom(ByteBuffer byteBuffer);

    Object parseFrom(ByteBuffer byteBuffer, t4 t4Var);

    Object parseFrom(byte[] bArr);

    Object parseFrom(byte[] bArr, t4 t4Var);

    Object parsePartialFrom(d0 d0Var, t4 t4Var);
}
