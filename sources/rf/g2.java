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
public final class g2 extends l6 implements h2 {
    private static final g2 DEFAULT_INSTANCE = new g2();
    private static final e9 PARSER = new e2();
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private float x_;
    private float y_;

    public static g2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.f344801a;
    }

    public static f2 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static g2 parseDelimitedFrom(InputStream inputStream) {
        return (g2) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static g2 parseFrom(ByteBuffer byteBuffer) {
        return (g2) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return super.equals(obj);
        }
        g2 g2Var = (g2) obj;
        return Float.floatToIntBits(getX()) == Float.floatToIntBits(g2Var.getX()) && Float.floatToIntBits(getY()) == Float.floatToIntBits(g2Var.getY()) && this.unknownFields.equals(g2Var.unknownFields);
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
        float f16 = this.x_;
        int i17 = f16 != 0.0f ? 0 + com.google.protobuf.k0.i(1, f16) : 0;
        float f17 = this.y_;
        if (f17 != 0.0f) {
            i17 += com.google.protobuf.k0.i(2, f17);
        }
        int serializedSize = i17 + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public float getX() {
        return this.x_;
    }

    public float getY() {
        return this.y_;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode()) * 37) + 1) * 53) + Float.floatToIntBits(getX())) * 37) + 2) * 53) + Float.floatToIntBits(getY())) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344802b;
        j6Var.c(g2.class, f2.class);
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
        return new g2();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        float f16 = this.x_;
        if (f16 != 0.0f) {
            k0Var.G(1, f16);
        }
        float f17 = this.y_;
        if (f17 != 0.0f) {
            k0Var.G(2, f17);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static f2 newBuilder(g2 g2Var) {
        f2 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(g2Var);
        return builder;
    }

    public static g2 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (g2) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private g2(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static g2 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (g2) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static g2 parseFrom(com.google.protobuf.y yVar) {
        return (g2) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public g2 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public f2 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new f2(null);
        }
        f2 f2Var = new f2(null);
        f2Var.e(this);
        return f2Var;
    }

    public static g2 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (g2) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public f2 newBuilderForType() {
        return newBuilder();
    }

    private g2() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static g2 parseFrom(byte[] bArr) {
        return (g2) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public f2 newBuilderForType(r5 r5Var) {
        return new f2(r5Var, null);
    }

    public static g2 parseFrom(byte[] bArr, t4 t4Var) {
        return (g2) PARSER.parseFrom(bArr, t4Var);
    }

    private g2(com.google.protobuf.d0 d0Var, t4 t4Var) {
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
                            if (iF == 13) {
                                this.x_ = d0Var.r();
                            } else if (iF != 21) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                this.y_ = d0Var.r();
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

    public static g2 parseFrom(InputStream inputStream) {
        return (g2) l6.parseWithIOException(PARSER, inputStream);
    }

    public static g2 parseFrom(InputStream inputStream, t4 t4Var) {
        return (g2) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static g2 parseFrom(com.google.protobuf.d0 d0Var) {
        return (g2) l6.parseWithIOException(PARSER, d0Var);
    }

    public static g2 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (g2) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
