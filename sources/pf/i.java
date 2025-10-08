package pf;

import com.google.protobuf.e9;
import com.google.protobuf.f7;
import com.google.protobuf.g7;
import com.google.protobuf.j6;
import com.google.protobuf.j9;
import com.google.protobuf.k6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.t4;
import com.google.protobuf.wa;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class i extends l6 implements j {
    public static final int ERROR_CODE_FIELD_NUMBER = 2;
    public static final int ERROR_MESSAGE_FIELD_NUMBER = 3;
    public static final int EXPANDS_FIELD_NUMBER = 6;
    public static final int KEYS_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int TIME_STAMP_FIELD_NUMBER = 7;
    public static final int VALUES_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object errorCode_;
    private volatile Object errorMessage_;
    private g7 expands_;
    private g7 keys_;
    private volatile Object name_;
    private long timeStamp_;
    private g7 values_;
    private static final i DEFAULT_INSTANCE = new i();

    @Deprecated
    public static final e9 PARSER = new g();

    public /* synthetic */ i(q5 q5Var, b bVar) {
        this(q5Var);
    }

    public static i getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return y0.f326842a;
    }

    public static h newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static i parseDelimitedFrom(InputStream inputStream) {
        return (i) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static i parseFrom(ByteBuffer byteBuffer) {
        return (i) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // pf.j
    public String getErrorCode() {
        Object obj = this.errorCode_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.errorCode_ = strS;
        }
        return strS;
    }

    @Override // pf.j
    public com.google.protobuf.y getErrorCodeBytes() {
        Object obj = this.errorCode_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.errorCode_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.j
    public String getErrorMessage() {
        Object obj = this.errorMessage_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.errorMessage_ = strS;
        }
        return strS;
    }

    @Override // pf.j
    public com.google.protobuf.y getErrorMessageBytes() {
        Object obj = this.errorMessage_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.errorMessage_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.j
    public String getExpands(int i16) {
        return (String) this.expands_.get(i16);
    }

    @Override // pf.j
    public com.google.protobuf.y getExpandsBytes(int i16) {
        return this.expands_.f(i16);
    }

    @Override // pf.j
    public int getExpandsCount() {
        return this.expands_.size();
    }

    @Override // pf.j
    public String getKeys(int i16) {
        return (String) this.keys_.get(i16);
    }

    @Override // pf.j
    public com.google.protobuf.y getKeysBytes(int i16) {
        return this.keys_.f(i16);
    }

    @Override // pf.j
    public int getKeysCount() {
        return this.keys_.size();
    }

    @Override // pf.j
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.name_ = strS;
        }
        return strS;
    }

    @Override // pf.j
    public com.google.protobuf.y getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.name_ = yVarJ;
        return yVarJ;
    }

    public e9 getParserForType() {
        return PARSER;
    }

    @Override // pf.j
    public long getTimeStamp() {
        return this.timeStamp_;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // pf.j
    public String getValues(int i16) {
        return (String) this.values_.get(i16);
    }

    @Override // pf.j
    public com.google.protobuf.y getValuesBytes(int i16) {
        return this.values_.f(i16);
    }

    @Override // pf.j
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // pf.j
    public boolean hasErrorCode() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // pf.j
    public boolean hasErrorMessage() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // pf.j
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // pf.j
    public boolean hasTimeStamp() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326843b;
        j6Var.c(i.class, h.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    i(q5 q5Var) {
        super(q5Var);
    }

    public static h newBuilder(i iVar) {
        return (h) DEFAULT_INSTANCE.toBuilder().mergeFrom((k8) iVar);
    }

    public static i parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (i) PARSER.parseFrom(byteBuffer, t4Var);
    }

    @Override // pf.j
    public j9 getExpandsList() {
        return this.expands_;
    }

    @Override // pf.j
    public j9 getKeysList() {
        return this.keys_;
    }

    @Override // pf.j
    public j9 getValuesList() {
        return this.values_;
    }

    private i() {
        this.name_ = "";
        this.errorCode_ = "";
        this.errorMessage_ = "";
        g7 g7Var = f7.f26702f;
        this.keys_ = g7Var;
        this.values_ = g7Var;
        this.expands_ = g7Var;
    }

    public static i parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (i) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static i parseFrom(com.google.protobuf.y yVar) {
        return (i) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public i getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public h toBuilder() {
        return this == DEFAULT_INSTANCE ? new h() : (h) new h().mergeFrom((k8) this);
    }

    public static i parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (i) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public h newBuilderForType() {
        return newBuilder();
    }

    public static i parseFrom(byte[] bArr) {
        return (i) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public h newBuilderForType(r5 r5Var) {
        return new h(r5Var);
    }

    public static i parseFrom(byte[] bArr, t4 t4Var) {
        return (i) PARSER.parseFrom(bArr, t4Var);
    }

    public static i parseFrom(InputStream inputStream) {
        return (i) l6.parseWithIOException(PARSER, inputStream);
    }

    public static i parseFrom(InputStream inputStream, t4 t4Var) {
        return (i) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static i parseFrom(com.google.protobuf.d0 d0Var) {
        return (i) l6.parseWithIOException(PARSER, d0Var);
    }

    public static i parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (i) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
