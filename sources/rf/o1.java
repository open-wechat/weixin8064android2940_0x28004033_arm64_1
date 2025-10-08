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
public final class o1 extends l6 implements p1 {
    public static final int LAYER_INDEX_FIELD_NUMBER = 6;
    public static final int LAYER_SPATIAL_DESC_FIELD_NUMBER = 4;
    public static final int LAYER_STYLE_FIELD_NUMBER = 3;
    public static final int MAXIMUM_WIDTH_FIELD_NUMBER = 5;
    public static final int TEXT_FIELD_NUMBER = 1;
    public static final int TEXT_STYLE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int layerIndex_;
    private p0 layerSpatialDesc_;
    private t0 layerStyle_;
    private float maximumWidth_;
    private byte memoizedIsInitialized;
    private s1 textStyle_;
    private volatile Object text_;
    private static final o1 DEFAULT_INSTANCE = new o1();
    private static final e9 PARSER = new m1();

    public static o1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.I;
    }

    public static n1 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static o1 parseDelimitedFrom(InputStream inputStream) {
        return (o1) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static o1 parseFrom(ByteBuffer byteBuffer) {
        return (o1) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return super.equals(obj);
        }
        o1 o1Var = (o1) obj;
        if (!getText().equals(o1Var.getText()) || hasTextStyle() != o1Var.hasTextStyle()) {
            return false;
        }
        if ((hasTextStyle() && !getTextStyle().equals(o1Var.getTextStyle())) || hasLayerStyle() != o1Var.hasLayerStyle()) {
            return false;
        }
        if ((!hasLayerStyle() || getLayerStyle().equals(o1Var.getLayerStyle())) && hasLayerSpatialDesc() == o1Var.hasLayerSpatialDesc()) {
            return (!hasLayerSpatialDesc() || getLayerSpatialDesc().equals(o1Var.getLayerSpatialDesc())) && Float.floatToIntBits(getMaximumWidth()) == Float.floatToIntBits(o1Var.getMaximumWidth()) && getLayerIndex() == o1Var.getLayerIndex() && this.unknownFields.equals(o1Var.unknownFields);
        }
        return false;
    }

    public int getLayerIndex() {
        return this.layerIndex_;
    }

    public p0 getLayerSpatialDesc() {
        p0 p0Var = this.layerSpatialDesc_;
        return p0Var == null ? p0.getDefaultInstance() : p0Var;
    }

    public q0 getLayerSpatialDescOrBuilder() {
        return getLayerSpatialDesc();
    }

    public t0 getLayerStyle() {
        t0 t0Var = this.layerStyle_;
        return t0Var == null ? t0.getDefaultInstance() : t0Var;
    }

    public u0 getLayerStyleOrBuilder() {
        return getLayerStyle();
    }

    public float getMaximumWidth() {
        return this.maximumWidth_;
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
        int iComputeStringSize = getTextBytes().isEmpty() ? 0 : 0 + l6.computeStringSize(1, this.text_);
        if (this.textStyle_ != null) {
            iComputeStringSize += com.google.protobuf.k0.n(2, getTextStyle());
        }
        if (this.layerStyle_ != null) {
            iComputeStringSize += com.google.protobuf.k0.n(3, getLayerStyle());
        }
        if (this.layerSpatialDesc_ != null) {
            iComputeStringSize += com.google.protobuf.k0.n(4, getLayerSpatialDesc());
        }
        float f16 = this.maximumWidth_;
        if (f16 != 0.0f) {
            iComputeStringSize += com.google.protobuf.k0.i(5, f16);
        }
        int i17 = this.layerIndex_;
        if (i17 != 0) {
            iComputeStringSize += com.google.protobuf.k0.k(6, i17);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public String getText() {
        Object obj = this.text_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.text_ = strS;
        return strS;
    }

    public com.google.protobuf.y getTextBytes() {
        Object obj = this.text_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.text_ = yVarJ;
        return yVarJ;
    }

    public s1 getTextStyle() {
        s1 s1Var = this.textStyle_;
        return s1Var == null ? s1.getDefaultInstance() : s1Var;
    }

    public t1 getTextStyleOrBuilder() {
        return getTextStyle();
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasLayerSpatialDesc() {
        return this.layerSpatialDesc_ != null;
    }

    public boolean hasLayerStyle() {
        return this.layerStyle_ != null;
    }

    public boolean hasTextStyle() {
        return this.textStyle_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode()) * 37) + 1) * 53) + getText().hashCode();
        if (hasTextStyle()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getTextStyle().hashCode();
        }
        if (hasLayerStyle()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getLayerStyle().hashCode();
        }
        if (hasLayerSpatialDesc()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getLayerSpatialDesc().hashCode();
        }
        int iFloatToIntBits = (((((((((iHashCode * 37) + 5) * 53) + Float.floatToIntBits(getMaximumWidth())) * 37) + 6) * 53) + getLayerIndex()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iFloatToIntBits;
        return iFloatToIntBits;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344800J;
        j6Var.c(o1.class, n1.class);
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
        return new o1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (!getTextBytes().isEmpty()) {
            l6.writeString(k0Var, 1, this.text_);
        }
        if (this.textStyle_ != null) {
            k0Var.J(2, getTextStyle());
        }
        if (this.layerStyle_ != null) {
            k0Var.J(3, getLayerStyle());
        }
        if (this.layerSpatialDesc_ != null) {
            k0Var.J(4, getLayerSpatialDesc());
        }
        float f16 = this.maximumWidth_;
        if (f16 != 0.0f) {
            k0Var.G(5, f16);
        }
        int i16 = this.layerIndex_;
        if (i16 != 0) {
            k0Var.H(6, i16);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static n1 newBuilder(o1 o1Var) {
        n1 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(o1Var);
        return builder;
    }

    public static o1 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (o1) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private o1(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static o1 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (o1) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static o1 parseFrom(com.google.protobuf.y yVar) {
        return (o1) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o1 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n1 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new n1(null);
        }
        n1 n1Var = new n1(null);
        n1Var.e(this);
        return n1Var;
    }

    public static o1 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (o1) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n1 newBuilderForType() {
        return newBuilder();
    }

    private o1() {
        this.memoizedIsInitialized = (byte) -1;
        this.text_ = "";
    }

    public static o1 parseFrom(byte[] bArr) {
        return (o1) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public n1 newBuilderForType(r5 r5Var) {
        return new n1(r5Var, null);
    }

    public static o1 parseFrom(byte[] bArr, t4 t4Var) {
        return (o1) PARSER.parseFrom(bArr, t4Var);
    }

    public static o1 parseFrom(InputStream inputStream) {
        return (o1) l6.parseWithIOException(PARSER, inputStream);
    }

    private o1(com.google.protobuf.d0 d0Var, t4 t4Var) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF != 10) {
                            if (iF == 18) {
                                s1 s1Var = this.textStyle_;
                                r1 builder = s1Var != null ? s1Var.toBuilder() : null;
                                s1 s1Var2 = (s1) d0Var.v(s1.parser(), t4Var);
                                this.textStyle_ = s1Var2;
                                if (builder != null) {
                                    builder.e(s1Var2);
                                    this.textStyle_ = builder.buildPartial();
                                }
                            } else if (iF == 26) {
                                t0 t0Var = this.layerStyle_;
                                s0 builder2 = t0Var != null ? t0Var.toBuilder() : null;
                                t0 t0Var2 = (t0) d0Var.v(t0.parser(), t4Var);
                                this.layerStyle_ = t0Var2;
                                if (builder2 != null) {
                                    builder2.e(t0Var2);
                                    this.layerStyle_ = builder2.buildPartial();
                                }
                            } else if (iF == 34) {
                                p0 p0Var = this.layerSpatialDesc_;
                                o0 builder3 = p0Var != null ? p0Var.toBuilder() : null;
                                p0 p0Var2 = (p0) d0Var.v(p0.parser(), t4Var);
                                this.layerSpatialDesc_ = p0Var2;
                                if (builder3 != null) {
                                    builder3.e(p0Var2);
                                    this.layerSpatialDesc_ = builder3.buildPartial();
                                }
                            } else if (iF == 45) {
                                this.maximumWidth_ = d0Var.r();
                            } else if (iF != 48) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                this.layerIndex_ = d0Var.t();
                            }
                        } else {
                            this.text_ = d0Var.E();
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

    public static o1 parseFrom(InputStream inputStream, t4 t4Var) {
        return (o1) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static o1 parseFrom(com.google.protobuf.d0 d0Var) {
        return (o1) l6.parseWithIOException(PARSER, d0Var);
    }

    public static o1 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (o1) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
