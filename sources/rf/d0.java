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
public final class d0 extends l6 implements e0 {
    public static final int FLIP_MODE_FIELD_NUMBER = 3;
    public static final int ROTATION_MODE_FIELD_NUMBER = 2;
    public static final int SCALE_MODE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int flipMode_;
    private byte memoizedIsInitialized;
    private int rotationMode_;
    private int scaleMode_;
    private static final d0 DEFAULT_INSTANCE = new d0();
    private static final e9 PARSER = new b0();

    public static d0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.f344815o;
    }

    public static c0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static d0 parseDelimitedFrom(InputStream inputStream) {
        return (d0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static d0 parseFrom(ByteBuffer byteBuffer) {
        return (d0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return super.equals(obj);
        }
        d0 d0Var = (d0) obj;
        return this.scaleMode_ == d0Var.scaleMode_ && this.rotationMode_ == d0Var.rotationMode_ && this.flipMode_ == d0Var.flipMode_ && this.unknownFields.equals(d0Var.unknownFields);
    }

    public y getFlipMode() {
        y yVar;
        int i16 = this.flipMode_;
        if (i16 == 0) {
            yVar = y.ContentFlipModeNone;
        } else if (i16 == 1) {
            yVar = y.ContentFlipModeHorizontal;
        } else if (i16 == 2) {
            yVar = y.ContentFlipModeVertical;
        } else if (i16 != 3) {
            y yVar2 = y.ContentFlipModeNone;
            yVar = null;
        } else {
            yVar = y.ContentFlipModeHorizontalAndVertical;
        }
        return yVar == null ? y.UNRECOGNIZED : yVar;
    }

    public int getFlipModeValue() {
        return this.flipMode_;
    }

    public e9 getParserForType() {
        return PARSER;
    }

    public z getRotationMode() {
        z zVar;
        int i16 = this.rotationMode_;
        if (i16 == 0) {
            zVar = z.ContentRotationModeNone;
        } else if (i16 == 1) {
            zVar = z.ContentRotationModeCCW90;
        } else if (i16 == 2) {
            zVar = z.ContentRotationMode180;
        } else if (i16 != 3) {
            z zVar2 = z.ContentRotationModeNone;
            zVar = null;
        } else {
            zVar = z.ContentRotationModeCW90;
        }
        return zVar == null ? z.UNRECOGNIZED : zVar;
    }

    public int getRotationModeValue() {
        return this.rotationMode_;
    }

    public a0 getScaleMode() {
        a0 a0Var;
        int i16 = this.scaleMode_;
        if (i16 == 0) {
            a0Var = a0.ContentScaleModeCenter;
        } else if (i16 == 1) {
            a0Var = a0.ContentScaleModeFill;
        } else if (i16 == 2) {
            a0Var = a0.ContentScaleModeAspectFit;
        } else if (i16 != 3) {
            a0 a0Var2 = a0.ContentScaleModeCenter;
            a0Var = null;
        } else {
            a0Var = a0.ContentScaleModeAspectFill;
        }
        return a0Var == null ? a0.UNRECOGNIZED : a0Var;
    }

    public int getScaleModeValue() {
        return this.scaleMode_;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iF = this.scaleMode_ != a0.ContentScaleModeCenter.getNumber() ? 0 + com.google.protobuf.k0.f(1, this.scaleMode_) : 0;
        if (this.rotationMode_ != z.ContentRotationModeNone.getNumber()) {
            iF += com.google.protobuf.k0.f(2, this.rotationMode_);
        }
        if (this.flipMode_ != y.ContentFlipModeNone.getNumber()) {
            iF += com.google.protobuf.k0.f(3, this.flipMode_);
        }
        int serializedSize = iF + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((((com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode()) * 37) + 1) * 53) + this.scaleMode_) * 37) + 2) * 53) + this.rotationMode_) * 37) + 3) * 53) + this.flipMode_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344816p;
        j6Var.c(d0.class, c0.class);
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
        return new d0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.scaleMode_ != a0.ContentScaleModeCenter.getNumber()) {
            k0Var.H(1, this.scaleMode_);
        }
        if (this.rotationMode_ != z.ContentRotationModeNone.getNumber()) {
            k0Var.H(2, this.rotationMode_);
        }
        if (this.flipMode_ != y.ContentFlipModeNone.getNumber()) {
            k0Var.H(3, this.flipMode_);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static c0 newBuilder(d0 d0Var) {
        c0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(d0Var);
        return builder;
    }

    public static d0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (d0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private d0(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static d0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (d0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static d0 parseFrom(com.google.protobuf.y yVar) {
        return (d0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public d0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public c0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new c0(null);
        }
        c0 c0Var = new c0(null);
        c0Var.e(this);
        return c0Var;
    }

    public static d0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (d0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public c0 newBuilderForType() {
        return newBuilder();
    }

    private d0() {
        this.memoizedIsInitialized = (byte) -1;
        this.scaleMode_ = 0;
        this.rotationMode_ = 0;
        this.flipMode_ = 0;
    }

    public static d0 parseFrom(byte[] bArr) {
        return (d0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public c0 newBuilderForType(r5 r5Var) {
        return new c0(r5Var, null);
    }

    public static d0 parseFrom(byte[] bArr, t4 t4Var) {
        return (d0) PARSER.parseFrom(bArr, t4Var);
    }

    public static d0 parseFrom(InputStream inputStream) {
        return (d0) l6.parseWithIOException(PARSER, inputStream);
    }

    public static d0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (d0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    private d0(com.google.protobuf.d0 d0Var, t4 t4Var) {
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
                            this.scaleMode_ = d0Var.o();
                        } else if (iF == 16) {
                            this.rotationMode_ = d0Var.o();
                        } else if (iF != 24) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.flipMode_ = d0Var.o();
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

    public static d0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (d0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static d0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (d0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
