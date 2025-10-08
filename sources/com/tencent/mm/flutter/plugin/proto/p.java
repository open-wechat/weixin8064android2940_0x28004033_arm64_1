package com.tencent.mm.flutter.plugin.proto;

import com.google.protobuf.e9;
import com.google.protobuf.j6;
import com.google.protobuf.k6;
import com.google.protobuf.l6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.sa;
import com.google.protobuf.t4;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class p extends l6 implements r8 {
    public static final int OFFSETHEIGHT_FIELD_NUMBER = 1;
    public static final int OFFSETTOPFROMLISTSTART_FIELD_NUMBER = 3;
    public static final int OFFSETTOP_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private int offsetHeight_;
    private int offsetTopFromListStart_;
    private int offsetTop_;
    private static final p DEFAULT_INSTANCE = new p();

    @Deprecated
    public static final e9 PARSER = new n();

    public static p getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return l0.f64032i;
    }

    public static o newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static p parseDelimitedFrom(InputStream inputStream) {
        return (p) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static p parseFrom(ByteBuffer byteBuffer) {
        return (p) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return super.equals(obj);
        }
        p pVar = (p) obj;
        if (hasOffsetHeight() != pVar.hasOffsetHeight()) {
            return false;
        }
        if ((hasOffsetHeight() && getOffsetHeight() != pVar.getOffsetHeight()) || hasOffsetTop() != pVar.hasOffsetTop()) {
            return false;
        }
        if ((!hasOffsetTop() || getOffsetTop() == pVar.getOffsetTop()) && hasOffsetTopFromListStart() == pVar.hasOffsetTopFromListStart()) {
            return (!hasOffsetTopFromListStart() || getOffsetTopFromListStart() == pVar.getOffsetTopFromListStart()) && this.unknownFields.equals(pVar.unknownFields);
        }
        return false;
    }

    public int getOffsetHeight() {
        return this.offsetHeight_;
    }

    public int getOffsetTop() {
        return this.offsetTop_;
    }

    public int getOffsetTopFromListStart() {
        return this.offsetTopFromListStart_;
    }

    public e9 getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = (this.bitField0_ & 1) != 0 ? 0 + com.google.protobuf.k0.k(1, this.offsetHeight_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iK += com.google.protobuf.k0.k(2, this.offsetTop_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iK += com.google.protobuf.k0.k(3, this.offsetTopFromListStart_);
        }
        int serializedSize = iK + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasOffsetHeight() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasOffsetTop() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean hasOffsetTopFromListStart() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasOffsetHeight()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getOffsetHeight();
        }
        if (hasOffsetTop()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getOffsetTop();
        }
        if (hasOffsetTopFromListStart()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getOffsetTopFromListStart();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64033j;
        j6Var.c(p.class, o.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.memoizedIsInitialized;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!hasOffsetHeight()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (hasOffsetTop()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new p();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.bitField0_ & 1) != 0) {
            k0Var.H(1, this.offsetHeight_);
        }
        if ((this.bitField0_ & 2) != 0) {
            k0Var.H(2, this.offsetTop_);
        }
        if ((this.bitField0_ & 4) != 0) {
            k0Var.H(3, this.offsetTopFromListStart_);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static o newBuilder(p pVar) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(pVar);
    }

    public static p parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (p) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private p(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static p parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (p) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static p parseFrom(com.google.protobuf.y yVar) {
        return (p) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public p getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public o toBuilder() {
        g gVar = null;
        return this == DEFAULT_INSTANCE ? new o() : new o().mergeFrom(this);
    }

    public static p parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (p) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public o newBuilderForType() {
        return newBuilder();
    }

    private p() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static p parseFrom(byte[] bArr) {
        return (p) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public o newBuilderForType(r5 r5Var) {
        return new o(r5Var);
    }

    public static p parseFrom(byte[] bArr, t4 t4Var) {
        return (p) PARSER.parseFrom(bArr, t4Var);
    }

    private p(com.google.protobuf.d0 d0Var, t4 t4Var) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            this.bitField0_ |= 1;
                            this.offsetHeight_ = d0Var.t();
                        } else if (iF == 16) {
                            this.bitField0_ |= 2;
                            this.offsetTop_ = d0Var.t();
                        } else if (iF != 24) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.bitField0_ |= 4;
                            this.offsetTopFromListStart_ = d0Var.t();
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = this;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = this;
                    throw y6Var;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static p parseFrom(InputStream inputStream) {
        return (p) l6.parseWithIOException(PARSER, inputStream);
    }

    public static p parseFrom(InputStream inputStream, t4 t4Var) {
        return (p) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static p parseFrom(com.google.protobuf.d0 d0Var) {
        return (p) l6.parseWithIOException(PARSER, d0Var);
    }

    public static p parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (p) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
