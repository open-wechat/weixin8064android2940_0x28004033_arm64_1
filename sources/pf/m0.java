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
public final class m0 extends q5 implements o0 {
    private Object assetOriginType_;
    private long beginTimeStamp_;
    private int bitField0_;
    private t9 detailsBuilder_;
    private f0 details_;
    private Object endReason_;
    private int enterScene_;
    private Object entryType_;
    private t9 extDetails0Builder_;
    private f0 extDetails0_;
    private Object maasVersion_;
    private int metricsType_;
    private Object postId_;
    private Object sessionId_;
    private Object taskId_;
    private Object taskName_;
    private long totalDurationMs_;

    /* JADX INFO: Access modifiers changed from: private */
    m0() {
        super(null);
        this.metricsType_ = 0;
        this.sessionId_ = "";
        this.entryType_ = "";
        this.maasVersion_ = "";
        this.taskId_ = "";
        this.taskName_ = "";
        this.endReason_ = "";
        this.assetOriginType_ = "";
        this.postId_ = "";
        maybeForceBuilderInitialization();
    }

    public static final r3 getDescriptor() {
        return y0.f326860s;
    }

    private t9 getDetailsFieldBuilder() {
        if (this.detailsBuilder_ == null) {
            this.detailsBuilder_ = new t9(getDetails(), getParentForChildren(), isClean());
            this.details_ = null;
        }
        return this.detailsBuilder_;
    }

    private t9 getExtDetails0FieldBuilder() {
        if (this.extDetails0Builder_ == null) {
            this.extDetails0Builder_ = new t9(getExtDetails0(), getParentForChildren(), isClean());
            this.extDetails0_ = null;
        }
        return this.extDetails0Builder_;
    }

    private void maybeForceBuilderInitialization() {
        if (l6.alwaysUseFieldBuilders) {
            getDetailsFieldBuilder();
            getExtDetails0FieldBuilder();
        }
    }

    public m0 clearAssetOriginType() {
        this.bitField0_ &= -513;
        this.assetOriginType_ = n0.getDefaultInstance().getAssetOriginType();
        onChanged();
        return this;
    }

    public m0 clearBeginTimeStamp() {
        this.bitField0_ &= -65;
        this.beginTimeStamp_ = 0L;
        onChanged();
        return this;
    }

