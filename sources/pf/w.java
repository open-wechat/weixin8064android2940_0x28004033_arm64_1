package pf;

import com.google.protobuf.e9;
import com.google.protobuf.j6;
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
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class w extends l6 implements x {
    public static final int MUSIC_ACTIONS_FIELD_NUMBER = 4;
    public static final int PREVIEW_DURATION_MS_FIELD_NUMBER = 3;
    public static final int PREVIEW_TEMPLATE_ID_FIELD_NUMBER = 1;
    public static final int PREVIEW_TEMPLATE_SOURCE_TYPE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private List<s> musicActions_;
    private long previewDurationMs_;
    private volatile Object previewTemplateId_;
    private int previewTemplateSourceType_;
    private static final w DEFAULT_INSTANCE = new w();

    @Deprecated
    public static final e9 PARSER = new u();

    public static w getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return y0.f326848g;
    }

    public static v newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static w parseDelimitedFrom(InputStream inputStream) {
        return (w) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static w parseFrom(ByteBuffer byteBuffer) {
        return (w) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // pf.x
    public s getMusicActions(int i16) {
        return this.musicActions_.get(i16);
    }

    @Override // pf.x
    public int getMusicActionsCount() {
        return this.musicActions_.size();
    }

    @Override // pf.x
    public List<s> getMusicActionsList() {
        return this.musicActions_;
    }

    @Override // pf.x
    public t getMusicActionsOrBuilder(int i16) {
        return this.musicActions_.get(i16);
    }

    @Override // pf.x
    public List<? extends t> getMusicActionsOrBuilderList() {
        return this.musicActions_;
    }

    public e9 getParserForType() {
        return PARSER;
    }

    @Override // pf.x
    public long getPreviewDurationMs() {
        return this.previewDurationMs_;
    }

    @Override // pf.x
    public String getPreviewTemplateId() {
        Object obj = this.previewTemplateId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.previewTemplateId_ = strS;
        }
        return strS;
    }

    @Override // pf.x
    public com.google.protobuf.y getPreviewTemplateIdBytes() {
        Object obj = this.previewTemplateId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.previewTemplateId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.x
    public c0 getPreviewTemplateSourceType() {
        c0 c0VarA = c0.a(this.previewTemplateSourceType_);
        return c0VarA == null ? c0.UNKNOWN : c0VarA;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // pf.x
    public boolean hasPreviewDurationMs() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // pf.x
    public boolean hasPreviewTemplateId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // pf.x
    public boolean hasPreviewTemplateSourceType() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326849h;
        j6Var.c(w.class, v.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new w();
    }

    private w(q5 q5Var) {
        super(q5Var);
    }

    public static v newBuilder(w wVar) {
        return (v) DEFAULT_INSTANCE.toBuilder().mergeFrom((k8) wVar);
    }

    public static w parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (w) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private w() {
        this.previewTemplateId_ = "";
        this.previewTemplateSourceType_ = 0;
        this.musicActions_ = Collections.emptyList();
    }

    public static w parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (w) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static w parseFrom(com.google.protobuf.y yVar) {
        return (w) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public w getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public v toBuilder() {
        b bVar = null;
        return this == DEFAULT_INSTANCE ? new v() : (v) new v().mergeFrom((k8) this);
    }

    public static w parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (w) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public v newBuilderForType() {
        return newBuilder();
    }

    public static w parseFrom(byte[] bArr) {
        return (w) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public v newBuilderForType(r5 r5Var) {
        return new v(r5Var);
    }

    public static w parseFrom(byte[] bArr, t4 t4Var) {
        return (w) PARSER.parseFrom(bArr, t4Var);
    }

    public static w parseFrom(InputStream inputStream) {
        return (w) l6.parseWithIOException(PARSER, inputStream);
    }

    public static w parseFrom(InputStream inputStream, t4 t4Var) {
        return (w) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static w parseFrom(com.google.protobuf.d0 d0Var) {
        return (w) l6.parseWithIOException(PARSER, d0Var);
    }

    public static w parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (w) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
