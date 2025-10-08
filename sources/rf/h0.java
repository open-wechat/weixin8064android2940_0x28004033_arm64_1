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
public final class h0 extends l6 implements i0 {
    public static final int CANVAS_ORIGIN_TYPE_FIELD_NUMBER = 2;
    public static final int CANVAS_SIZE_FIELD_NUMBER = 1;
    private static final h0 DEFAULT_INSTANCE = new h0();
    private static final e9 PARSER = new f0();
    private static final long serialVersionUID = 0;
    private int canvasOriginType_;
    private g2 canvasSize_;
    private byte memoizedIsInitialized;

    public static h0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.M;
    }

    public static g0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static h0 parseDelimitedFrom(InputStream inputStream) {
        return (h0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static h0 parseFrom(ByteBuffer byteBuffer) {
        return (h0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return super.equals(obj);
        }
        h0 h0Var = (h0) obj;
        if (hasCanvasSize() != h0Var.hasCanvasSize()) {
            return false;
        }
        return (!hasCanvasSize() || getCanvasSize().equals(h0Var.getCanvasSize())) && this.canvasOriginType_ == h0Var.canvasOriginType_ && this.unknownFields.equals(h0Var.unknownFields);
    }

    public l getCanvasOriginType() {
        l lVar;
        int i16 = this.canvasOriginType_;
        if (i16 == 0) {
            lVar = l.CanvasOriginTypeTopLeft;
        } else if (i16 != 1) {
            l lVar2 = l.CanvasOriginTypeTopLeft;
            lVar = null;
        } else {
            lVar = l.CanvasOriginTypeBottomLeft;
        }
        return lVar == null ? l.UNRECOGNIZED : lVar;
    }

    public int getCanvasOriginTypeValue() {
        return this.canvasOriginType_;
    }

    public g2 getCanvasSize() {
        g2 g2Var = this.canvasSize_;
        return g2Var == null ? g2.getDefaultInstance() : g2Var;
    }

    public h2 getCanvasSizeOrBuilder() {
        return getCanvasSize();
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
        int iN = this.canvasSize_ != null ? 0 + com.google.protobuf.k0.n(1, getCanvasSize()) : 0;
        if (this.canvasOriginType_ != l.CanvasOriginTypeTopLeft.getNumber()) {
            iN += com.google.protobuf.k0.f(2, this.canvasOriginType_);
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasCanvasSize() {
        return this.canvasSize_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasCanvasSize()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getCanvasSize().hashCode();
        }
        int iHashCode2 = (((((iHashCode * 37) + 2) * 53) + this.canvasOriginType_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.N;
        j6Var.c(h0.class, g0.class);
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
        return new h0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.canvasSize_ != null) {
            k0Var.J(1, getCanvasSize());
        }
        if (this.canvasOriginType_ != l.CanvasOriginTypeTopLeft.getNumber()) {
            k0Var.H(2, this.canvasOriginType_);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static g0 newBuilder(h0 h0Var) {
        g0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(h0Var);
        return builder;
    }

    public static h0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (h0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private h0(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static h0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (h0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static h0 parseFrom(com.google.protobuf.y yVar) {
        return (h0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public h0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public g0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new g0(null);
        }
        g0 g0Var = new g0(null);
        g0Var.e(this);
        return g0Var;
    }

    public static h0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (h0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public g0 newBuilderForType() {
        return newBuilder();
    }

    private h0() {
        this.memoizedIsInitialized = (byte) -1;
        this.canvasOriginType_ = 0;
    }

    public static h0 parseFrom(byte[] bArr) {
        return (h0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public g0 newBuilderForType(r5 r5Var) {
        return new g0(r5Var, null);
    }

    public static h0 parseFrom(byte[] bArr, t4 t4Var) {
        return (h0) PARSER.parseFrom(bArr, t4Var);
    }

    public static h0 parseFrom(InputStream inputStream) {
        return (h0) l6.parseWithIOException(PARSER, inputStream);
    }

    private h0(com.google.protobuf.d0 d0Var, t4 t4Var) {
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
                            g2 g2Var = this.canvasSize_;
                            f2 builder = g2Var != null ? g2Var.toBuilder() : null;
                            g2 g2Var2 = (g2) d0Var.v(g2.parser(), t4Var);
                            this.canvasSize_ = g2Var2;
                            if (builder != null) {
                                builder.e(g2Var2);
                                this.canvasSize_ = builder.buildPartial();
                            }
                        } else if (iF != 16) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.canvasOriginType_ = d0Var.o();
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

    public static h0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (h0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static h0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (h0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static h0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (h0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
