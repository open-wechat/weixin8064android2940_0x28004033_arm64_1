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
import com.tencent.maas.analytics.MJAnalyticsS12$MJPublisherMetricsType;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class s0 extends l6 implements t0 {
    public static final int BEGIN_TIME_STAMP_FIELD_NUMBER = 7;
    public static final int CAM_SOURCE_FIELD_NUMBER = 13;
    public static final int DETAILS_FIELD_NUMBER = 14;
    public static final int END_REASON_FIELD_NUMBER = 9;
    public static final int ENTER_SCENE_FIELD_NUMBER = 15;
    public static final int ENTRY_TYPE_FIELD_NUMBER = 3;
    public static final int MAAS_VERSION_FIELD_NUMBER = 4;
    public static final int METRICS_TYPE_FIELD_NUMBER = 1;
    public static final int POST_ID_FIELD_NUMBER = 16;
    public static final int SESSION_ID_FIELD_NUMBER = 2;
    public static final int TASK_ID_FIELD_NUMBER = 5;
    public static final int TASK_NAME_FIELD_NUMBER = 6;
    public static final int TEMPLATE_ID_FIELD_NUMBER = 10;
    public static final int TEMPLATE_INDEX_FIELD_NUMBER = 11;
    public static final int TEMPLATE_SELECT_REASON_FIELD_NUMBER = 12;
    public static final int TOTAL_DURATION_MS_FIELD_NUMBER = 8;
    private static final long serialVersionUID = 0;
    private long beginTimeStamp_;
    private int bitField0_;
    private volatile Object camSource_;
    private f0 details_;
    private volatile Object endReason_;
    private int enterScene_;
    private volatile Object entryType_;
    private volatile Object maasVersion_;
    private int metricsType_;
    private volatile Object postId_;
    private volatile Object sessionId_;
    private volatile Object taskId_;
    private volatile Object taskName_;
    private volatile Object templateId_;
    private long templateIndex_;
    private volatile Object templateSelectReason_;
    private long totalDurationMs_;
    private static final s0 DEFAULT_INSTANCE = new s0();

    @Deprecated
    public static final e9 PARSER = new q0();

    public static s0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return y0.f326858q;
    }

    public static r0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static s0 parseDelimitedFrom(InputStream inputStream) {
        return (s0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static s0 parseFrom(ByteBuffer byteBuffer) {
        return (s0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // pf.t0
    public long getBeginTimeStamp() {
        return this.beginTimeStamp_;
    }

    @Override // pf.t0
    public String getCamSource() {
        Object obj = this.camSource_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.camSource_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getCamSourceBytes() {
        Object obj = this.camSource_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.camSource_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public f0 getDetails() {
        f0 f0Var = this.details_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    @Override // pf.t0
    public g0 getDetailsOrBuilder() {
        f0 f0Var = this.details_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    @Override // pf.t0
    public String getEndReason() {
        Object obj = this.endReason_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.endReason_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getEndReasonBytes() {
        Object obj = this.endReason_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.endReason_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public int getEnterScene() {
        return this.enterScene_;
    }

    @Override // pf.t0
    public String getEntryType() {
        Object obj = this.entryType_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.entryType_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getEntryTypeBytes() {
        Object obj = this.entryType_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.entryType_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public String getMaasVersion() {
        Object obj = this.maasVersion_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.maasVersion_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getMaasVersionBytes() {
        Object obj = this.maasVersion_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.maasVersion_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public MJAnalyticsS12$MJPublisherMetricsType getMetricsType() {
        MJAnalyticsS12$MJPublisherMetricsType mJAnalyticsS12$MJPublisherMetricsTypeValueOf = MJAnalyticsS12$MJPublisherMetricsType.valueOf(this.metricsType_);
        return mJAnalyticsS12$MJPublisherMetricsTypeValueOf == null ? MJAnalyticsS12$MJPublisherMetricsType.nPublisherMetricsTypeSession : mJAnalyticsS12$MJPublisherMetricsTypeValueOf;
    }

    public e9 getParserForType() {
        return PARSER;
    }

    @Override // pf.t0
    public String getPostId() {
        Object obj = this.postId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.postId_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getPostIdBytes() {
        Object obj = this.postId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.postId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public String getSessionId() {
        Object obj = this.sessionId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.sessionId_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getSessionIdBytes() {
        Object obj = this.sessionId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.sessionId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public String getTaskId() {
        Object obj = this.taskId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.taskId_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getTaskIdBytes() {
        Object obj = this.taskId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.taskId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public String getTaskName() {
        Object obj = this.taskName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.taskName_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getTaskNameBytes() {
        Object obj = this.taskName_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.taskName_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public String getTemplateId() {
        Object obj = this.templateId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.templateId_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getTemplateIdBytes() {
        Object obj = this.templateId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.templateId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public long getTemplateIndex() {
        return this.templateIndex_;
    }

    @Override // pf.t0
    public String getTemplateSelectReason() {
        Object obj = this.templateSelectReason_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.templateSelectReason_ = strS;
        }
        return strS;
    }

    @Override // pf.t0
    public com.google.protobuf.y getTemplateSelectReasonBytes() {
        Object obj = this.templateSelectReason_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.templateSelectReason_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t0
    public long getTotalDurationMs() {
        return this.totalDurationMs_;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // pf.t0
    public boolean hasBeginTimeStamp() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // pf.t0
    public boolean hasCamSource() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // pf.t0
    public boolean hasDetails() {
        return (this.bitField0_ & 8192) != 0;
    }

    @Override // pf.t0
    public boolean hasEndReason() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // pf.t0
    public boolean hasEnterScene() {
        return (this.bitField0_ & 16384) != 0;
    }

    @Override // pf.t0
    public boolean hasEntryType() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // pf.t0
    public boolean hasMaasVersion() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // pf.t0
    public boolean hasMetricsType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // pf.t0
    public boolean hasPostId() {
        return (this.bitField0_ & 32768) != 0;
    }

    @Override // pf.t0
    public boolean hasSessionId() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // pf.t0
    public boolean hasTaskId() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // pf.t0
    public boolean hasTaskName() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // pf.t0
    public boolean hasTemplateId() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // pf.t0
    public boolean hasTemplateIndex() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // pf.t0
    public boolean hasTemplateSelectReason() {
        return (this.bitField0_ & 2048) != 0;
    }

    @Override // pf.t0
    public boolean hasTotalDurationMs() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326859r;
        j6Var.c(s0.class, r0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new s0();
    }

    private s0(q5 q5Var) {
        super(q5Var);
    }

    public static r0 newBuilder(s0 s0Var) {
        return (r0) DEFAULT_INSTANCE.toBuilder().mergeFrom((k8) s0Var);
    }

    public static s0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (s0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private s0() {
        this.metricsType_ = 0;
        this.sessionId_ = "";
        this.entryType_ = "";
        this.maasVersion_ = "";
        this.taskId_ = "";
        this.taskName_ = "";
        this.endReason_ = "";
        this.templateId_ = "";
        this.templateSelectReason_ = "";
        this.camSource_ = "";
        this.postId_ = "";
    }

    public static s0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (s0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static s0 parseFrom(com.google.protobuf.y yVar) {
        return (s0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public s0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public r0 toBuilder() {
        b bVar = null;
        return this == DEFAULT_INSTANCE ? new r0() : (r0) new r0().mergeFrom((k8) this);
    }

    public static s0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (s0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public r0 newBuilderForType() {
        return newBuilder();
    }

    public static s0 parseFrom(byte[] bArr) {
        return (s0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public r0 newBuilderForType(r5 r5Var) {
        return new r0(r5Var);
    }

    public static s0 parseFrom(byte[] bArr, t4 t4Var) {
        return (s0) PARSER.parseFrom(bArr, t4Var);
    }

    public static s0 parseFrom(InputStream inputStream) {
        return (s0) l6.parseWithIOException(PARSER, inputStream);
    }

    public static s0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (s0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static s0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (s0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static s0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (s0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
