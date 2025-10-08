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
public final class i0 extends q5 implements k0 {
    private int bitField0_;
    private t9 detailsBuilder_;
    private f0 details_;
    private int enterScene_;
    private Object entryType_;
    private Object eventName_;
    private Object maasVersion_;
    private int metricsType_;
    private Object postId_;
    private Object sessionId_;

    /* JADX INFO: Access modifiers changed from: private */
    i0() {
        super(null);
        this.metricsType_ = 0;
        this.sessionId_ = "";
        this.entryType_ = "";
        this.maasVersion_ = "";
        this.eventName_ = "";
        this.postId_ = "";
        maybeForceBuilderInitialization();
    }

    public static final r3 getDescriptor() {
        return y0.f326862u;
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

    public i0 clearDetails() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = null;
            onChanged();
        } else {
            t9Var.c();
        }
        this.bitField0_ &= -33;
        return this;
    }

    public i0 clearEnterScene() {
        this.bitField0_ &= -65;
        this.enterScene_ = 0;
        onChanged();
        return this;
    }

    public i0 clearEntryType() {
        this.bitField0_ &= -5;
        this.entryType_ = j0.getDefaultInstance().getEntryType();
        onChanged();
        return this;
    }

    public i0 clearEventName() {
        this.bitField0_ &= -17;
        this.eventName_ = j0.getDefaultInstance().getEventName();
        onChanged();
        return this;
    }

    public i0 clearMaasVersion() {
        this.bitField0_ &= -9;
        this.maasVersion_ = j0.getDefaultInstance().getMaasVersion();
        onChanged();
        return this;
    }

    public i0 clearMetricsType() {
        this.bitField0_ &= -2;
        this.metricsType_ = 0;
        onChanged();
        return this;
    }

    public i0 clearPostId() {
        this.bitField0_ &= -129;
        this.postId_ = j0.getDefaultInstance().getPostId();
        onChanged();
        return this;
    }

    public i0 clearSessionId() {
        this.bitField0_ &= -3;
        this.sessionId_ = j0.getDefaultInstance().getSessionId();
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326862u;
    }

    @Override // pf.k0
    public f0 getDetails() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var != null) {
            return (f0) t9Var.e();
        }
        f0 f0Var = this.details_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    public e0 getDetailsBuilder() {
        this.bitField0_ |= 32;
        onChanged();
        return (e0) getDetailsFieldBuilder().d();
    }

    @Override // pf.k0
    public g0 getDetailsOrBuilder() {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var != null) {
            return (g0) t9Var.f();
        }
        f0 f0Var = this.details_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    @Override // pf.k0
    public int getEnterScene() {
        return this.enterScene_;
    }

    @Override // pf.k0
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

    @Override // pf.k0
    public com.google.protobuf.y getEntryTypeBytes() {
        Object obj = this.entryType_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.entryType_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.k0
    public String getEventName() {
        Object obj = this.eventName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.eventName_ = strS;
        }
        return strS;
    }

    @Override // pf.k0
    public com.google.protobuf.y getEventNameBytes() {
        Object obj = this.eventName_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.eventName_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.k0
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

    @Override // pf.k0
    public com.google.protobuf.y getMaasVersionBytes() {
        Object obj = this.maasVersion_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.maasVersion_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.k0
    public MJAnalyticsS12$MJPublisherMetricsType getMetricsType() {
        MJAnalyticsS12$MJPublisherMetricsType mJAnalyticsS12$MJPublisherMetricsTypeValueOf = MJAnalyticsS12$MJPublisherMetricsType.valueOf(this.metricsType_);
        return mJAnalyticsS12$MJPublisherMetricsTypeValueOf == null ? MJAnalyticsS12$MJPublisherMetricsType.nPublisherMetricsTypeSession : mJAnalyticsS12$MJPublisherMetricsTypeValueOf;
    }

    @Override // pf.k0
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

    @Override // pf.k0
    public com.google.protobuf.y getPostIdBytes() {
        Object obj = this.postId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.postId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.k0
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

    @Override // pf.k0
    public com.google.protobuf.y getSessionIdBytes() {
        Object obj = this.sessionId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.sessionId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.k0
    public boolean hasDetails() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // pf.k0
    public boolean hasEnterScene() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // pf.k0
    public boolean hasEntryType() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // pf.k0
    public boolean hasEventName() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // pf.k0
    public boolean hasMaasVersion() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // pf.k0
    public boolean hasMetricsType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // pf.k0
    public boolean hasPostId() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // pf.k0
    public boolean hasSessionId() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326863v;
        j6Var.c(j0.class, i0.class);
        return j6Var;
    }

    public i0 mergeDetails(f0 f0Var) {
        f0 f0Var2;
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            if ((this.bitField0_ & 32) == 0 || (f0Var2 = this.details_) == null || f0Var2 == f0.getDefaultInstance()) {
                this.details_ = f0Var;
            } else {
                this.details_ = ((e0) f0.newBuilder(this.details_).mergeFrom((k8) f0Var)).buildPartial();
            }
            onChanged();
        } else {
            t9Var.g(f0Var);
        }
        this.bitField0_ |= 32;
        return this;
    }

    public i0 setDetails(f0 f0Var) {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            f0Var.getClass();
            this.details_ = f0Var;
            onChanged();
        } else {
            t9Var.i(f0Var);
        }
        this.bitField0_ |= 32;
        return this;
    }

    public i0 setEnterScene(int i16) {
        this.bitField0_ |= 64;
        this.enterScene_ = i16;
        onChanged();
        return this;
    }

    public i0 setEntryType(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.entryType_ = str;
        onChanged();
        return this;
    }

    public i0 setEntryTypeBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 4;
        this.entryType_ = yVar;
        onChanged();
        return this;
    }

    public i0 setEventName(String str) {
        str.getClass();
        this.bitField0_ |= 16;
        this.eventName_ = str;
        onChanged();
        return this;
    }

    public i0 setEventNameBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 16;
        this.eventName_ = yVar;
        onChanged();
        return this;
    }

    public i0 setMaasVersion(String str) {
        str.getClass();
        this.bitField0_ |= 8;
        this.maasVersion_ = str;
        onChanged();
        return this;
    }

    public i0 setMaasVersionBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 8;
        this.maasVersion_ = yVar;
        onChanged();
        return this;
    }

    public i0 setMetricsType(MJAnalyticsS12$MJPublisherMetricsType mJAnalyticsS12$MJPublisherMetricsType) {
        mJAnalyticsS12$MJPublisherMetricsType.getClass();
        this.bitField0_ |= 1;
        this.metricsType_ = mJAnalyticsS12$MJPublisherMetricsType.getNumber();
        onChanged();
        return this;
    }

    public i0 setPostId(String str) {
        str.getClass();
        this.bitField0_ |= 128;
        this.postId_ = str;
        onChanged();
        return this;
    }

    public i0 setPostIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 128;
        this.postId_ = yVar;
        onChanged();
        return this;
    }

    public i0 setSessionId(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.sessionId_ = str;
        onChanged();
        return this;
    }

    public i0 setSessionIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 2;
        this.sessionId_ = yVar;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public i0 addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public j0 build() {
        j0 j0VarBuildPartial = buildPartial();
        if (j0VarBuildPartial.isInitialized()) {
            return j0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) j0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public j0 buildPartial() {
        j0 j0Var = new j0(this);
        int i16 = this.bitField0_;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        j0Var.metricsType_ = this.metricsType_;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        j0Var.sessionId_ = this.sessionId_;
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        j0Var.entryType_ = this.entryType_;
        if ((i16 & 8) != 0) {
            i17 |= 8;
        }
        j0Var.maasVersion_ = this.maasVersion_;
        if ((i16 & 16) != 0) {
            i17 |= 16;
        }
        j0Var.eventName_ = this.eventName_;
        if ((i16 & 32) != 0) {
            t9 t9Var = this.detailsBuilder_;
            if (t9Var == null) {
                j0Var.details_ = this.details_;
            } else {
                j0Var.details_ = (f0) t9Var.b();
            }
            i17 |= 32;
        }
        if ((i16 & 64) != 0) {
            j0Var.enterScene_ = this.enterScene_;
            i17 |= 64;
        }
        if ((i16 & 128) != 0) {
            i17 |= 128;
        }
        j0Var.postId_ = this.postId_;
        j0Var.bitField0_ = i17;
        onBuilt();
        return j0Var;
    }

    @Override // com.google.protobuf.q5
    public i0 clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public j0 getDefaultInstanceForType() {
        return j0.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public i0 setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public i0 setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final i0 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public i0 m397clearOneof(g4 g4Var) {
        super.m397clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final i0 m402mergeUnknownFields(wa waVar) {
        return (i0) super.m402mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public i0 m396clear() {
        super.m396clear();
        this.metricsType_ = 0;
        int i16 = this.bitField0_ & (-2);
        this.sessionId_ = "";
        this.entryType_ = "";
        this.maasVersion_ = "";
        this.eventName_ = "";
        this.bitField0_ = i16 & (-3) & (-5) & (-9) & (-17);
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = null;
        } else {
            t9Var.c();
        }
        int i17 = this.bitField0_ & (-33);
        this.enterScene_ = 0;
        this.postId_ = "";
        this.bitField0_ = i17 & (-65) & (-129);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public i0 m353clone() {
        return (i0) super.m401clone();
    }

    public i0 setDetails(e0 e0Var) {
        t9 t9Var = this.detailsBuilder_;
        if (t9Var == null) {
            this.details_ = e0Var.build();
            onChanged();
        } else {
            t9Var.i(e0Var.build());
        }
        this.bitField0_ |= 32;
        return this;
    }

    public /* synthetic */ i0(r5 r5Var, b bVar) {
        this(r5Var);
    }

    public /* synthetic */ i0(b bVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    i0(r5 r5Var) {
        super(r5Var);
        this.metricsType_ = 0;
        this.sessionId_ = "";
        this.entryType_ = "";
        this.maasVersion_ = "";
        this.eventName_ = "";
        this.postId_ = "";
        maybeForceBuilderInitialization();
    }
}
