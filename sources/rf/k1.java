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
public final class k1 extends l6 implements l1 {
    public static final int DECODER_TYPE_FIELD_NUMBER = 1;
    public static final int FILE_PATH_FIELD_NUMBER = 3;
    public static final int LAYER_INDEX_FIELD_NUMBER = 5;
    public static final int LAYER_SPATIAL_DESC_FIELD_NUMBER = 4;
    public static final int TIMING_FILL_MODE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int decoderType_;
    private volatile Object filePath_;
    private int layerIndex_;
    private p0 layerSpatialDesc_;
    private byte memoizedIsInitialized;
    private int timingFillMode_;
    private static final k1 DEFAULT_INSTANCE = new k1();
    private static final e9 PARSER = new i1();

    public static k1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.C;
    }

    public static j1 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static k1 parseDelimitedFrom(InputStream inputStream) {
        return (k1) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static k1 parseFrom(ByteBuffer byteBuffer) {
        return (k1) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return super.equals(obj);
        }
        k1 k1Var = (k1) obj;
        if (this.decoderType_ == k1Var.decoderType_ && this.timingFillMode_ == k1Var.timingFillMode_ && getFilePath().equals(k1Var.getFilePath()) && hasLayerSpatialDesc() == k1Var.hasLayerSpatialDesc()) {
            return (!hasLayerSpatialDesc() || getLayerSpatialDesc().equals(k1Var.getLayerSpatialDesc())) && getLayerIndex() == k1Var.getLayerIndex() && this.unknownFields.equals(k1Var.unknownFields);
        }
        return false;
    }

    public h1 getDecoderType() {
        h1 h1Var;
        int i16 = this.decoderType_;
        if (i16 == 0) {
            h1Var = h1.StickerDecoderTypePlatform;
        } else if (i16 != 1) {
            h1 h1Var2 = h1.StickerDecoderTypePlatform;
            h1Var = null;
        } else {
            h1Var = h1.StickerDecoderTypeWxAM;
        }
        return h1Var == null ? h1.UNRECOGNIZED : h1Var;
    }

    public int getDecoderTypeValue() {
        return this.decoderType_;
    }

    public String getFilePath() {
        Object obj = this.filePath_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.filePath_ = strS;
        return strS;
    }

    public com.google.protobuf.y getFilePathBytes() {
        Object obj = this.filePath_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.filePath_ = yVarJ;
        return yVarJ;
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

    public e9 getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iF = this.decoderType_ != h1.StickerDecoderTypePlatform.getNumber() ? 0 + com.google.protobuf.k0.f(1, this.decoderType_) : 0;
        if (this.timingFillMode_ != d2.TimingFillModeNone.getNumber()) {
            iF += com.google.protobuf.k0.f(2, this.timingFillMode_);
        }
        if (!getFilePathBytes().isEmpty()) {
            iF += l6.computeStringSize(3, this.filePath_);
        }
        if (this.layerSpatialDesc_ != null) {
            iF += com.google.protobuf.k0.n(4, getLayerSpatialDesc());
        }
        int i17 = this.layerIndex_;
        if (i17 != 0) {
            iF += com.google.protobuf.k0.k(5, i17);
        }
        int serializedSize = iF + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public d2 getTimingFillMode() {
        d2 d2Var;
        int i16 = this.timingFillMode_;
        if (i16 == 0) {
            d2Var = d2.TimingFillModeNone;
        } else if (i16 == 1) {
            d2Var = d2.TimingFillModeLooping;
        } else if (i16 != 2) {
            d2 d2Var2 = d2.TimingFillModeNone;
            d2Var = null;
        } else {
            d2Var = d2.TimingFillModeLastFrame;
        }
        return d2Var == null ? d2.UNRECOGNIZED : d2Var;
    }

    public int getTimingFillModeValue() {
        return this.timingFillMode_;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasLayerSpatialDesc() {
        return this.layerSpatialDesc_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode()) * 37) + 1) * 53) + this.decoderType_) * 37) + 2) * 53) + this.timingFillMode_) * 37) + 3) * 53) + getFilePath().hashCode();
        if (hasLayerSpatialDesc()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getLayerSpatialDesc().hashCode();
        }
        int layerIndex = (((((iHashCode * 37) + 5) * 53) + getLayerIndex()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = layerIndex;
        return layerIndex;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.D;
        j6Var.c(k1.class, j1.class);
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
        return new k1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.decoderType_ != h1.StickerDecoderTypePlatform.getNumber()) {
            k0Var.H(1, this.decoderType_);
        }
        if (this.timingFillMode_ != d2.TimingFillModeNone.getNumber()) {
            k0Var.H(2, this.timingFillMode_);
        }
        if (!getFilePathBytes().isEmpty()) {
            l6.writeString(k0Var, 3, this.filePath_);
        }
        if (this.layerSpatialDesc_ != null) {
            k0Var.J(4, getLayerSpatialDesc());
        }
        int i16 = this.layerIndex_;
        if (i16 != 0) {
            k0Var.H(5, i16);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static j1 newBuilder(k1 k1Var) {
        j1 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(k1Var);
        return builder;
    }

    public static k1 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (k1) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private k1(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static k1 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (k1) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static k1 parseFrom(com.google.protobuf.y yVar) {
        return (k1) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k1 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j1 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new j1(null);
        }
        j1 j1Var = new j1(null);
        j1Var.e(this);
        return j1Var;
    }

    public static k1 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (k1) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j1 newBuilderForType() {
        return newBuilder();
    }

    private k1() {
        this.memoizedIsInitialized = (byte) -1;
        this.decoderType_ = 0;
        this.timingFillMode_ = 0;
        this.filePath_ = "";
    }

    public static k1 parseFrom(byte[] bArr) {
        return (k1) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public j1 newBuilderForType(r5 r5Var) {
        return new j1(r5Var, null);
    }

    public static k1 parseFrom(byte[] bArr, t4 t4Var) {
        return (k1) PARSER.parseFrom(bArr, t4Var);
    }

    public static k1 parseFrom(InputStream inputStream) {
        return (k1) l6.parseWithIOException(PARSER, inputStream);
    }

    public static k1 parseFrom(InputStream inputStream, t4 t4Var) {
        return (k1) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    private k1(com.google.protobuf.d0 d0Var, t4 t4Var) {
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
                            this.decoderType_ = d0Var.o();
                        } else if (iF == 16) {
                            this.timingFillMode_ = d0Var.o();
                        } else if (iF == 26) {
                            this.filePath_ = d0Var.E();
                        } else if (iF == 34) {
                            p0 p0Var = this.layerSpatialDesc_;
                            o0 builder = p0Var != null ? p0Var.toBuilder() : null;
                            p0 p0Var2 = (p0) d0Var.v(p0.parser(), t4Var);
                            this.layerSpatialDesc_ = p0Var2;
                            if (builder != null) {
                                builder.e(p0Var2);
                                this.layerSpatialDesc_ = builder.buildPartial();
                            }
                        } else if (iF != 40) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.layerIndex_ = d0Var.t();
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

    public static k1 parseFrom(com.google.protobuf.d0 d0Var) {
        return (k1) l6.parseWithIOException(PARSER, d0Var);
    }

    public static k1 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (k1) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
