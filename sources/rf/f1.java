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
public final class f1 extends l6 implements g1 {
    public static final int ORIGIN_FIELD_NUMBER = 1;
    public static final int SIZE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private g2 origin_;
    private g2 size_;
    private static final f1 DEFAULT_INSTANCE = new f1();
    private static final e9 PARSER = new d1();

    public static f1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.f344805e;
    }

    public static e1 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static f1 parseDelimitedFrom(InputStream inputStream) {
        return (f1) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static f1 parseFrom(ByteBuffer byteBuffer) {
        return (f1) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return super.equals(obj);
        }
        f1 f1Var = (f1) obj;
        if (hasOrigin() != f1Var.hasOrigin()) {
            return false;
        }
        if ((!hasOrigin() || getOrigin().equals(f1Var.getOrigin())) && hasSize() == f1Var.hasSize()) {
            return (!hasSize() || getSize().equals(f1Var.getSize())) && this.unknownFields.equals(f1Var.unknownFields);
        }
        return false;
    }

    public g2 getOrigin() {
        g2 g2Var = this.origin_;
        return g2Var == null ? g2.getDefaultInstance() : g2Var;
    }

    public h2 getOriginOrBuilder() {
        return getOrigin();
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
        int iN = this.origin_ != null ? 0 + com.google.protobuf.k0.n(1, getOrigin()) : 0;
        if (this.size_ != null) {
            iN += com.google.protobuf.k0.n(2, getSize());
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public g2 getSize() {
        g2 g2Var = this.size_;
        return g2Var == null ? g2.getDefaultInstance() : g2Var;
    }

    public h2 getSizeOrBuilder() {
        return getSize();
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasOrigin() {
        return this.origin_ != null;
    }

    public boolean hasSize() {
        return this.size_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasOrigin()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getOrigin().hashCode();
        }
        if (hasSize()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getSize().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344806f;
        j6Var.c(f1.class, e1.class);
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
        return new f1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.origin_ != null) {
            k0Var.J(1, getOrigin());
        }
        if (this.size_ != null) {
            k0Var.J(2, getSize());
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static e1 newBuilder(f1 f1Var) {
        e1 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(f1Var);
        return builder;
    }

    public static f1 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (f1) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private f1(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static f1 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (f1) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static f1 parseFrom(com.google.protobuf.y yVar) {
        return (f1) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public f1 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public e1 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new e1(null);
        }
        e1 e1Var = new e1(null);
        e1Var.e(this);
        return e1Var;
    }

    public static f1 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (f1) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public e1 newBuilderForType() {
        return newBuilder();
    }

    private f1() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static f1 parseFrom(byte[] bArr) {
        return (f1) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public e1 newBuilderForType(r5 r5Var) {
        return new e1(r5Var, null);
    }

    public static f1 parseFrom(byte[] bArr, t4 t4Var) {
        return (f1) PARSER.parseFrom(bArr, t4Var);
    }

    private f1(com.google.protobuf.d0 d0Var, t4 t4Var) {
        f2 builder;
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            g2 g2Var = this.origin_;
                            builder = g2Var != null ? g2Var.toBuilder() : null;
                            g2 g2Var2 = (g2) d0Var.v(g2.parser(), t4Var);
                            this.origin_ = g2Var2;
                            if (builder != null) {
                                builder.e(g2Var2);
                                this.origin_ = builder.buildPartial();
                            }
                        } else if (iF != 18) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            g2 g2Var3 = this.size_;
                            builder = g2Var3 != null ? g2Var3.toBuilder() : null;
                            g2 g2Var4 = (g2) d0Var.v(g2.parser(), t4Var);
                            this.size_ = g2Var4;
                            if (builder != null) {
                                builder.e(g2Var4);
                                this.size_ = builder.buildPartial();
                            }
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

    public static f1 parseFrom(InputStream inputStream) {
        return (f1) l6.parseWithIOException(PARSER, inputStream);
    }

    public static f1 parseFrom(InputStream inputStream, t4 t4Var) {
        return (f1) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static f1 parseFrom(com.google.protobuf.d0 d0Var) {
        return (f1) l6.parseWithIOException(PARSER, d0Var);
    }

    public static f1 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (f1) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