    public m0 clearDetails() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = null;
            onChanged();
        } else {
            t9Var.c();
        }
        this.bitField0_ &= -1025;
        return this;
    }

    public m0 clearEndReason() {
        this.bitField0_ &= -257;
        this.endReason_ = n0.getDefaultInstance().getEndReason();
        onChanged();
        return this;
    }

    public m0 clearEnterScene() {
        this.bitField0_ &= -4097;
        this.enterScene_ = 0;
        onChanged();
        return this;
    }

    public m0 clearEntryType() {
        this.bitField0_ &= -5;
        this.entryType_ = n0.getDefaultInstance().getEntryType();
        onChanged();
        return this;
    }

    public m0 clearExtDetails0() {
        t9 t9Var = this.extDetails0Builder_;
        if (t9Var == null) {
            this.extDetails0_ = null;
            onChanged();
        } else {
            t9Var.c();
        }
        this.bitField0_ &= -2049;
        return this;
    }

    public m0 clearMaasVersion() {
        this.bitField0_ &= -9;
        this.maasVersion_ = n0.getDefaultInstance().getMaasVersion();
        onChanged();
        return this;
    }

    public m0 clearMetricsType() {
        this.bitField0_ &= -2;
        this.metricsType_ = 0;
        onChanged();
        return this;
    }

    public m0 clearPostId() {
        this.bitField0_ &= -8193;
        this.postId_ = n0.getDefaultInstance().getPostId();
        onChanged();
        return this;
    }

    public m0 clearSessionId() {
        this.bitField0_ &= -3;
        this.sessionId_ = n0.getDefaultInstance().getSessionId();
        onChanged();
        return this;
    }

    public m0 clearTaskId() {
        this.bitField0_ &= -17;
        this.taskId_ = n0.getDefaultInstance().getTaskId();
        onChanged();
        return this;
    }

    public m0 clearTaskName() {
        this.bitField0_ &= -33;
        this.taskName_ = n0.getDefaultInstance().getTaskName();
        onChanged();
        return this;
    }

    public m0 clearTotalDurationMs() {
        this.bitField0_ &= -129;
        this.totalDurationMs_ = 0L;
        onChanged();
        return this;
    }

    @Override // pf.o0
    public String getAssetOriginType() {
        Object obj = this.assetOriginType_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.assetOriginType_ = strS;
        }
        return strS;
    }

    @Override // pf.o0
    public com.google.protobuf.y getAssetOriginTypeBytes() {
        Object obj = this.assetOriginType_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.assetOriginType_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o0
    public long getBeginTimeStamp() {
        return this.beginTimeStamp_;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326860s;
    }

    @Override // pf.o0
    public f0 getDetails() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var != null) {
            return (f0) t9Var.e();
        }
        f0 f0Var = this.details_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    public e0 getDetailsBuilder() {
        this.bitField0_ |= 1024;
        onChanged();
        return (e0) getDetailsFieldBuilder().d();
    }

    @Override // pf.o0
    public g0 getDetailsOrBuilder() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var != null) {
            return (g0) t9Var.f();
        }
        f0 f0Var = this.details_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    @Override // pf.o0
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

    @Override // pf.o0
    public com.google.protobuf.y getEndReasonBytes() {
        Object obj = this.endReason_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.endReason_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o0
    public int getEnterScene() {
        return this.enterScene_;
    }

    @Override // pf.o0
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

    @Override // pf.o0
    public com.google.protobuf.y getEntryTypeBytes() {
        Object obj = this.entryType_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.entryType_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o0
    public f0 getExtDetails0() {
        t9 t9Var = this.extDetails0Builder_;
        if (t9Var != null) {
            return (f0) t9Var.e();
        }
        f0 f0Var = this.extDetails0_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    public e0 getExtDetails0Builder() {
        this.bitField0_ |= 2048;
        onChanged();
        return (e0) getExtDetails0FieldBuilder().d();
    }

    @Override // pf.o0
    public g0 getExtDetails0OrBuilder() {
        t9 t9Var = this.extDetails0Builder_;
        if (t9Var != null) {
            return (g0) t9Var.f();
        }
        f0 f0Var = this.extDetails0_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    @Override // pf.o0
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

    @Override // pf.o0
    public com.google.protobuf.y getMaasVersionBytes() {
        Object obj = this.maasVersion_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.maasVersion_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o0
    public MJAnalyticsS12$MJPublisherMetricsType getMetricsType() {
        MJAnalyticsS12$MJPublisherMetricsType mJAnalyticsS12$MJPublisherMetricsTypeValueOf = MJAnalyticsS12$MJPublisherMetricsType.valueOf(this.metricsType_);
        return mJAnalyticsS12$MJPublisherMetricsTypeValueOf == null ? MJAnalyticsS12$MJPublisherMetricsType.nPublisherMetricsTypeSession : mJAnalyticsS12$MJPublisherMetricsTypeValueOf;
    }

    @Override // pf.o0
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

    @Override // pf.o0
    public com.google.protobuf.y getPostIdBytes() {
        Object obj = this.postId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.postId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o0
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

    @Override // pf.o0
    public com.google.protobuf.y getSessionIdBytes() {
        Object obj = this.sessionId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.sessionId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o0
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

    @Override // pf.o0
    public com.google.protobuf.y getTaskIdBytes() {
        Object obj = this.taskId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.taskId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o0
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

    @Override // pf.o0
    public com.google.protobuf.y getTaskNameBytes() {
        Object obj = this.taskName_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.taskName_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o0
    public long getTotalDurationMs() {
        return this.totalDurationMs_;
    }

    @Override // pf.o0
    public boolean hasAssetOriginType() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // pf.o0
    public boolean hasBeginTimeStamp() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // pf.o0
    public boolean hasDetails() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // pf.o0
    public boolean hasEndReason() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // pf.o0
    public boolean hasEnterScene() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // pf.o0
    public boolean hasEntryType() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // pf.o0
    public boolean hasExtDetails0() {
        return (this.bitField0_ & 2048) != 0;
    }

    @Override // pf.o0
    public boolean hasMaasVersion() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // pf.o0
    public boolean hasMetricsType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // pf.o0
    public boolean hasPostId() {
        return (this.bitField0_ & 8192) != 0;
    }

    @Override // pf.o0
    public boolean hasSessionId() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // pf.o0
    public boolean hasTaskId() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // pf.o0
    public boolean hasTaskName() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // pf.o0
    public boolean hasTotalDurationMs() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326861t;
        j6Var.c(n0.class, m0.class);
        return j6Var;
    }

    public m0 mergeDetails(f0 f0Var) {
        f0 f0Var2;
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            if ((this.bitField0_ & 1024) == 0 || (f0Var2 = this.details_) == null || f0Var2 == f0.getDefaultInstance()) {
                this.details_ = f0Var;
            } else {
                this.details_ = ((e0) f0.newBuilder(this.details_).mergeFrom((k8) f0Var)).buildPartial();
            }
            onChanged();
        } else {
            t9Var.g(f0Var);
        }
        this.bitField0_ |= 1024;
        return this;
    }

    public m0 mergeExtDetails0(f0 f0Var) {
        f0 f0Var2;
        t9 t9Var = this.extDetails0Builder_;
        if (t9Var == null) {
            if ((this.bitField0_ & 2048) == 0 || (f0Var2 = this.extDetails0_) == null || f0Var2 == f0.getDefaultInstance()) {
                this.extDetails0_ = f0Var;
            } else {
                this.extDetails0_ = ((e0) f0.newBuilder(this.extDetails0_).mergeFrom((k8) f0Var)).buildPartial();
            }
            onChanged();
        } else {
            t9Var.g(f0Var);
        }
        this.bitField0_ |= 2048;
        return this;
    }

    public m0 setAssetOriginType(String str) {
        str.getClass();
        this.bitField0_ |= 512;
        this.assetOriginType_ = str;
        onChanged();
        return this;
    }

    public m0 setAssetOriginTypeBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 512;
        this.assetOriginType_ = yVar;
        onChanged();
        return this;
    }

    public m0 setBeginTimeStamp(long j16) {
        this.bitField0_ |= 64;
        this.beginTimeStamp_ = j16;
        onChanged();
        return this;
    }

    public m0 setDetails(f0 f0Var) {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            f0Var.getClass();
            this.details_ = f0Var;
            onChanged();
        } else {
            t9Var.i(f0Var);
        }
        this.bitField0_ |= 1024;
        return this;
    }

    public m0 setEndReason(String str) {
        str.getClass();
        this.bitField0_ |= 256;
        this.endReason_ = str;
        onChanged();
        return this;
    }

    public m0 setEndReasonBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 256;
        this.endReason_ = yVar;
        onChanged();
        return this;
    }

    public m0 setEnterScene(int i16) {
        this.bitField0_ |= 4096;
        this.enterScene_ = i16;
        onChanged();
        return this;
    }

    public m0 setEntryType(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.entryType_ = str;
        onChanged();
        return this;
    }

    public m0 setEntryTypeBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 4;
        this.entryType_ = yVar;
        onChanged();
        return this;
    }

    public m0 setExtDetails0(f0 f0Var) {
        t9 t9Var = this.extDetails0Builder_;
        if (t9Var == null) {
            f0Var.getClass();
            this.extDetails0_ = f0Var;
            onChanged();
        } else {
            t9Var.i(f0Var);
        }
        this.bitField0_ |= 2048;
        return this;
    }

    public m0 setMaasVersion(String str) {
        str.getClass();
        this.bitField0_ |= 8;
        this.maasVersion_ = str;
        onChanged();
        return this;
    }

    public m0 setMaasVersionBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 8;
        this.maasVersion_ = yVar;
        onChanged();
        return this;
    }

    public m0 setMetricsType(MJAnalyticsS12$MJPublisherMetricsType mJAnalyticsS12$MJPublisherMetricsType) {
        mJAnalyticsS12$MJPublisherMetricsType.getClass();
        this.bitField0_ |= 1;
        this.metricsType_ = mJAnalyticsS12$MJPublisherMetricsType.getNumber();
        onChanged();
        return this;
    }

    public m0 setPostId(String str) {
        str.getClass();
        this.bitField0_ |= 8192;
        this.postId_ = str;
        onChanged();
        return this;
    }

    public m0 setPostIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 8192;
        this.postId_ = yVar;
        onChanged();
        return this;
    }

    public m0 setSessionId(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.sessionId_ = str;
        onChanged();
        return this;
    }

    public m0 setSessionIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 2;
        this.sessionId_ = yVar;
        onChanged();
        return this;
    }

    public m0 setTaskId(String str) {
        str.getClass();
        this.bitField0_ |= 16;
        this.taskId_ = str;
        onChanged();
        return this;
    }

    public m0 setTaskIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 16;
        this.taskId_ = yVar;
        onChanged();
        return this;
    }

    public m0 setTaskName(String str) {
        str.getClass();
        this.bitField0_ |= 32;
        this.taskName_ = str;
        onChanged();
        return this;
    }

    public m0 setTaskNameBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 32;
        this.taskName_ = yVar;
        onChanged();
        return this;
    }

    public m0 setTotalDurationMs(long j16) {
        this.bitField0_ |= 128;
        this.totalDurationMs_ = j16;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public m0 addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public n0 build() {
        n0 n0VarBuildPartial = buildPartial();
        if (n0VarBuildPartial.isInitialized()) {
            return n0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) n0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public n0 buildPartial() {
        n0 n0Var = new n0(this);
        int i16 = this.bitField0_;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        n0Var.metricsType_ = this.metricsType_;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        n0Var.sessionId_ = this.sessionId_;
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        n0Var.entryType_ = this.entryType_;
        if ((i16 & 8) != 0) {
            i17 |= 8;
        }
        n0Var.maasVersion_ = this.maasVersion_;
        if ((i16 & 16) != 0) {
            i17 |= 16;
        }
        n0Var.taskId_ = this.taskId_;
        if ((i16 & 32) != 0) {
            i17 |= 32;
        }
        n0Var.taskName_ = this.taskName_;
        if ((i16 & 64) != 0) {
            n0Var.beginTimeStamp_ = this.beginTimeStamp_;
            i17 |= 64;
        }
        if ((i16 & 128) != 0) {
            n0Var.totalDurationMs_ = this.totalDurationMs_;
            i17 |= 128;
        }
        if ((i16 & 256) != 0) {
            i17 |= 256;
        }
        n0Var.endReason_ = this.endReason_;
        if ((i16 & 512) != 0) {
            i17 |= 512;
        }
        n0Var.assetOriginType_ = this.assetOriginType_;
        if ((i16 & 1024) != 0) {
            t9 t9Var = this.detailsBuilder_;
            if (t9Var == null) {
                n0Var.details_ = this.details_;
            } else {
                n0Var.details_ = (f0) t9Var.b();
            }
            i17 |= 1024;
        }
        if ((i16 & 2048) != 0) {
            t9 t9Var2 = this.extDetails0Builder_;
            if (t9Var2 == null) {
                n0Var.extDetails0_ = this.extDetails0_;
            } else {
                n0Var.extDetails0_ = (f0) t9Var2.b();
            }
            i17 |= 2048;
        }
        if ((i16 & 4096) != 0) {
            n0Var.enterScene_ = this.enterScene_;
            i17 |= 4096;
        }
        if ((i16 & 8192) != 0) {
            i17 |= 8192;
        }
        n0Var.postId_ = this.postId_;
        n0Var.bitField0_ = i17;
        onBuilt();
        return n0Var;
    }

    @Override // com.google.protobuf.q5
    public m0 clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public n0 getDefaultInstanceForType() {
        return n0.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public m0 setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public m0 setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final m0 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m0 m349clearOneof(g4 g4Var) {
        super.m349clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final m0 m354mergeUnknownFields(wa waVar) {
        return (m0) super.m354mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m0 m348clear() {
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
        this.assetOriginType_ = "";
        this.bitField0_ = i16 & (-3) & (-5) & (-9) & (-17) & (-33) & (-65) & (-129) & (-257) & (-513);
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = null;
        } else {
            t9Var.c();
        }
        this.bitField0_ &= -1025;
        t9 t9Var2 = this.extDetails0Builder_;
        if (t9Var2 == null) {
            this.extDetails0_ = null;
        } else {
            t9Var2.c();
        }
        int i17 = this.bitField0_ & (-2049);
        this.enterScene_ = 0;
        this.postId_ = "";
        this.bitField0_ = i17 & (-4097) & (-8193);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m0 m369clone() {
        return (m0) super.m353clone();
    }

    public m0 setDetails(e0 e0Var) {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = e0Var.build();
            onChanged();
        } else {
            t9Var.i(e0Var.build());
        }
        this.bitField0_ |= 1024;
        return this;
    }

    public m0 setExtDetails0(e0 e0Var) {
        t9 t9Var = this.extDetails0Builder_;
        if (t9Var == null) {
            this.extDetails0_ = e0Var.build();
            onChanged();
        } else {
            t9Var.i(e0Var.build());
        }
        this.bitField0_ |= 2048;
        return this;
    }

    public /* synthetic */ m0(r5 r5Var, b bVar) {
        this(r5Var);
    }

    public /* synthetic */ m0(b bVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    m0(r5 r5Var) {
        super(r5Var);
        this.metricsType_ = 0;
        this.sessionId_ = "";
        this.entryType_ = "";
        this.maasVersion_ = "";
        this.taskId_ = "";
        this.taskName_ = "";
        this.endReason_ = "";
        this.assetOriginType_ = "";
        this.postId_ = "";
        maybeForceBuilderInitialization();
    }
}
