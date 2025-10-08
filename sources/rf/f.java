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
public final class f extends l6 implements g {
    public static final int FILE_PATH_FIELD_NUMBER = 2;
    public static final int PH_LOCAL_IDENTIFIER_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int identifierCase_;
    private Object identifier_;
    private byte memoizedIsInitialized;
    private static final f DEFAULT_INSTANCE = new f();
    private static final e9 PARSER = new c();

    public static f getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.f344813m;
    }

    public static d newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static f parseDelimitedFrom(InputStream inputStream) {
        return (f) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static f parseFrom(ByteBuffer byteBuffer) {
        return (f) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        if (!getIdentifierCase().equals(fVar.getIdentifierCase())) {
            return false;
        }
        int i16 = this.identifierCase_;
        if (i16 != 2) {
            if (i16 == 3 && !getPhLocalIdentifier().equals(fVar.getPhLocalIdentifier())) {
                return false;
            }
        } else if (!getFilePath().equals(fVar.getFilePath())) {
            return false;
        }
        return this.unknownFields.equals(fVar.unknownFields);
    }

    public String getFilePath() {
        String str = this.identifierCase_ == 2 ? this.identifier_ : "";
        if (str instanceof String) {
            return (String) str;
        }
        String strS = ((com.google.protobuf.y) str).s();
        if (this.identifierCase_ == 2) {
            this.identifier_ = strS;
        }
        return strS;
    }

    public com.google.protobuf.y getFilePathBytes() {
        String str = this.identifierCase_ == 2 ? this.identifier_ : "";
        if (!(str instanceof String)) {
            return (com.google.protobuf.y) str;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) str);
        if (this.identifierCase_ == 2) {
            this.identifier_ = yVarJ;
        }
        return yVarJ;
    }

    public e getIdentifierCase() {
        int i16 = this.identifierCase_;
        if (i16 == 0) {
            return e.IDENTIFIER_NOT_SET;
        }
        if (i16 == 2) {
            return e.FILE_PATH;
        }
        if (i16 != 3) {
            return null;
        }
        return e.PH_LOCAL_IDENTIFIER;
    }

    public e9 getParserForType() {
        return PARSER;
    }

    public String getPhLocalIdentifier() {
        String str = this.identifierCase_ == 3 ? this.identifier_ : "";
        if (str instanceof String) {
            return (String) str;
        }
        String strS = ((com.google.protobuf.y) str).s();
        if (this.identifierCase_ == 3) {
            this.identifier_ = strS;
        }
        return strS;
    }

    public com.google.protobuf.y getPhLocalIdentifierBytes() {
        String str = this.identifierCase_ == 3 ? this.identifier_ : "";
        if (!(str instanceof String)) {
            return (com.google.protobuf.y) str;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) str);
        if (this.identifierCase_ == 3) {
            this.identifier_ = yVarJ;
        }
        return yVarJ;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = this.identifierCase_ == 2 ? 0 + l6.computeStringSize(2, this.identifier_) : 0;
        if (this.identifierCase_ == 3) {
            iComputeStringSize += l6.computeStringSize(3, this.identifier_);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16;
        int iHashCode;
        int i17 = this.memoizedHashCode;
        if (i17 != 0) {
            return i17;
        }
        int iHashCode2 = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode();
        int i18 = this.identifierCase_;
        if (i18 != 2) {
            if (i18 == 3) {
                i16 = ((iHashCode2 * 37) + 3) * 53;
                iHashCode = getPhLocalIdentifier().hashCode();
            }
            int iHashCode3 = (iHashCode2 * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode3;
            return iHashCode3;
        }
        i16 = ((iHashCode2 * 37) + 2) * 53;
        iHashCode = getFilePath().hashCode();
        iHashCode2 = i16 + iHashCode;
        int iHashCode32 = (iHashCode2 * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode32;
        return iHashCode32;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344814n;
        j6Var.c(f.class, d.class);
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
        return new f();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.identifierCase_ == 2) {
            l6.writeString(k0Var, 2, this.identifier_);
        }
        if (this.identifierCase_ == 3) {
            l6.writeString(k0Var, 3, this.identifier_);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static d newBuilder(f fVar) {
        d builder = DEFAULT_INSTANCE.toBuilder();
        builder.e(fVar);
        return builder;
    }

    public static f parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (f) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private f(q5 q5Var) {
        super(q5Var);
        this.identifierCase_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static f parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (f) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static f parseFrom(com.google.protobuf.y yVar) {
        return (f) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public f getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public d toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new d(null);
        }
        d dVar = new d(null);
        dVar.e(this);
        return dVar;
    }

    public static f parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (f) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public d newBuilderForType() {
        return newBuilder();
    }

    public static f parseFrom(byte[] bArr) {
        return (f) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public d newBuilderForType(r5 r5Var) {
        return new d(r5Var, null);
    }

    private f() {
        this.identifierCase_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static f parseFrom(byte[] bArr, t4 t4Var) {
        return (f) PARSER.parseFrom(bArr, t4Var);
    }

    public static f parseFrom(InputStream inputStream) {
        return (f) l6.parseWithIOException(PARSER, inputStream);
    }

    private f(com.google.protobuf.d0 d0Var, t4 t4Var) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 18) {
                            String strE = d0Var.E();
                            this.identifierCase_ = 2;
                            this.identifier_ = strE;
                        } else if (iF != 26) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            String strE2 = d0Var.E();
                            this.identifierCase_ = 3;
                            this.identifier_ = strE2;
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

    public static f parseFrom(InputStream inputStream, t4 t4Var) {
        return (f) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static f parseFrom(com.google.protobuf.d0 d0Var) {
        return (f) l6.parseWithIOException(PARSER, d0Var);
    }

    public static f parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (f) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
