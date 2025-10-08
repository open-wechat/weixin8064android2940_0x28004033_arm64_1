package rf;

import com.google.protobuf.e9;
import com.google.protobuf.j6;
import com.google.protobuf.k6;
import com.google.protobuf.l6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.sa;
import com.google.protobuf.t4;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class t extends l6 implements u {
    private static final t DEFAULT_INSTANCE = new t();
    private static final e9 PARSER = new r();
    public static final int RGBA_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private k2 rgba_;

    public static t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.f344807g;
    }

    public static s newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static t parseDelimitedFrom(InputStream inputStream) {
        return (t) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static t parseFrom(ByteBuffer byteBuffer) {
        return (t) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return super.equals(obj);
        }
        t tVar = (t) obj;
        if (hasRgba() != tVar.hasRgba()) {
            return false;
        }
        return (!hasRgba() || getRgba().equals(tVar.getRgba())) && this.unknownFields.equals(tVar.unknownFields);
    }

    public e9 getParserForType() {
        return PARSER;
    }

    public k2 getRgba() {
        k2 k2Var = this.rgba_;
        return k2Var == null ? k2.getDefaultInstance() : k2Var;
    }

    public l2 getRgbaOrBuilder() {
        return getRgba();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = (this.rgba_ != null ? 0 + com.google.protobuf.k0.n(1, getRgba()) : 0) + this.unknownFields.getSerializedSize();
        this.memoizedSize = iN;
        return iN;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasRgba() {
        return this.rgba_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasRgba()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getRgba().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344808h;
        j6Var.c(t.class, s.class);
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
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new t();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.rgba_ != null) {
            k0Var.J(1, getRgba());
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static s newBuilder(t tVar) {
        s builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(tVar);
        return builder;
    }

    public static t parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (t) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private t(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static t parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (t) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static t parseFrom(com.google.protobuf.y yVar) {
        return (t) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public t getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public s toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new s(null);
        }
        s sVar = new s(null);
        sVar.e(this);
        return sVar;
    }

    public static t parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (t) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public s newBuilderForType() {
        return newBuilder();
    }

    private t() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static t parseFrom(byte[] bArr) {
        return (t) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public s newBuilderForType(r5 r5Var) {
        return new s(r5Var, null);
    }

    public static t parseFrom(byte[] bArr, t4 t4Var) {
        return (t) PARSER.parseFrom(bArr, t4Var);
    }

    private t(com.google.protobuf.d0 d0Var, t4 t4Var) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF != 10) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                k2 k2Var = this.rgba_;
                                j2 builder = k2Var != null ? k2Var.toBuilder() : null;
                                k2 k2Var2 = (k2) d0Var.v(k2.parser(), t4Var);
                                this.rgba_ = k2Var2;
                                if (builder != null) {
                                    builder.f(k2Var2);
                                    this.rgba_ = builder.buildPartial();
                                }
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = this;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = this;
                    throw e17;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static t parseFrom(InputStream inputStream) {
        return (t) l6.parseWithIOException(PARSER, inputStream);
    }

    public static t parseFrom(InputStream inputStream, t4 t4Var) {
        return (t) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static t parseFrom(com.google.protobuf.d0 d0Var) {
        return (t) l6.parseWithIOException(PARSER, d0Var);
    }

    public static t parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (t) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
