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
public final class j0 extends l6 implements k0 {
    public static final int DETAILS_FIELD_NUMBER = 6;
    public static final int ENTER_SCENE_FIELD_NUMBER = 7;
    public static final int ENTRY_TYPE_FIELD_NUMBER = 3;
    public static final int EVENT_NAME_FIELD_NUMBER = 5;
    public static final int MAAS_VERSION_FIELD_NUMBER = 4;
    public static final int METRICS_TYPE_FIELD_NUMBER = 1;
    public static final int POST_ID_FIELD_NUMBER = 8;
    public static final int SESSION_ID_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private f0 details_;
    private int enterScene_;
    private volatile Object entryType_;
    private volatile Object eventName_;
    private volatile Object maasVersion_;
    private int metricsType_;
    private volatile Object postId_;
    private volatile Object sessionId_;
    private static final j0 DEFAULT_INSTANCE = new j0();

    @Deprecated
    public static final e9 PARSER = new h0();

    public static j0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return y0.f326862u;
    }

    public static i0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static j0 parseDelimitedFrom(InputStream inputStream) {
        return (j0) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static j0 parseFrom(ByteBuffer byteBuffer) {
        return (j0) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // pf.k0
    public f0 getDetails() {
        f0 f0Var = this.details_;
        return f0Var == null ? f0.getDefaultInstance() : f0Var;
    }

    @Override // pf.k0
    public g0 getDetailsOrBuilder() {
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

    public e9 getParserForType() {
        return PARSER;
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

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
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

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326863v;
        j6Var.c(j0.class, i0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new j0();
    }

    private j0(q5 q5Var) {
        super(q5Var);
    }

    public static i0 newBuilder(j0 j0Var) {
        return (i0) DEFAULT_INSTANCE.toBuilder().mergeFrom((k8) j0Var);
    }

    public static j0 parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (j0) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private j0() {
        this.metricsType_ = 0;
        this.sessionId_ = "";
        this.entryType_ = "";
        this.maasVersion_ = "";
        this.eventName_ = "";
        this.postId_ = "";
    }

    public static j0 parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (j0) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static j0 parseFrom(com.google.protobuf.y yVar) {
        return (j0) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public j0 getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public i0 toBuilder() {
        b bVar = null;
        return this == DEFAULT_INSTANCE ? new i0() : (i0) new i0().mergeFrom((k8) this);
    }

    public static j0 parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (j0) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public i0 newBuilderForType() {
        return newBuilder();
    }

    public static j0 parseFrom(byte[] bArr) {
        return (j0) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public i0 newBuilderForType(r5 r5Var) {
        return new i0(r5Var);
    }

    public static j0 parseFrom(byte[] bArr, t4 t4Var) {
        return (j0) PARSER.parseFrom(bArr, t4Var);
    }

    public static j0 parseFrom(InputStream inputStream) {
        return (j0) l6.parseWithIOException(PARSER, inputStream);
    }

    public static j0 parseFrom(InputStream inputStream, t4 t4Var) {
        return (j0) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static j0 parseFrom(com.google.protobuf.d0 d0Var) {
        return (j0) l6.parseWithIOException(PARSER, d0Var);
    }

    public static j0 parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (j0) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
