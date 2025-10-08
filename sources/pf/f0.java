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
public final class f0 extends l6 implements g0 {
    public static final int KEYS_FIELD_NUMBER = 1;
    public static final int VALUES_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private g7 keys_;
    private g7 values_;
    private static final f0 DEFAULT_INSTANCE = new f0();

    @Deprecated
    public static final e9 PARSER = new d0();

    public /* synthetic */ f0(q5 q5Var, b bVar) {
        this(q5Var);
    }

    public static f0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return y0.f326854m;
    }

    public static e0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static f0 parseDelimitedFrom(InputStream inputStream) {
        return (f0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static f0 parseFrom(ByteBuffer byteBuffer) {
        return (f0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // pf.g0
    public String getKeys(int i16) {
        return (String) this.keys_.get(i16);
    }

    @Override // pf.g0
    public com.google.protobuf.y getKeysBytes(int i16) {
        return this.keys_.f(i16);
    }

    @Override // pf.g0
    public int getKeysCount() {
        return this.keys_.size();
    }

    public e9 getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // pf.g0
    public String getValues(int i16) {
        return (String) this.values_.get(i16);
    }

    @Override // pf.g0
    public com.google.protobuf.y getValuesBytes(int i16) {
        return this.values_.f(i16);
    }

    @Override // pf.g0
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326855n;
        j6Var.c(f0.class, e0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    f0(q5 q5Var) {
        super(q5Var);
    }

    public static e0 newBuilder(f0 f0Var) {
        return (e0) DEFAULT_INSTANCE.toBuilder().mergeFrom((k8) f0Var);
    }

    public static f0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (f0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    @Override // pf.g0
    public j9 getKeysList() {
        return this.keys_;
    }

    @Override // pf.g0
    public j9 getValuesList() {
        return this.values_;
    }

    private f0() {
        g7 g7Var = f7.f26702f;
        this.keys_ = g7Var;
        this.values_ = g7Var;
    }

    public static f0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (f0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static f0 parseFrom(com.google.protobuf.y yVar) {
        return (f0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public f0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public e0 toBuilder() {
        return this == DEFAULT_INSTANCE ? new e0() : (e0) new e0().mergeFrom((k8) this);
    }

    public static f0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (f0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public e0 newBuilderForType() {
        return newBuilder();
    }

    public static f0 parseFrom(byte[] bArr) {
        return (f0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public e0 newBuilderForType(r5 r5Var) {
        return new e0(r5Var);
    }

    public static f0 parseFrom(byte[] bArr, t4 t4Var) {
        return (f0) PARSER.parseFrom(bArr, t4Var);
    }

    public static f0 parseFrom(InputStream inputStream) {
        return (f0) l6.parseWithIOException(PARSER, inputStream);
    }

    public static f0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (f0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static f0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (f0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static f0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (f0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
