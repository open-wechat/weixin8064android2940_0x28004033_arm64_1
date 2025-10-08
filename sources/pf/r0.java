package pf;

import com.google.protobuf.b4;
import com.google.protobuf.g4;
import com.google.protobuf.j6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.t9;
import com.google.protobuf.wa;
import com.tencent.maas.analytics.MJAnalyticsS12$MJPublisherMetricsType;

/* loaded from: classes14.dex */
public final class r0 extends q5 implements t0 {
    private long beginTimeStamp_;
    private int bitField0_;
    private Object camSource_;
    private t9 detailsBuilder_;
    private f0 details_;
    private Object endReason_;
    private int enterScene_;
    private Object entryType_;
    private Object maasVersion_;
    private int metricsType_;
    private Object postId_;
    private Object sessionId_;
    private Object taskId_;
    private Object taskName_;
    private Object templateId_;
    private long templateIndex_;
    private Object templateSelectReason_;
    private long totalDurationMs_;

    /* JADX INFO: Access modifiers changed from: private */
    r0() {
        super(null);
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
        maybeForceBuilderInitialization();
    }

    public static final r3 getDescriptor() {
        return y0.f326858q;
    }

    private t9 getDetailsFieldBuilder() {
        if (this.detailsBuilder_ == null) {
            this.detailsBuilder_ = new t9(getDetails(), getParentForChildren(), isClean());
            this.details_ = null;
        }
        return this.detailsBuilder_;
    }

    private void maybeForceBuilderInitialization() {
        if (l6.alwaysUseFieldBuilders) {
            getDetailsFieldBuilder();
        }
    }

    public r0 clearBeginTimeStamp() {
        this.bitField0_ &= -65;
        this.beginTimeStamp_ = 0L;
        onChanged();
        return this;
    }

    public r0 clearCamSource() {
        this.bitField0_ &= -4097;
        this.camSource_ = s0.getDefaultInstance().getCamSource();
        onChanged();
        return this;
    }

