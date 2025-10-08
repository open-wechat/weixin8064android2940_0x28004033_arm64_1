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
public final class x0 extends l6 implements y0 {
    public static final int CONTENT_FIELD_NUMBER = 2;
    private static final x0 DEFAULT_INSTANCE = new x0();
    private static final e9 PARSER = new v0();
    public static final int TIME_RANGE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile Object content_;
    private byte memoizedIsInitialized;
    private a2 timeRange_;

    public static x0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.A;
    }

    public static w0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static x0 parseDelimitedFrom(InputStream inputStream) {
        return (x0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static x0 parseFrom(ByteBuffer byteBuffer) {
        return (x0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return super.equals(obj);
        }
        x0 x0Var = (x0) obj;
        if (hasTimeRange() != x0Var.hasTimeRange()) {
            return false;
        }
        return (!hasTimeRange() || getTimeRange().equals(x0Var.getTimeRange())) && getContent().equals(x0Var.getContent()) && this.unknownFields.equals(x0Var.unknownFields);
    }

    public String getContent() {
        Object obj = this.content_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.content_ = strS;
        return strS;
    }

    public com.google.protobuf.y getContentBytes() {
        Object obj = this.content_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.content_ = yVarJ;
        return yVarJ;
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
        int iN = this.timeRange_ != null ? 0 + com.google.protobuf.k0.n(1, getTimeRange()) : 0;
        if (!getContentBytes().isEmpty()) {
            iN += l6.computeStringSize(2, this.content_);
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public a2 getTimeRange() {
        a2 a2Var = this.timeRange_;
        return a2Var == null ? a2.getDefaultInstance() : a2Var;
    }

    public b2 getTimeRangeOrBuilder() {
        return getTimeRange();
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasTimeRange() {
        return this.timeRange_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasTimeRange()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getTimeRange().hashCode();
        }
        int iHashCode2 = (((((iHashCode * 37) + 2) * 53) + getContent().hashCode()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.B;
        j6Var.c(x0.class, w0.class);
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
        return new x0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.timeRange_ != null) {
            k0Var.J(1, getTimeRange());
        }
        if (!getContentBytes().isEmpty()) {
            l6.writeString(k0Var, 2, this.content_);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static w0 newBuilder(x0 x0Var) {
        w0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(x0Var);
        return builder;
    }

    public static x0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (x0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private x0(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static x0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (x0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static x0 parseFrom(com.google.protobuf.y yVar) {
        return (x0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public x0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public w0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new w0(null);
        }
        w0 w0Var = new w0(null);
        w0Var.e(this);
        return w0Var;
    }

    public static x0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (x0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public w0 newBuilderForType() {
        return newBuilder();
    }

    private x0() {
        this.memoizedIsInitialized = (byte) -1;
        this.content_ = "";
    }

    public static x0 parseFrom(byte[] bArr) {
        return (x0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public w0 newBuilderForType(r5 r5Var) {
        return new w0(r5Var, null);
    }

    public static x0 parseFrom(byte[] bArr, t4 t4Var) {
        return (x0) PARSER.parseFrom(bArr, t4Var);
    }

    public static x0 parseFrom(InputStream inputStream) {
        return (x0) l6.parseWithIOException(PARSER, inputStream);
    }

    private x0(com.google.protobuf.d0 d0Var, t4 t4Var) {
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
                            a2 a2Var = this.timeRange_;
                            z1 builder = a2Var != null ? a2Var.toBuilder() : null;
                            a2 a2Var2 = (a2) d0Var.v(a2.parser(), t4Var);
                            this.timeRange_ = a2Var2;
                            if (builder != null) {
                                builder.e(a2Var2);
                                this.timeRange_ = builder.buildPartial();
                            }
                        } else if (iF != 18) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.content_ = d0Var.E();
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

    public static x0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (x0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static x0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (x0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static x0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (x0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
