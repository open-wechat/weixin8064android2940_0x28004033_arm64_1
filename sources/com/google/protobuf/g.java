package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public abstract class g implements e9 {

    /* renamed from: a */
    public static final t4 f26707a = t4.a();

    public final o8 a(o8 o8Var) throws y6 {
        if (o8Var == null || o8Var.isInitialized()) {
            return o8Var;
        }
        pa paVarNewUninitializedMessageException = o8Var instanceof f ? ((f) o8Var).newUninitializedMessageException() : new pa(o8Var);
        paVarNewUninitializedMessageException.getClass();
        y6 y6Var = new y6(paVarNewUninitializedMessageException.getMessage());
        y6Var.f27355d = o8Var;
        throw y6Var;
    }

    @Override // com.google.protobuf.e9
    public o8 parseDelimitedFrom(InputStream inputStream, t4 t4Var) throws IOException {
        o8 o8VarM23parsePartialDelimitedFrom = m23parsePartialDelimitedFrom(inputStream, t4Var);
        a(o8VarM23parsePartialDelimitedFrom);
        return o8VarM23parsePartialDelimitedFrom;
    }

    /* renamed from: parsePartialDelimitedFrom */
    public o8 m23parsePartialDelimitedFrom(InputStream inputStream, t4 t4Var) throws IOException {
        try {
            int i16 = inputStream.read();
            if (i16 == -1) {
                return null;
            }
            return m28parsePartialFrom((InputStream) new d(inputStream, d0.y(i16, inputStream)), t4Var);
        } catch (IOException e16) {
            throw new y6(e16);
        }
    }

    @Override // com.google.protobuf.e9
    public o8 parseDelimitedFrom(InputStream inputStream) {
        return parseDelimitedFrom(inputStream, f26707a);
    }

    /* renamed from: parsePartialDelimitedFrom */
    public o8 m22parsePartialDelimitedFrom(InputStream inputStream) {
        return m23parsePartialDelimitedFrom(inputStream, f26707a);
    }

    /* renamed from: parsePartialFrom */
    public o8 m24parsePartialFrom(d0 d0Var) {
        return (o8) parsePartialFrom(d0Var, f26707a);
    }

    /* renamed from: parsePartialFrom */
    public o8 m26parsePartialFrom(y yVar, t4 t4Var) throws y6 {
        d0 d0VarN = yVar.n();
        o8 o8Var = (o8) parsePartialFrom(d0VarN, t4Var);
        try {
            d0VarN.a(0);
            return o8Var;
        } catch (y6 e16) {
            e16.f27355d = o8Var;
            throw e16;
        }
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(d0 d0Var, t4 t4Var) throws y6 {
        o8 o8Var = (o8) parsePartialFrom(d0Var, t4Var);
        a(o8Var);
        return o8Var;
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(d0 d0Var) {
        return parseFrom(d0Var, f26707a);
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(y yVar, t4 t4Var) throws y6 {
        o8 o8VarM26parsePartialFrom = m26parsePartialFrom(yVar, t4Var);
        a(o8VarM26parsePartialFrom);
        return o8VarM26parsePartialFrom;
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(y yVar) {
        return parseFrom(yVar, f26707a);
    }

    /* renamed from: parsePartialFrom */
    public o8 m25parsePartialFrom(y yVar) {
        return m26parsePartialFrom(yVar, f26707a);
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(ByteBuffer byteBuffer) {
        return parseFrom(byteBuffer, f26707a);
    }

    @Override // 
    /* renamed from: parsePartialFrom */
    public o8 mo31parsePartialFrom(byte[] bArr, int i16, int i17, t4 t4Var) throws y6 {
        d0 d0VarI = d0.i(bArr, i16, i17, false);
        o8 o8Var = (o8) parsePartialFrom(d0VarI, t4Var);
        try {
            d0VarI.a(0);
            return o8Var;
        } catch (y6 e16) {
            e16.f27355d = o8Var;
            throw e16;
        }
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(ByteBuffer byteBuffer, t4 t4Var) throws y6 {
        d0 d0VarH = d0.h(byteBuffer, false);
        o8 o8Var = (o8) parsePartialFrom(d0VarH, t4Var);
        try {
            d0VarH.a(0);
            a(o8Var);
            return o8Var;
        } catch (y6 e16) {
            e16.f27355d = o8Var;
            throw e16;
        }
    }

    /* renamed from: parsePartialFrom */
    public o8 m30parsePartialFrom(byte[] bArr, int i16, int i17) {
        return mo31parsePartialFrom(bArr, i16, i17, f26707a);
    }

    /* renamed from: parsePartialFrom */
    public o8 m32parsePartialFrom(byte[] bArr, t4 t4Var) {
        return mo31parsePartialFrom(bArr, 0, bArr.length, t4Var);
    }

    /* renamed from: parseFrom */
    public o8 m21parseFrom(byte[] bArr, int i16, int i17, t4 t4Var) throws y6 {
        o8 o8VarMo31parsePartialFrom = mo31parsePartialFrom(bArr, i16, i17, t4Var);
        a(o8VarMo31parsePartialFrom);
        return o8VarMo31parsePartialFrom;
    }

    /* renamed from: parsePartialFrom */
    public o8 m29parsePartialFrom(byte[] bArr) {
        return mo31parsePartialFrom(bArr, 0, bArr.length, f26707a);
    }

    /* renamed from: parseFrom */
    public o8 m20parseFrom(byte[] bArr, int i16, int i17) {
        return m21parseFrom(bArr, i16, i17, f26707a);
    }

    /* renamed from: parsePartialFrom */
    public o8 m28parsePartialFrom(InputStream inputStream, t4 t4Var) throws y6 {
        d0 d0VarG = d0.g(inputStream);
        o8 o8Var = (o8) parsePartialFrom(d0VarG, t4Var);
        try {
            d0VarG.a(0);
            return o8Var;
        } catch (y6 e16) {
            e16.f27355d = o8Var;
            throw e16;
        }
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(byte[] bArr, t4 t4Var) {
        return m21parseFrom(bArr, 0, bArr.length, t4Var);
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(byte[] bArr) {
        return parseFrom(bArr, f26707a);
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(InputStream inputStream, t4 t4Var) throws y6 {
        o8 o8VarM28parsePartialFrom = m28parsePartialFrom(inputStream, t4Var);
        a(o8VarM28parsePartialFrom);
        return o8VarM28parsePartialFrom;
    }

    @Override // com.google.protobuf.e9
    public o8 parseFrom(InputStream inputStream) {
        return parseFrom(inputStream, f26707a);
    }

    /* renamed from: parsePartialFrom */
    public o8 m27parsePartialFrom(InputStream inputStream) {
        return m28parsePartialFrom(inputStream, f26707a);
    }
}
