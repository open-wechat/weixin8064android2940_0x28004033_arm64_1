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
public final class t0 extends l6 implements u0 {
    public static final int BACKGROUND_COLOR_FIELD_NUMBER = 4;
    public static final int BORDER_COLOR_FIELD_NUMBER = 2;
    public static final int BORDER_WIDTH_FIELD_NUMBER = 3;
    public static final int CORNER_RADIUS_FIELD_NUMBER = 1;
    public static final int EDGE_INSETS_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private t backgroundColor_;
    private t borderColor_;
    private float borderWidth_;
    private float cornerRadius_;
    private k2 edgeInsets_;
    private byte memoizedIsInitialized;
    private static final t0 DEFAULT_INSTANCE = new t0();
    private static final e9 PARSER = new r0();

    public static t0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.G;
    }

    public static s0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static t0 parseDelimitedFrom(InputStream inputStream) {
        return (t0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static t0 parseFrom(ByteBuffer byteBuffer) {
        return (t0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return super.equals(obj);
        }
        t0 t0Var = (t0) obj;
        if (Float.floatToIntBits(getCornerRadius()) != Float.floatToIntBits(t0Var.getCornerRadius()) || hasBorderColor() != t0Var.hasBorderColor()) {
            return false;
        }
        if ((hasBorderColor() && !getBorderColor().equals(t0Var.getBorderColor())) || Float.floatToIntBits(getBorderWidth()) != Float.floatToIntBits(t0Var.getBorderWidth()) || hasBackgroundColor() != t0Var.hasBackgroundColor()) {
            return false;
        }
        if ((!hasBackgroundColor() || getBackgroundColor().equals(t0Var.getBackgroundColor())) && hasEdgeInsets() == t0Var.hasEdgeInsets()) {
            return (!hasEdgeInsets() || getEdgeInsets().equals(t0Var.getEdgeInsets())) && this.unknownFields.equals(t0Var.unknownFields);
        }
        return false;
    }

    public t getBackgroundColor() {
        t tVar = this.backgroundColor_;
        return tVar == null ? t.getDefaultInstance() : tVar;
    }

    public u getBackgroundColorOrBuilder() {
        return getBackgroundColor();
    }

    public t getBorderColor() {
        t tVar = this.borderColor_;
        return tVar == null ? t.getDefaultInstance() : tVar;
    }

    public u getBorderColorOrBuilder() {
        return getBorderColor();
    }

    public float getBorderWidth() {
        return this.borderWidth_;
    }

    public float getCornerRadius() {
        return this.cornerRadius_;
    }

    public k2 getEdgeInsets() {
        k2 k2Var = this.edgeInsets_;
        return k2Var == null ? k2.getDefaultInstance() : k2Var;
    }

    public l2 getEdgeInsetsOrBuilder() {
        return getEdgeInsets();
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
        float f16 = this.cornerRadius_;
        int i17 = f16 != 0.0f ? 0 + com.google.protobuf.k0.i(1, f16) : 0;
        if (this.borderColor_ != null) {
            i17 += com.google.protobuf.k0.n(2, getBorderColor());
        }
        float f17 = this.borderWidth_;
        if (f17 != 0.0f) {
            i17 += com.google.protobuf.k0.i(3, f17);
        }
        if (this.backgroundColor_ != null) {
            i17 += com.google.protobuf.k0.n(4, getBackgroundColor());
        }
        if (this.edgeInsets_ != null) {
            i17 += com.google.protobuf.k0.n(5, getEdgeInsets());
        }
        int serializedSize = i17 + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasBackgroundColor() {
        return this.backgroundColor_ != null;
    }

    public boolean hasBorderColor() {
        return this.borderColor_ != null;
    }

    public boolean hasEdgeInsets() {
        return this.edgeInsets_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode()) * 37) + 1) * 53) + Float.floatToIntBits(getCornerRadius());
        if (hasBorderColor()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getBorderColor().hashCode();
        }
        int iFloatToIntBits = (((iHashCode * 37) + 3) * 53) + Float.floatToIntBits(getBorderWidth());
        if (hasBackgroundColor()) {
            iFloatToIntBits = (((iFloatToIntBits * 37) + 4) * 53) + getBackgroundColor().hashCode();
        }
        if (hasEdgeInsets()) {
            iFloatToIntBits = (((iFloatToIntBits * 37) + 5) * 53) + getEdgeInsets().hashCode();
        }
        int iHashCode2 = (iFloatToIntBits * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.H;
        j6Var.c(t0.class, s0.class);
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
        return new t0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        float f16 = this.cornerRadius_;
        if (f16 != 0.0f) {
            k0Var.G(1, f16);
        }
        if (this.borderColor_ != null) {
            k0Var.J(2, getBorderColor());
        }
        float f17 = this.borderWidth_;
        if (f17 != 0.0f) {
            k0Var.G(3, f17);
        }
        if (this.backgroundColor_ != null) {
            k0Var.J(4, getBackgroundColor());
        }
        if (this.edgeInsets_ != null) {
            k0Var.J(5, getEdgeInsets());
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static s0 newBuilder(t0 t0Var) {
        s0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(t0Var);
        return builder;
    }

    public static t0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (t0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private t0(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static t0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (t0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static t0 parseFrom(com.google.protobuf.y yVar) {
        return (t0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public t0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public s0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new s0(null);
        }
        s0 s0Var = new s0(null);
        s0Var.e(this);
        return s0Var;
    }

    public static t0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (t0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public s0 newBuilderForType() {
        return newBuilder();
    }

    private t0() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static t0 parseFrom(byte[] bArr) {
        return (t0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public s0 newBuilderForType(r5 r5Var) {
        return new s0(r5Var, null);
    }

    public static t0 parseFrom(byte[] bArr, t4 t4Var) {
        return (t0) PARSER.parseFrom(bArr, t4Var);
    }

    private t0(com.google.protobuf.d0 d0Var, t4 t4Var) {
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
                            if (iF != 13) {
                                if (iF == 18) {
                                    t tVar = this.borderColor_;
                                    s builder = tVar != null ? tVar.toBuilder() : null;
                                    t tVar2 = (t) d0Var.v(t.parser(), t4Var);
                                    this.borderColor_ = tVar2;
                                    if (builder != null) {
                                        builder.e(tVar2);
                                        this.borderColor_ = builder.buildPartial();
                                    }
                                } else if (iF == 29) {
                                    this.borderWidth_ = d0Var.r();
                                } else if (iF == 34) {
                                    t tVar3 = this.backgroundColor_;
                                    s builder2 = tVar3 != null ? tVar3.toBuilder() : null;
                                    t tVar4 = (t) d0Var.v(t.parser(), t4Var);
                                    this.backgroundColor_ = tVar4;
                                    if (builder2 != null) {
                                        builder2.e(tVar4);
                                        this.backgroundColor_ = builder2.buildPartial();
                                    }
                                } else if (iF != 42) {
                                    if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                    }
                                } else {
                                    k2 k2Var = this.edgeInsets_;
                                    j2 builder3 = k2Var != null ? k2Var.toBuilder() : null;
                                    k2 k2Var2 = (k2) d0Var.v(k2.parser(), t4Var);
                                    this.edgeInsets_ = k2Var2;
                                    if (builder3 != null) {
                                        builder3.f(k2Var2);
                                        this.edgeInsets_ = builder3.buildPartial();
                                    }
                                }
                            } else {
                                this.cornerRadius_ = d0Var.r();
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

    public static t0 parseFrom(InputStream inputStream) {
        return (t0) l6.parseWithIOException(PARSER, inputStream);
    }

    public static t0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (t0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static t0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (t0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static t0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (t0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
