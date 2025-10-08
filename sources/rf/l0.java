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
public final class l0 extends l6 implements m0 {
    public static final int ASSET_FIELD_NUMBER = 1;
    public static final int CONTENT_CROP_RECT_FIELD_NUMBER = 4;
    public static final int CONTENT_SPATIAL_DESC_FIELD_NUMBER = 3;
    public static final int DURATION_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private f asset_;
    private f1 contentCropRect_;
    private d0 contentSpatialDesc_;
    private w1 duration_;
    private byte memoizedIsInitialized;
    private static final l0 DEFAULT_INSTANCE = new l0();
    private static final e9 PARSER = new j0();

    public /* synthetic */ l0(com.google.protobuf.d0 d0Var, t4 t4Var, b bVar) {
        this(d0Var, t4Var);
    }

    public static l0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.f344819s;
    }

    public static k0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static l0 parseDelimitedFrom(InputStream inputStream) {
        return (l0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static l0 parseFrom(ByteBuffer byteBuffer) {
        return (l0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return super.equals(obj);
        }
        l0 l0Var = (l0) obj;
        if (hasAsset() != l0Var.hasAsset()) {
            return false;
        }
        if ((hasAsset() && !getAsset().equals(l0Var.getAsset())) || hasDuration() != l0Var.hasDuration()) {
            return false;
        }
        if ((hasDuration() && !getDuration().equals(l0Var.getDuration())) || hasContentSpatialDesc() != l0Var.hasContentSpatialDesc()) {
            return false;
        }
        if ((!hasContentSpatialDesc() || getContentSpatialDesc().equals(l0Var.getContentSpatialDesc())) && hasContentCropRect() == l0Var.hasContentCropRect()) {
            return (!hasContentCropRect() || getContentCropRect().equals(l0Var.getContentCropRect())) && this.unknownFields.equals(l0Var.unknownFields);
        }
        return false;
    }

    public f getAsset() {
        f fVar = this.asset_;
        return fVar == null ? f.getDefaultInstance() : fVar;
    }

    public g getAssetOrBuilder() {
        return getAsset();
    }

    public f1 getContentCropRect() {
        f1 f1Var = this.contentCropRect_;
        return f1Var == null ? f1.getDefaultInstance() : f1Var;
    }

    public g1 getContentCropRectOrBuilder() {
        return getContentCropRect();
    }

    public d0 getContentSpatialDesc() {
        d0 d0Var = this.contentSpatialDesc_;
        return d0Var == null ? d0.getDefaultInstance() : d0Var;
    }

    public e0 getContentSpatialDescOrBuilder() {
        return getContentSpatialDesc();
    }

    public w1 getDuration() {
        w1 w1Var = this.duration_;
        return w1Var == null ? w1.getDefaultInstance() : w1Var;
    }

    public x1 getDurationOrBuilder() {
        return getDuration();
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
        int iN = this.asset_ != null ? 0 + com.google.protobuf.k0.n(1, getAsset()) : 0;
        if (this.duration_ != null) {
            iN += com.google.protobuf.k0.n(2, getDuration());
        }
        if (this.contentSpatialDesc_ != null) {
            iN += com.google.protobuf.k0.n(3, getContentSpatialDesc());
        }
        if (this.contentCropRect_ != null) {
            iN += com.google.protobuf.k0.n(4, getContentCropRect());
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasAsset() {
        return this.asset_ != null;
    }

    public boolean hasContentCropRect() {
        return this.contentCropRect_ != null;
    }

    public boolean hasContentSpatialDesc() {
        return this.contentSpatialDesc_ != null;
    }

    public boolean hasDuration() {
        return this.duration_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasAsset()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getAsset().hashCode();
        }
        if (hasDuration()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getDuration().hashCode();
        }
        if (hasContentSpatialDesc()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getContentSpatialDesc().hashCode();
        }
        if (hasContentCropRect()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getContentCropRect().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344820t;
        j6Var.c(l0.class, k0.class);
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
        return new l0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.asset_ != null) {
            k0Var.J(1, getAsset());
        }
        if (this.duration_ != null) {
            k0Var.J(2, getDuration());
        }
        if (this.contentSpatialDesc_ != null) {
            k0Var.J(3, getContentSpatialDesc());
        }
        if (this.contentCropRect_ != null) {
            k0Var.J(4, getContentCropRect());
        }
        this.unknownFields.writeTo(k0Var);
    }

    public /* synthetic */ l0(q5 q5Var, b bVar) {
        this(q5Var);
    }

    public static k0 newBuilder(l0 l0Var) {
        k0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(l0Var);
        return builder;
    }

    public static l0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (l0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    l0(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static l0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (l0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static l0 parseFrom(com.google.protobuf.y yVar) {
        return (l0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public l0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public k0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new k0(null);
        }
        k0 k0Var = new k0(null);
        k0Var.e(this);
        return k0Var;
    }

    public static l0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (l0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public k0 newBuilderForType() {
        return newBuilder();
    }

    private l0() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static l0 parseFrom(byte[] bArr) {
        return (l0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public k0 newBuilderForType(r5 r5Var) {
        return new k0(r5Var, null);
    }

    public static l0 parseFrom(byte[] bArr, t4 t4Var) {
        return (l0) PARSER.parseFrom(bArr, t4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    l0(com.google.protobuf.d0 d0Var, t4 t4Var) {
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
                            if (iF == 10) {
                                f fVar = this.asset_;
                                d builder = fVar != null ? fVar.toBuilder() : null;
                                f fVar2 = (f) d0Var.v(f.parser(), t4Var);
                                this.asset_ = fVar2;
                                if (builder != null) {
                                    builder.e(fVar2);
                                    this.asset_ = builder.buildPartial();
                                }
                            } else if (iF == 18) {
                                w1 w1Var = this.duration_;
                                v1 builder2 = w1Var != null ? w1Var.toBuilder() : null;
                                w1 w1Var2 = (w1) d0Var.v(w1.parser(), t4Var);
                                this.duration_ = w1Var2;
                                if (builder2 != null) {
                                    builder2.e(w1Var2);
                                    this.duration_ = builder2.buildPartial();
                                }
                            } else if (iF == 26) {
                                d0 d0Var2 = this.contentSpatialDesc_;
                                c0 builder3 = d0Var2 != null ? d0Var2.toBuilder() : null;
                                d0 d0Var3 = (d0) d0Var.v(d0.parser(), t4Var);
                                this.contentSpatialDesc_ = d0Var3;
                                if (builder3 != null) {
                                    builder3.e(d0Var3);
                                    this.contentSpatialDesc_ = builder3.buildPartial();
                                }
                            } else if (iF != 34) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                f1 f1Var = this.contentCropRect_;
                                e1 builder4 = f1Var != null ? f1Var.toBuilder() : null;
                                f1 f1Var2 = (f1) d0Var.v(f1.parser(), t4Var);
                                this.contentCropRect_ = f1Var2;
                                if (builder4 != null) {
                                    builder4.e(f1Var2);
                                    this.contentCropRect_ = builder4.buildPartial();
                                }
                            }
                        }
                        z16 = true;
                    } catch (y6 e16) {
                        e16.f27355d = this;
                        throw e16;
                    }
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

    public static l0 parseFrom(InputStream inputStream) {
        return (l0) l6.parseWithIOException(PARSER, inputStream);
    }

    public static l0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (l0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static l0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (l0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static l0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (l0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
