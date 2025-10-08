package pf;

import com.google.protobuf.b4;
import com.google.protobuf.g4;
import com.google.protobuf.j6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.wa;

/* loaded from: classes14.dex */
public final class r extends q5 implements t {
    private int bitField0_;
    private long previewDurationMs_;
    private Object previewMusicId_;
    private Object previewMusicSongName_;
    private int previewMusicSourceType_;
    private long timelineDurationMs_;

    private r() {
        super(null);
        this.previewMusicId_ = "";
        this.previewMusicSourceType_ = 1;
        this.previewMusicSongName_ = "";
        maybeForceBuilderInitialization();
    }

    public static final r3 getDescriptor() {
        return y0.f326846e;
    }

    private void maybeForceBuilderInitialization() {
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    public r clearPreviewDurationMs() {
        this.bitField0_ &= -9;
        this.previewDurationMs_ = 0L;
        onChanged();
        return this;
    }

    public r clearPreviewMusicId() {
        this.bitField0_ &= -2;
        this.previewMusicId_ = s.getDefaultInstance().getPreviewMusicId();
        onChanged();
        return this;
    }

    public r clearPreviewMusicSongName() {
        this.bitField0_ &= -5;
        this.previewMusicSongName_ = s.getDefaultInstance().getPreviewMusicSongName();
        onChanged();
        return this;
    }

    public r clearPreviewMusicSourceType() {
        this.bitField0_ &= -3;
        this.previewMusicSourceType_ = 1;
        onChanged();
        return this;
    }

    public r clearTimelineDurationMs() {
        this.bitField0_ &= -17;
        this.timelineDurationMs_ = 0L;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326846e;
    }

    @Override // pf.t
    public long getPreviewDurationMs() {
        return this.previewDurationMs_;
    }

    @Override // pf.t
    public String getPreviewMusicId() {
        Object obj = this.previewMusicId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.previewMusicId_ = strS;
        }
        return strS;
    }

    @Override // pf.t
    public com.google.protobuf.y getPreviewMusicIdBytes() {
        Object obj = this.previewMusicId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.previewMusicId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t
    public String getPreviewMusicSongName() {
        Object obj = this.previewMusicSongName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.previewMusicSongName_ = strS;
        }
        return strS;
    }

    @Override // pf.t
    public com.google.protobuf.y getPreviewMusicSongNameBytes() {
        Object obj = this.previewMusicSongName_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.previewMusicSongName_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.t
    public p getPreviewMusicSourceType() {
        p pVarA = p.a(this.previewMusicSourceType_);
        return pVarA == null ? p.RECOMMEND : pVarA;
    }

    @Override // pf.t
    public long getTimelineDurationMs() {
        return this.timelineDurationMs_;
    }

    @Override // pf.t
    public boolean hasPreviewDurationMs() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // pf.t
    public boolean hasPreviewMusicId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // pf.t
    public boolean hasPreviewMusicSongName() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // pf.t
    public boolean hasPreviewMusicSourceType() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // pf.t
    public boolean hasTimelineDurationMs() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326847f;
        j6Var.c(s.class, r.class);
        return j6Var;
    }

    public r setPreviewDurationMs(long j16) {
        this.bitField0_ |= 8;
        this.previewDurationMs_ = j16;
        onChanged();
        return this;
    }

    public r setPreviewMusicId(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.previewMusicId_ = str;
        onChanged();
        return this;
    }

    public r setPreviewMusicIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 1;
        this.previewMusicId_ = yVar;
        onChanged();
        return this;
    }

    public r setPreviewMusicSongName(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.previewMusicSongName_ = str;
        onChanged();
        return this;
    }

    public r setPreviewMusicSongNameBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 4;
        this.previewMusicSongName_ = yVar;
        onChanged();
        return this;
    }

    public r setPreviewMusicSourceType(p pVar) {
        pVar.getClass();
        this.bitField0_ |= 2;
        this.previewMusicSourceType_ = pVar.f326841d;
        onChanged();
        return this;
    }

    public r setTimelineDurationMs(long j16) {
        this.bitField0_ |= 16;
        this.timelineDurationMs_ = j16;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public r addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public s build() {
        s sVarBuildPartial = buildPartial();
        if (sVarBuildPartial.isInitialized()) {
            return sVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) sVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public s buildPartial() {
        s sVar = new s(this);
        int i16 = this.bitField0_;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        sVar.previewMusicId_ = this.previewMusicId_;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        sVar.previewMusicSourceType_ = this.previewMusicSourceType_;
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        sVar.previewMusicSongName_ = this.previewMusicSongName_;
        if ((i16 & 8) != 0) {
            sVar.previewDurationMs_ = this.previewDurationMs_;
            i17 |= 8;
        }
        if ((i16 & 16) != 0) {
            sVar.timelineDurationMs_ = this.timelineDurationMs_;
            i17 |= 16;
        }
        sVar.bitField0_ = i17;
        onBuilt();
        return sVar;
    }

    @Override // com.google.protobuf.q5
    public r clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public s getDefaultInstanceForType() {
        return s.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public r setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public r setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final r setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public r m373clearOneof(g4 g4Var) {
        super.m373clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final r m378mergeUnknownFields(wa waVar) {
        return (r) super.m378mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public r m372clear() {
        super.m372clear();
        this.previewMusicId_ = "";
        int i16 = this.bitField0_ & (-2);
        this.previewMusicSourceType_ = 1;
        this.previewMusicSongName_ = "";
        this.previewDurationMs_ = 0L;
        this.timelineDurationMs_ = 0L;
        this.bitField0_ = i16 & (-3) & (-5) & (-9) & (-17);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public r m377clone() {
        return (r) super.m377clone();
    }

    private r(r5 r5Var) {
        super(r5Var);
        this.previewMusicId_ = "";
        this.previewMusicSourceType_ = 1;
        this.previewMusicSongName_ = "";
        maybeForceBuilderInitialization();
    }
}