    public r0 clearDetails() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = null;
            onChanged();
        } else {
            t9Var.c();
        }
        this.bitField0_ &= -8193;
        return this;
    }

    public r0 clearEndReason() {
        this.bitField0_ &= -257;
        this.endReason_ = s0.getDefaultInstance().getEndReason();
        onChanged();
        return this;
    }

    public r0 clearEnterScene() {
        this.bitField0_ &= -16385;
        this.enterScene_ = 0;
        onChanged();
        return this;
    }

    public r0 clearEntryType() {
        this.bitField0_ &= -5;
        this.entryType_ = s0.getDefaultInstance().getEntryType();
        onChanged();
        return this;
    }

    public r0 clearMaasVersion() {
        this.bitField0_ &= -9;
        this.maasVersion_ = s0.getDefaultInstance().getMaasVersion();
        onChanged();
        return this;
    }

    public r0 clearMetricsType() {
        this.bitField0_ &= -2;
        this.metricsType_ = 0;
        onChanged();
        return this;
    }

    public r0 clearPostId() {
        this.bitField0_ &= -32769;
        this.postId_ = s0.getDefaultInstance().getPostId();
        onChanged();
        return this;
    }

    public r0 clearSessionId() {
        this.bitField0_ &= -3;
        this.sessionId_ = s0.getDefaultInstance().getSessionId();
        onChanged();
        return this;
    }

    public r0 clearTaskId() {
        this.bitField0_ &= -17;
        this.taskId_ = s0.getDefaultInstance().getTaskId();
        onChanged();
        return this;
    }

    public r0 clearTaskName() {
        this.bitField0_ &= -33;
        this.taskName_ = s0.getDefaultInstance().getTaskName();
        onChanged();
        return this;
    }

    public r0 clearTemplateId() {
        this.bitField0_ &= -513;
        this.templateId_ = s0.getDefaultInstance().getTemplateId();
        onChanged();
        return this;
    }

    public r0 clearTemplateIndex() {
        this.bitField0_ &= -1025;
        this.templateIndex_ = 0L;
        onChanged();
        return this;
    }

    public r0 clearTemplateSelectReason() {
        this.bitField0_ &= -2049;
        this.templateSelectReason_ = s0.getDefaultInstance().getTemplateSelectReason();
        onChanged();
        return this;
    }

    public r0 clearTotalDurationMs() {
        this.bitField0_ &= -129;
        this.totalDurationMs_ = 0L;
        onChanged();
        return this;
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

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326858q;
    }

    @Override // pf.t0
    public f0 getDetails() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var != null) {
            return (f0) t9Var.e();
        }
        f0 f0Var = this.details_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    public e0 getDetailsBuilder() {
        this.bitField0_ |= 8192;
        onChanged();
        return (e0) getDetailsFieldBuilder().d();
    }

    @Override // pf.t0
    public g0 getDetailsOrBuilder() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var != null) {
            return (g0) t9Var.f();
        }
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

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326859r;
        j6Var.c(s0.class, r0.class);
        return j6Var;
    }

    public r0 mergeDetails(f0 f0Var) {
        f0 f0Var2;
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            if ((this.bitField0_ & 8192) == 0 || (f0Var2 = this.details_) == null || f0Var2 == f0.getDefaultInstance()) {
                this.details_ = f0Var;
            } else {
                this.details_ = ((e0) f0.newBuilder(this.details_).mergeFrom((k8) f0Var)).buildPartial();
            }
            onChanged();
        } else {
            t9Var.g(f0Var);
        }
        this.bitField0_ |= 8192;
        return this;
    }

    public r0 setBeginTimeStamp(long j16) {
        this.bitField0_ |= 64;
        this.beginTimeStamp_ = j16;
        onChanged();
        return this;
    }

    public r0 setCamSource(String str) {
        str.getClass();
        this.bitField0_ |= 4096;
        this.camSource_ = str;
        onChanged();
        return this;
    }

    public r0 setCamSourceBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 4096;
        this.camSource_ = yVar;
        onChanged();
        return this;
    }

    public r0 setDetails(f0 f0Var) {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            f0Var.getClass();
            this.details_ = f0Var;
            onChanged();
        } else {
            t9Var.i(f0Var);
        }
        this.bitField0_ |= 8192;
        return this;
    }

    public r0 setEndReason(String str) {
        str.getClass();
        this.bitField0_ |= 256;
        this.endReason_ = str;
        onChanged();
        return this;
    }

    public r0 setEndReasonBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 256;
        this.endReason_ = yVar;
        onChanged();
        return this;
    }

    public r0 setEnterScene(int i16) {
        this.bitField0_ |= 16384;
        this.enterScene_ = i16;
        onChanged();
        return this;
    }

    public r0 setEntryType(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.entryType_ = str;
        onChanged();
        return this;
    }

    public r0 setEntryTypeBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 4;
        this.entryType_ = yVar;
        onChanged();
        return this;
    }

    public r0 setMaasVersion(String str) {
        str.getClass();
        this.bitField0_ |= 8;
        this.maasVersion_ = str;
        onChanged();
        return this;
    }

    public r0 setMaasVersionBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 8;
        this.maasVersion_ = yVar;
        onChanged();
        return this;
    }

    public r0 setMetricsType(MJAnalyticsS12$MJPublisherMetricsType mJAnalyticsS12$MJPublisherMetricsType) {
        mJAnalyticsS12$MJPublisherMetricsType.getClass();
        this.bitField0_ |= 1;
        this.metricsType_ = mJAnalyticsS12$MJPublisherMetricsType.getNumber();
        onChanged();
        return this;
    }

    public r0 setPostId(String str) {
        str.getClass();
        this.bitField0_ |= 32768;
        this.postId_ = str;
        onChanged();
        return this;
    }

    public r0 setPostIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 32768;
        this.postId_ = yVar;
        onChanged();
        return this;
    }

    public r0 setSessionId(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.sessionId_ = str;
        onChanged();
        return this;
    }

    public r0 setSessionIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 2;
        this.sessionId_ = yVar;
        onChanged();
        return this;
    }

    public r0 setTaskId(String str) {
        str.getClass();
        this.bitField0_ |= 16;
        this.taskId_ = str;
        onChanged();
        return this;
    }

    public r0 setTaskIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 16;
        this.taskId_ = yVar;
        onChanged();
        return this;
    }

    public r0 setTaskName(String str) {
        str.getClass();
        this.bitField0_ |= 32;
        this.taskName_ = str;
        onChanged();
        return this;
    }

    public r0 setTaskNameBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 32;
        this.taskName_ = yVar;
        onChanged();
        return this;
    }

    public r0 setTemplateId(String str) {
        str.getClass();
        this.bitField0_ |= 512;
        this.templateId_ = str;
        onChanged();
        return this;
    }

    public r0 setTemplateIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 512;
        this.templateId_ = yVar;
        onChanged();
        return this;
    }

    public r0 setTemplateIndex(long j16) {
        this.bitField0_ |= 1024;
        this.templateIndex_ = j16;
        onChanged();
        return this;
    }

    public r0 setTemplateSelectReason(String str) {
        str.getClass();
        this.bitField0_ |= 2048;
        this.templateSelectReason_ = str;
        onChanged();
        return this;
    }

    public r0 setTemplateSelectReasonBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 2048;
        this.templateSelectReason_ = yVar;
        onChanged();
        return this;
    }

    public r0 setTotalDurationMs(long j16) {
        this.bitField0_ |= 128;
        this.totalDurationMs_ = j16;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public r0 addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public s0 build() {
        s0 s0VarBuildPartial = buildPartial();
        if (s0VarBuildPartial.isInitialized()) {
            return s0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) s0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public s0 buildPartial() {
        s0 s0Var = new s0(this);
        int i16 = this.bitField0_;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        s0Var.metricsType_ = this.metricsType_;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        s0Var.sessionId_ = this.sessionId_;
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        s0Var.entryType_ = this.entryType_;
        if ((i16 & 8) != 0) {
            i17 |= 8;
        }
        s0Var.maasVersion_ = this.maasVersion_;
        if ((i16 & 16) != 0) {
            i17 |= 16;
        }
        s0Var.taskId_ = this.taskId_;
        if ((i16 & 32) != 0) {
            i17 |= 32;
        }
        s0Var.taskName_ = this.taskName_;
        if ((i16 & 64) != 0) {
            s0Var.beginTimeStamp_ = this.beginTimeStamp_;
            i17 |= 64;
        }
        if ((i16 & 128) != 0) {
            s0Var.totalDurationMs_ = this.totalDurationMs_;
            i17 |= 128;
        }
        if ((i16 & 256) != 0) {
            i17 |= 256;
        }
        s0Var.endReason_ = this.endReason_;
        if ((i16 & 512) != 0) {
            i17 |= 512;
        }
        s0Var.templateId_ = this.templateId_;
        if ((i16 & 1024) != 0) {
            s0Var.templateIndex_ = this.templateIndex_;
            i17 |= 1024;
        }
        if ((i16 & 2048) != 0) {
            i17 |= 2048;
        }
        s0Var.templateSelectReason_ = this.templateSelectReason_;
        if ((i16 & 4096) != 0) {
            i17 |= 4096;
        }
        s0Var.camSource_ = this.camSource_;
        if ((i16 & 8192) != 0) {
            t9 t9Var = this.detailsBuilder_;
            if (t9Var == null) {
                s0Var.details_ = this.details_;
            } else {
                s0Var.details_ = (f0) t9Var.b();
            }
            i17 |= 8192;
        }
        if ((i16 & 16384) != 0) {
            s0Var.enterScene_ = this.enterScene_;
            i17 |= 16384;
        }
        if ((i16 & 32768) != 0) {
            i17 |= 32768;
        }
        s0Var.postId_ = this.postId_;
        s0Var.bitField0_ = i17;
        onBuilt();
        return s0Var;
    }

    @Override // com.google.protobuf.q5
    public r0 clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public s0 getDefaultInstanceForType() {
        return s0.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public r0 setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public r0 setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final r0 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public r0 m349clearOneof(g4 g4Var) {
        super.m349clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final r0 m354mergeUnknownFields(wa waVar) {
        return (r0) super.m354mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public r0 m348clear() {
        super.m348clear();
        this.metricsType_ = 0;
        int i16 = this.bitField0_ & (-2);
        this.sessionId_ = "";
        this.entryType_ = "";
        this.maasVersion_ = "";
        this.taskId_ = "";
        this.taskName_ = "";
        this.beginTimeStamp_ = 0L;
        this.totalDurationMs_ = 0L;
        this.endReason_ = "";
        this.templateId_ = "";
        this.templateIndex_ = 0L;
        this.templateSelectReason_ = "";
        this.camSource_ = "";
        this.bitField0_ = i16 & (-3) & (-5) & (-9) & (-17) & (-33) & (-65) & (-129) & (-257) & (-513) & (-1025) & (-2049) & (-4097);
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = null;
        } else {
            t9Var.c();
        }
        int i17 = this.bitField0_ & (-8193);
        this.enterScene_ = 0;
        this.postId_ = "";
        this.bitField0_ = i17 & (-16385) & (-32769);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public r0 m385clone() {
        return (r0) super.m353clone();
    }

    public r0 setDetails(e0 e0Var) {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = e0Var.build();
            onChanged();
        } else {
            t9Var.i(e0Var.build());
        }
        this.bitField0_ |= 8192;
        return this;
    }

    public /* synthetic */ r0(r5 r5Var, b bVar) {
        this(r5Var);
    }

    public /* synthetic */ r0(b bVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    r0(r5 r5Var) {
        super(r5Var);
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
        maybeForceBuilderInitialization();
    }
}
