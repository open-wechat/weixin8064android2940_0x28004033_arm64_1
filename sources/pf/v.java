package pf;

import com.google.protobuf.b4;
import com.google.protobuf.g4;
import com.google.protobuf.j6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.m9;
import com.google.protobuf.n9;
import com.google.protobuf.o9;
import com.google.protobuf.p9;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.wa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class v extends q5 implements x {
    private int bitField0_;
    private p9 musicActionsBuilder_;
    private List<s> musicActions_;
    private long previewDurationMs_;
    private Object previewTemplateId_;
    private int previewTemplateSourceType_;

    /* JADX INFO: Access modifiers changed from: private */
    v() {
        super(null);
        this.previewTemplateId_ = "";
        this.previewTemplateSourceType_ = 0;
        this.musicActions_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    private void ensureMusicActionsIsMutable() {
        if ((this.bitField0_ & 8) == 0) {
            this.musicActions_ = new ArrayList(this.musicActions_);
            this.bitField0_ |= 8;
        }
    }

    public static final r3 getDescriptor() {
        return y0.f326848g;
    }

    private p9 getMusicActionsFieldBuilder() {
        if (this.musicActionsBuilder_ == null) {
            this.musicActionsBuilder_ = new p9(this.musicActions_, (this.bitField0_ & 8) != 0, getParentForChildren(), isClean());
            this.musicActions_ = null;
        }
        return this.musicActionsBuilder_;
    }

    private void maybeForceBuilderInitialization() {
        if (l6.alwaysUseFieldBuilders) {
            getMusicActionsFieldBuilder();
        }
    }

    public v addAllMusicActions(Iterable<? extends s> iterable) {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            ensureMusicActionsIsMutable();
            com.google.protobuf.e.addAll((Iterable) iterable, (List) this.musicActions_);
            onChanged();
        } else {
            p9Var.b(iterable);
        }
        return this;
    }

    public v addMusicActions(s sVar) {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            sVar.getClass();
            ensureMusicActionsIsMutable();
            this.musicActions_.add(sVar);
            onChanged();
        } else {
            p9Var.f(sVar);
        }
        return this;
    }

    public r addMusicActionsBuilder() {
        return (r) getMusicActionsFieldBuilder().d(s.getDefaultInstance());
    }

    public v clearMusicActions() {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            this.musicActions_ = Collections.emptyList();
            this.bitField0_ &= -9;
            onChanged();
        } else {
            p9Var.h();
        }
        return this;
    }

    public v clearPreviewDurationMs() {
        this.bitField0_ &= -5;
        this.previewDurationMs_ = 0L;
        onChanged();
        return this;
    }

    public v clearPreviewTemplateId() {
        this.bitField0_ &= -2;
        this.previewTemplateId_ = w.getDefaultInstance().getPreviewTemplateId();
        onChanged();
        return this;
    }

    public v clearPreviewTemplateSourceType() {
        this.bitField0_ &= -3;
        this.previewTemplateSourceType_ = 0;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326848g;
    }

    @Override // pf.x
    public s getMusicActions(int i16) {
        p9 p9Var = this.musicActionsBuilder_;
        return p9Var == null ? this.musicActions_.get(i16) : (s) p9Var.m(i16, false);
    }

    public r getMusicActionsBuilder(int i16) {
        return (r) getMusicActionsFieldBuilder().k(i16);
    }

    public List<r> getMusicActionsBuilderList() {
        p9 musicActionsFieldBuilder = getMusicActionsFieldBuilder();
        if (musicActionsFieldBuilder.f27031g == null) {
            musicActionsFieldBuilder.f27031g = new m9(musicActionsFieldBuilder);
        }
        return musicActionsFieldBuilder.f27031g;
    }

    @Override // pf.x
    public int getMusicActionsCount() {
        p9 p9Var = this.musicActionsBuilder_;
        return p9Var == null ? this.musicActions_.size() : p9Var.l();
    }

    @Override // pf.x
    public List<s> getMusicActionsList() {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            return Collections.unmodifiableList(this.musicActions_);
        }
        if (p9Var.f27030f == null) {
            p9Var.f27030f = new n9(p9Var);
        }
        return p9Var.f27030f;
    }

    @Override // pf.x
    public t getMusicActionsOrBuilder(int i16) {
        p9 p9Var = this.musicActionsBuilder_;
        return p9Var == null ? this.musicActions_.get(i16) : (t) p9Var.n(i16);
    }

    @Override // pf.x
    public List<? extends t> getMusicActionsOrBuilderList() {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            return Collections.unmodifiableList(this.musicActions_);
        }
        if (p9Var.f27032h == null) {
            p9Var.f27032h = new o9(p9Var);
        }
        return p9Var.f27032h;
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

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326849h;
        j6Var.c(w.class, v.class);
        return j6Var;
    }

    public v removeMusicActions(int i16) {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            ensureMusicActionsIsMutable();
            this.musicActions_.remove(i16);
            onChanged();
        } else {
            p9Var.r(i16);
        }
        return this;
    }

    public v setMusicActions(int i16, s sVar) {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            sVar.getClass();
            ensureMusicActionsIsMutable();
            this.musicActions_.set(i16, sVar);
            onChanged();
        } else {
            p9Var.s(i16, sVar);
        }
        return this;
    }

    public v setPreviewDurationMs(long j16) {
        this.bitField0_ |= 4;
        this.previewDurationMs_ = j16;
        onChanged();
        return this;
    }

    public v setPreviewTemplateId(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.previewTemplateId_ = str;
        onChanged();
        return this;
    }

    public v setPreviewTemplateIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 1;
        this.previewTemplateId_ = yVar;
        onChanged();
        return this;
    }

    public v setPreviewTemplateSourceType(c0 c0Var) {
        c0Var.getClass();
        this.bitField0_ |= 2;
        this.previewTemplateSourceType_ = c0Var.f326830d;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public v addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public w build() {
        w wVarBuildPartial = buildPartial();
        if (wVarBuildPartial.isInitialized()) {
            return wVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) wVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public w buildPartial() {
        w wVar = new w(this);
        int i16 = this.bitField0_;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        wVar.previewTemplateId_ = this.previewTemplateId_;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        wVar.previewTemplateSourceType_ = this.previewTemplateSourceType_;
        if ((i16 & 4) != 0) {
            wVar.previewDurationMs_ = this.previewDurationMs_;
            i17 |= 4;
        }
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            if ((this.bitField0_ & 8) != 0) {
                this.musicActions_ = Collections.unmodifiableList(this.musicActions_);
                this.bitField0_ &= -9;
            }
            wVar.musicActions_ = this.musicActions_;
        } else {
            wVar.musicActions_ = p9Var.g();
        }
        wVar.bitField0_ = i17;
        onBuilt();
        return wVar;
    }

    @Override // com.google.protobuf.q5
    public v clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public w getDefaultInstanceForType() {
        return w.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public v setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public v setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final v setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    public r addMusicActionsBuilder(int i16) {
        return (r) getMusicActionsFieldBuilder().c(i16, s.getDefaultInstance());
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public v m389clearOneof(g4 g4Var) {
        super.m389clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final v m394mergeUnknownFields(wa waVar) {
        return (v) super.m394mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public v m388clear() {
        super.m388clear();
        this.previewTemplateId_ = "";
        int i16 = this.bitField0_ & (-2);
        this.previewTemplateSourceType_ = 0;
        this.previewDurationMs_ = 0L;
        this.bitField0_ = i16 & (-3) & (-5);
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            this.musicActions_ = Collections.emptyList();
            this.bitField0_ &= -9;
        } else {
            p9Var.h();
        }
        return this;
    }

    public /* synthetic */ v(r5 r5Var, b bVar) {
        this(r5Var);
    }

    public /* synthetic */ v(b bVar) {
        this();
    }

    public v addMusicActions(int i16, s sVar) {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            sVar.getClass();
            ensureMusicActionsIsMutable();
            this.musicActions_.add(i16, sVar);
            onChanged();
        } else {
            p9Var.e(i16, sVar);
        }
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public v m393clone() {
        return (v) super.m393clone();
    }

    public v setMusicActions(int i16, r rVar) {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            ensureMusicActionsIsMutable();
            this.musicActions_.set(i16, rVar.build());
            onChanged();
        } else {
            p9Var.s(i16, rVar.build());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    v(r5 r5Var) {
        super(r5Var);
        this.previewTemplateId_ = "";
        this.previewTemplateSourceType_ = 0;
        this.musicActions_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    public v addMusicActions(r rVar) {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            ensureMusicActionsIsMutable();
            this.musicActions_.add(rVar.build());
            onChanged();
        } else {
            p9Var.f(rVar.build());
        }
        return this;
    }

    public v addMusicActions(int i16, r rVar) {
        p9 p9Var = this.musicActionsBuilder_;
        if (p9Var == null) {
            ensureMusicActionsIsMutable();
            this.musicActions_.add(i16, rVar.build());
            onChanged();
        } else {
            p9Var.e(i16, rVar.build());
        }
        return this;
    }
}
