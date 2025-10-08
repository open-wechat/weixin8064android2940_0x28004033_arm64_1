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
public final class p0 extends l6 implements q0 {
    public static final int ANCHOR_POINT_FIELD_NUMBER = 4;
    private static final p0 DEFAULT_INSTANCE = new p0();
    private static final e9 PARSER = new n0();
    public static final int POSITION_FIELD_NUMBER = 3;
    public static final int ROTATION_FIELD_NUMBER = 2;
    public static final int SCALE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private g2 anchorPoint_;
    private byte memoizedIsInitialized;
    private g2 position_;
    private float rotation_;
    private float scale_;

    public static p0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.f344817q;
    }

    public static o0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static p0 parseDelimitedFrom(InputStream inputStream) {
        return (p0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static p0 parseFrom(ByteBuffer byteBuffer) {
        return (p0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return super.equals(obj);
        }
        p0 p0Var = (p0) obj;
        if (Float.floatToIntBits(getScale()) != Float.floatToIntBits(p0Var.getScale()) || Float.floatToIntBits(getRotation()) != Float.floatToIntBits(p0Var.getRotation()) || hasPosition() != p0Var.hasPosition()) {
            return false;
        }
        if ((!hasPosition() || getPosition().equals(p0Var.getPosition())) && hasAnchorPoint() == p0Var.hasAnchorPoint()) {
            return (!hasAnchorPoint() || getAnchorPoint().equals(p0Var.getAnchorPoint())) && this.unknownFields.equals(p0Var.unknownFields);
        }
        return false;
    }

    public g2 getAnchorPoint() {
        g2 g2Var = this.anchorPoint_;
        return g2Var == null ? g2.getDefaultInstance() : g2Var;
    }

    public h2 getAnchorPointOrBuilder() {
        return getAnchorPoint();
    }

    public e9 getParserForType() {
        return PARSER;
    }

    public g2 getPosition() {
        g2 g2Var = this.position_;
        return g2Var == null ? g2.getDefaultInstance() : g2Var;
    }

    public h2 getPositionOrBuilder() {
        return getPosition();
    }

    public float getRotation() {
        return this.rotation_;
    }

    public float getScale() {
        return this.scale_;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        float f16 = this.scale_;
        int i17 = f16 != 0.0f ? 0 + com.google.protobuf.k0.i(1, f16) : 0;
        float f17 = this.rotation_;
        if (f17 != 0.0f) {
            i17 += com.google.protobuf.k0.i(2, f17);
        }
        if (this.position_ != null) {
            i17 += com.google.protobuf.k0.n(3, getPosition());
        }
        if (this.anchorPoint_ != null) {
            i17 += com.google.protobuf.k0.n(4, getAnchorPoint());
        }
        int serializedSize = i17 + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasAnchorPoint() {
        return this.anchorPoint_ != null;
    }

    public boolean hasPosition() {
        return this.position_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode()) * 37) + 1) * 53) + Float.floatToIntBits(getScale())) * 37) + 2) * 53) + Float.floatToIntBits(getRotation());
        if (hasPosition()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getPosition().hashCode();
        }
        if (hasAnchorPoint()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getAnchorPoint().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344818r;
        j6Var.c(p0.class, o0.class);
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
        return new p0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        float f16 = this.scale_;
        if (f16 != 0.0f) {
            k0Var.G(1, f16);
        }
        float f17 = this.rotation_;
        if (f17 != 0.0f) {
            k0Var.G(2, f17);
        }
        if (this.position_ != null) {
            k0Var.J(3, getPosition());
        }
        if (this.anchorPoint_ != null) {
            k0Var.J(4, getAnchorPoint());
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static o0 newBuilder(p0 p0Var) {
        o0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(p0Var);
        return builder;
    }

    public static p0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (p0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private p0(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static p0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (p0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static p0 parseFrom(com.google.protobuf.y yVar) {
        return (p0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public p0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public o0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new o0(null);
        }
        o0 o0Var = new o0(null);
        o0Var.e(this);
        return o0Var;
    }

    public static p0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (p0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public o0 newBuilderForType() {
        return newBuilder();
    }

    private p0() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static p0 parseFrom(byte[] bArr) {
        return (p0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public o0 newBuilderForType(r5 r5Var) {
        return new o0(r5Var, null);
    }

    public static p0 parseFrom(byte[] bArr, t4 t4Var) {
        return (p0) PARSER.parseFrom(bArr, t4Var);
    }

    private p0(com.google.protobuf.d0 d0Var, t4 t4Var) {
        f2 builder;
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
                                this.scale_ = d0Var.r();
                            } else if (iF != 21) {
                                if (iF == 26) {
                                    g2 g2Var = this.position_;
                                    builder = g2Var != null ? g2Var.toBuilder() : null;
                                    g2 g2Var2 = (g2) d0Var.v(g2.parser(), t4Var);
                                    this.position_ = g2Var2;
                                    if (builder != null) {
                                        builder.e(g2Var2);
                                        this.position_ = builder.buildPartial();
                                    }
                                } else if (iF != 34) {
                                    if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                    }
                                } else {
                                    g2 g2Var3 = this.anchorPoint_;
                                    builder = g2Var3 != null ? g2Var3.toBuilder() : null;
                                    g2 g2Var4 = (g2) d0Var.v(g2.parser(), t4Var);
                                    this.anchorPoint_ = g2Var4;
                                    if (builder != null) {
                                        builder.e(g2Var4);
                                        this.anchorPoint_ = builder.buildPartial();
                                    }
                                }
                            } else {
                                this.rotation_ = d0Var.r();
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

    public static p0 parseFrom(InputStream inputStream) {
        return (p0) l6.parseWithIOException(PARSER, inputStream);
    }

    public static p0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (p0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static p0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (p0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static p0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (p0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
