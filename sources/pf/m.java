package pf;

import com.google.protobuf.b4;
import com.google.protobuf.f7;
import com.google.protobuf.g4;
import com.google.protobuf.g7;
import com.google.protobuf.j6;
import com.google.protobuf.j9;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.m9;
import com.google.protobuf.n9;
import com.google.protobuf.o9;
import com.google.protobuf.p9;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.t9;
import com.google.protobuf.wa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class m extends q5 implements o {
    private p9 assetsBuilder_;
    private List<e> assets_;
    private int bitField0_;
    private long exportDurationMs_;
    private Object exportMusicId_;
    private Object exportMusicSongName_;
    private int exportMusicSourceType_;
    private Object exportTemplateId_;
    private int exportTemplateSourceType_;
    private g7 fixedTemplateIds_;
    private p9 templateActionsBuilder_;
    private List<w> templateActions_;
    private t9 templateRecommendationBuilder_;
    private a0 templateRecommendation_;
    private long totalPreviewDurationMs_;

    /* JADX INFO: Access modifiers changed from: private */
    m() {
        super(null);
        this.assets_ = Collections.emptyList();
        this.templateActions_ = Collections.emptyList();
        this.exportTemplateId_ = "";
        this.exportMusicId_ = "";
        this.exportMusicSongName_ = "";
        this.exportMusicSourceType_ = 1;
        this.exportTemplateSourceType_ = 0;
        this.fixedTemplateIds_ = f7.f26702f;
        maybeForceBuilderInitialization();
    }

    private void ensureAssetsIsMutable() {
        if ((this.bitField0_ & 1) == 0) {
            this.assets_ = new ArrayList(this.assets_);
            this.bitField0_ |= 1;
        }
    }

    private void ensureFixedTemplateIdsIsMutable() {
        if ((this.bitField0_ & 1024) == 0) {
            this.fixedTemplateIds_ = new f7(this.fixedTemplateIds_);
            this.bitField0_ |= 1024;
        }
    }

    private void ensureTemplateActionsIsMutable() {
        if ((this.bitField0_ & 2) == 0) {
            this.templateActions_ = new ArrayList(this.templateActions_);
            this.bitField0_ |= 2;
        }
    }

    private p9 getAssetsFieldBuilder() {
        if (this.assetsBuilder_ == null) {
            this.assetsBuilder_ = new p9(this.assets_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
            this.assets_ = null;
        }
        return this.assetsBuilder_;
    }

    public static final r3 getDescriptor() {
        return y0.f326852k;
    }

    private p9 getTemplateActionsFieldBuilder() {
        if (this.templateActionsBuilder_ == null) {
            this.templateActionsBuilder_ = new p9(this.templateActions_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
            this.templateActions_ = null;
        }
        return this.templateActionsBuilder_;
    }

    private t9 getTemplateRecommendationFieldBuilder() {
        if (this.templateRecommendationBuilder_ == null) {
            this.templateRecommendationBuilder_ = new t9(getTemplateRecommendation(), getParentForChildren(), isClean());
            this.templateRecommendation_ = null;
        }
        return this.templateRecommendationBuilder_;
    }

    private void maybeForceBuilderInitialization() {
        if (l6.alwaysUseFieldBuilders) {
            getAssetsFieldBuilder();
            getTemplateActionsFieldBuilder();
            getTemplateRecommendationFieldBuilder();
        }
    }

    public m addAllAssets(Iterable<? extends e> iterable) {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            ensureAssetsIsMutable();
            com.google.protobuf.e.addAll((Iterable) iterable, (List) this.assets_);
            onChanged();
        } else {
            p9Var.b(iterable);
        }
        return this;
    }

    public m addAllFixedTemplateIds(Iterable<String> iterable) {
        ensureFixedTemplateIdsIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.fixedTemplateIds_);
        onChanged();
        return this;
    }

    public m addAllTemplateActions(Iterable<? extends w> iterable) {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            ensureTemplateActionsIsMutable();
            com.google.protobuf.e.addAll((Iterable) iterable, (List) this.templateActions_);
            onChanged();
        } else {
            p9Var.b(iterable);
        }
        return this;
    }

    public m addAssets(e eVar) {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            eVar.getClass();
            ensureAssetsIsMutable();
            this.assets_.add(eVar);
            onChanged();
        } else {
            p9Var.f(eVar);
        }
        return this;
    }

    public d addAssetsBuilder() {
        return (d) getAssetsFieldBuilder().d(e.getDefaultInstance());
    }

    public m addFixedTemplateIds(String str) {
        str.getClass();
        ensureFixedTemplateIdsIsMutable();
        this.fixedTemplateIds_.add(str);
        onChanged();
        return this;
    }

    public m addFixedTemplateIdsBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        ensureFixedTemplateIdsIsMutable();
        this.fixedTemplateIds_.i(yVar);
        onChanged();
        return this;
    }

    public m addTemplateActions(w wVar) {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            wVar.getClass();
            ensureTemplateActionsIsMutable();
            this.templateActions_.add(wVar);
            onChanged();
        } else {
            p9Var.f(wVar);
        }
        return this;
    }

    public v addTemplateActionsBuilder() {
        return (v) getTemplateActionsFieldBuilder().d(w.getDefaultInstance());
    }

    public m clearAssets() {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            this.assets_ = Collections.emptyList();
            this.bitField0_ &= -2;
            onChanged();
        } else {
            p9Var.h();
        }
        return this;
    }

    public m clearExportDurationMs() {
        this.bitField0_ &= -9;
        this.exportDurationMs_ = 0L;
        onChanged();
        return this;
    }

    public m clearExportMusicId() {
        this.bitField0_ &= -33;
        this.exportMusicId_ = n.getDefaultInstance().getExportMusicId();
        onChanged();
        return this;
    }

    public m clearExportMusicSongName() {
        this.bitField0_ &= -129;
        this.exportMusicSongName_ = n.getDefaultInstance().getExportMusicSongName();
        onChanged();
        return this;
    }

    public m clearExportMusicSourceType() {
        this.bitField0_ &= -257;
        this.exportMusicSourceType_ = 1;
        onChanged();
        return this;
    }

    public m clearExportTemplateId() {
        this.bitField0_ &= -17;
        this.exportTemplateId_ = n.getDefaultInstance().getExportTemplateId();
        onChanged();
        return this;
    }

    public m clearExportTemplateSourceType() {
        this.bitField0_ &= -513;
        this.exportTemplateSourceType_ = 0;
        onChanged();
        return this;
    }

    public m clearFixedTemplateIds() {
        this.fixedTemplateIds_ = f7.f26702f;
        this.bitField0_ &= -1025;
        onChanged();
        return this;
    }

    public m clearTemplateActions() {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            this.templateActions_ = Collections.emptyList();
            this.bitField0_ &= -3;
            onChanged();
        } else {
            p9Var.h();
        }
        return this;
    }

    public m clearTemplateRecommendation() {
        t9 t9Var = this.templateRecommendationBuilder_;
        if (t9Var == null) {
            this.templateRecommendation_ = null;
            onChanged();
        } else {
            t9Var.c();
        }
        this.bitField0_ &= -65;
        return this;
    }

    public m clearTotalPreviewDurationMs() {
        this.bitField0_ &= -5;
        this.totalPreviewDurationMs_ = 0L;
        onChanged();
        return this;
    }

    @Override // pf.o
    public e getAssets(int i16) {
        p9 p9Var = this.assetsBuilder_;
        return p9Var == null ? this.assets_.get(i16) : (e) p9Var.m(i16, false);
    }

    public d getAssetsBuilder(int i16) {
        return (d) getAssetsFieldBuilder().k(i16);
    }

    public List<d> getAssetsBuilderList() {
        p9 assetsFieldBuilder = getAssetsFieldBuilder();
        if (assetsFieldBuilder.f27031g == null) {
            assetsFieldBuilder.f27031g = new m9(assetsFieldBuilder);
        }
        return assetsFieldBuilder.f27031g;
    }

    @Override // pf.o
    public int getAssetsCount() {
        p9 p9Var = this.assetsBuilder_;
        return p9Var == null ? this.assets_.size() : p9Var.l();
    }

    @Override // pf.o
    public List<e> getAssetsList() {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            return Collections.unmodifiableList(this.assets_);
        }
        if (p9Var.f27030f == null) {
            p9Var.f27030f = new n9(p9Var);
        }
        return p9Var.f27030f;
    }

    @Override // pf.o
    public f getAssetsOrBuilder(int i16) {
        p9 p9Var = this.assetsBuilder_;
        return p9Var == null ? this.assets_.get(i16) : (f) p9Var.n(i16);
    }

    @Override // pf.o
    public List<? extends f> getAssetsOrBuilderList() {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            return Collections.unmodifiableList(this.assets_);
        }
        if (p9Var.f27032h == null) {
            p9Var.f27032h = new o9(p9Var);
        }
        return p9Var.f27032h;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326852k;
    }

    @Override // pf.o
    public long getExportDurationMs() {
        return this.exportDurationMs_;
    }

    @Override // pf.o
    public String getExportMusicId() {
        Object obj = this.exportMusicId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.exportMusicId_ = strS;
        }
        return strS;
    }

    @Override // pf.o
    public com.google.protobuf.y getExportMusicIdBytes() {
        Object obj = this.exportMusicId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.exportMusicId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o
    public String getExportMusicSongName() {
        Object obj = this.exportMusicSongName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.exportMusicSongName_ = strS;
        }
        return strS;
    }

    @Override // pf.o
    public com.google.protobuf.y getExportMusicSongNameBytes() {
        Object obj = this.exportMusicSongName_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.exportMusicSongName_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o
    public p getExportMusicSourceType() {
        p pVarA = p.a(this.exportMusicSourceType_);
        return pVarA == null ? p.RECOMMEND : pVarA;
    }

    @Override // pf.o
    public String getExportTemplateId() {
        Object obj = this.exportTemplateId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.exportTemplateId_ = strS;
        }
        return strS;
    }

    @Override // pf.o
    public com.google.protobuf.y getExportTemplateIdBytes() {
        Object obj = this.exportTemplateId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.exportTemplateId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.o
    public c0 getExportTemplateSourceType() {
        c0 c0VarA = c0.a(this.exportTemplateSourceType_);
        return c0VarA == null ? c0.UNKNOWN : c0VarA;
    }

    @Override // pf.o
    public String getFixedTemplateIds(int i16) {
        return (String) this.fixedTemplateIds_.get(i16);
    }

    @Override // pf.o
    public com.google.protobuf.y getFixedTemplateIdsBytes(int i16) {
        return this.fixedTemplateIds_.f(i16);
    }

    @Override // pf.o
    public int getFixedTemplateIdsCount() {
        return this.fixedTemplateIds_.size();
    }

    @Override // pf.o
    public w getTemplateActions(int i16) {
        p9 p9Var = this.templateActionsBuilder_;
        return p9Var == null ? this.templateActions_.get(i16) : (w) p9Var.m(i16, false);
    }

    public v getTemplateActionsBuilder(int i16) {
        return (v) getTemplateActionsFieldBuilder().k(i16);
    }

    public List<v> getTemplateActionsBuilderList() {
        p9 templateActionsFieldBuilder = getTemplateActionsFieldBuilder();
        if (templateActionsFieldBuilder.f27031g == null) {
            templateActionsFieldBuilder.f27031g = new m9(templateActionsFieldBuilder);
        }
        return templateActionsFieldBuilder.f27031g;
    }

    @Override // pf.o
    public int getTemplateActionsCount() {
        p9 p9Var = this.templateActionsBuilder_;
        return p9Var == null ? this.templateActions_.size() : p9Var.l();
    }

    @Override // pf.o
    public List<w> getTemplateActionsList() {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            return Collections.unmodifiableList(this.templateActions_);
        }
        if (p9Var.f27030f == null) {
            p9Var.f27030f = new n9(p9Var);
        }
        return p9Var.f27030f;
    }

    @Override // pf.o
    public x getTemplateActionsOrBuilder(int i16) {
        p9 p9Var = this.templateActionsBuilder_;
        return p9Var == null ? this.templateActions_.get(i16) : (x) p9Var.n(i16);
    }

    @Override // pf.o
    public List<? extends x> getTemplateActionsOrBuilderList() {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            return Collections.unmodifiableList(this.templateActions_);
        }
        if (p9Var.f27032h == null) {
            p9Var.f27032h = new o9(p9Var);
        }
        return p9Var.f27032h;
    }

    @Override // pf.o
    public a0 getTemplateRecommendation() {
        t9 t9Var = this.templateRecommendationBuilder_;
        if (t9Var != null) {
            return (a0) t9Var.e();
        }
        a0 a0Var = this.templateRecommendation_;
        return a0Var == null ? a0.getDefaultInstance() : a0Var;
    }

    public z getTemplateRecommendationBuilder() {
        this.bitField0_ |= 64;
        onChanged();
        return (z) getTemplateRecommendationFieldBuilder().d();
    }

    @Override // pf.o
    public b0 getTemplateRecommendationOrBuilder() {
        t9 t9Var = this.templateRecommendationBuilder_;
        if (t9Var != null) {
            return (b0) t9Var.f();
        }
        a0 a0Var = this.templateRecommendation_;
        return a0Var == null ? a0.getDefaultInstance() : a0Var;
    }

    @Override // pf.o
    public long getTotalPreviewDurationMs() {
        return this.totalPreviewDurationMs_;
    }

    @Override // pf.o
    public boolean hasExportDurationMs() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // pf.o
    public boolean hasExportMusicId() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // pf.o
    public boolean hasExportMusicSongName() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // pf.o
    public boolean hasExportMusicSourceType() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // pf.o
    public boolean hasExportTemplateId() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // pf.o
    public boolean hasExportTemplateSourceType() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // pf.o
    public boolean hasTemplateRecommendation() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // pf.o
    public boolean hasTotalPreviewDurationMs() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326853l;
        j6Var.c(n.class, m.class);
        return j6Var;
    }

    public m mergeTemplateRecommendation(a0 a0Var) {
        a0 a0Var2;
        t9 t9Var = this.templateRecommendationBuilder_;
        if (t9Var == null) {
            if ((this.bitField0_ & 64) == 0 || (a0Var2 = this.templateRecommendation_) == null || a0Var2 == a0.getDefaultInstance()) {
                this.templateRecommendation_ = a0Var;
            } else {
                this.templateRecommendation_ = ((z) a0.newBuilder(this.templateRecommendation_).mergeFrom((k8) a0Var)).buildPartial();
            }
            onChanged();
        } else {
            t9Var.g(a0Var);
        }
        this.bitField0_ |= 64;
        return this;
    }

    public m removeAssets(int i16) {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            ensureAssetsIsMutable();
            this.assets_.remove(i16);
            onChanged();
        } else {
            p9Var.r(i16);
        }
        return this;
    }

    public m removeTemplateActions(int i16) {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            ensureTemplateActionsIsMutable();
            this.templateActions_.remove(i16);
            onChanged();
        } else {
            p9Var.r(i16);
        }
        return this;
    }

    public m setAssets(int i16, e eVar) {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            eVar.getClass();
            ensureAssetsIsMutable();
            this.assets_.set(i16, eVar);
            onChanged();
        } else {
            p9Var.s(i16, eVar);
        }
        return this;
    }

    public m setExportDurationMs(long j16) {
        this.bitField0_ |= 8;
        this.exportDurationMs_ = j16;
        onChanged();
        return this;
    }

    public m setExportMusicId(String str) {
        str.getClass();
        this.bitField0_ |= 32;
        this.exportMusicId_ = str;
        onChanged();
        return this;
    }

    public m setExportMusicIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 32;
        this.exportMusicId_ = yVar;
        onChanged();
        return this;
    }

    public m setExportMusicSongName(String str) {
        str.getClass();
        this.bitField0_ |= 128;
        this.exportMusicSongName_ = str;
        onChanged();
        return this;
    }

    public m setExportMusicSongNameBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 128;
        this.exportMusicSongName_ = yVar;
        onChanged();
        return this;
    }

    public m setExportMusicSourceType(p pVar) {
        pVar.getClass();
        this.bitField0_ |= 256;
        this.exportMusicSourceType_ = pVar.f326841d;
        onChanged();
        return this;
    }

    public m setExportTemplateId(String str) {
        str.getClass();
        this.bitField0_ |= 16;
        this.exportTemplateId_ = str;
        onChanged();
        return this;
    }

    public m setExportTemplateIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 16;
        this.exportTemplateId_ = yVar;
        onChanged();
        return this;
    }

    public m setExportTemplateSourceType(c0 c0Var) {
        c0Var.getClass();
        this.bitField0_ |= 512;
        this.exportTemplateSourceType_ = c0Var.f326830d;
        onChanged();
        return this;
    }

    public m setFixedTemplateIds(int i16, String str) {
        str.getClass();
        ensureFixedTemplateIdsIsMutable();
        this.fixedTemplateIds_.set(i16, str);
        onChanged();
        return this;
    }

    public m setTemplateActions(int i16, w wVar) {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            wVar.getClass();
            ensureTemplateActionsIsMutable();
            this.templateActions_.set(i16, wVar);
            onChanged();
        } else {
            p9Var.s(i16, wVar);
        }
        return this;
    }

    public m setTemplateRecommendation(a0 a0Var) {
        t9 t9Var = this.templateRecommendationBuilder_;
        if (t9Var == null) {
            a0Var.getClass();
            this.templateRecommendation_ = a0Var;
            onChanged();
        } else {
            t9Var.i(a0Var);
        }
        this.bitField0_ |= 64;
        return this;
    }

    public m setTotalPreviewDurationMs(long j16) {
        this.bitField0_ |= 4;
        this.totalPreviewDurationMs_ = j16;
        onChanged();
        return this;
    }

    @Override // pf.o
    public j9 getFixedTemplateIdsList() {
        return this.fixedTemplateIds_.b();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public m addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public n build() {
        n nVarBuildPartial = buildPartial();
        if (nVarBuildPartial.isInitialized()) {
            return nVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) nVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public n buildPartial() {
        int i16;
        n nVar = new n(this);
        int i17 = this.bitField0_;
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            if ((i17 & 1) != 0) {
                this.assets_ = Collections.unmodifiableList(this.assets_);
                this.bitField0_ &= -2;
            }
            nVar.assets_ = this.assets_;
        } else {
            nVar.assets_ = p9Var.g();
        }
        p9 p9Var2 = this.templateActionsBuilder_;
        if (p9Var2 == null) {
            if ((this.bitField0_ & 2) != 0) {
                this.templateActions_ = Collections.unmodifiableList(this.templateActions_);
                this.bitField0_ &= -3;
            }
            nVar.templateActions_ = this.templateActions_;
        } else {
            nVar.templateActions_ = p9Var2.g();
        }
        if ((i17 & 4) != 0) {
            nVar.totalPreviewDurationMs_ = this.totalPreviewDurationMs_;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            nVar.exportDurationMs_ = this.exportDurationMs_;
            i16 |= 2;
        }
        if ((i17 & 16) != 0) {
            i16 |= 4;
        }
        nVar.exportTemplateId_ = this.exportTemplateId_;
        if ((i17 & 32) != 0) {
            i16 |= 8;
        }
        nVar.exportMusicId_ = this.exportMusicId_;
        if ((i17 & 64) != 0) {
            t9 t9Var = this.templateRecommendationBuilder_;
            if (t9Var == null) {
                nVar.templateRecommendation_ = this.templateRecommendation_;
            } else {
                nVar.templateRecommendation_ = (a0) t9Var.b();
            }
            i16 |= 16;
        }
        if ((i17 & 128) != 0) {
            i16 |= 32;
        }
        nVar.exportMusicSongName_ = this.exportMusicSongName_;
        if ((i17 & 256) != 0) {
            i16 |= 64;
        }
        nVar.exportMusicSourceType_ = this.exportMusicSourceType_;
        if ((i17 & 512) != 0) {
            i16 |= 128;
        }
        nVar.exportTemplateSourceType_ = this.exportTemplateSourceType_;
        if ((this.bitField0_ & 1024) != 0) {
            this.fixedTemplateIds_ = this.fixedTemplateIds_.b();
            this.bitField0_ &= -1025;
        }
        nVar.fixedTemplateIds_ = this.fixedTemplateIds_;
        nVar.bitField0_ = i16;
        onBuilt();
        return nVar;
    }

    @Override // com.google.protobuf.q5
    public m clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public n getDefaultInstanceForType() {
        return n.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public m setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public m setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final m setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    public d addAssetsBuilder(int i16) {
        return (d) getAssetsFieldBuilder().c(i16, e.getDefaultInstance());
    }

    public v addTemplateActionsBuilder(int i16) {
        return (v) getTemplateActionsFieldBuilder().c(i16, w.getDefaultInstance());
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m m357clearOneof(g4 g4Var) {
        super.m357clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final m m362mergeUnknownFields(wa waVar) {
        return (m) super.m362mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m m356clear() {
        super.m356clear();
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            this.assets_ = Collections.emptyList();
            this.bitField0_ &= -2;
        } else {
            p9Var.h();
        }
        p9 p9Var2 = this.templateActionsBuilder_;
        if (p9Var2 == null) {
            this.templateActions_ = Collections.emptyList();
            this.bitField0_ &= -3;
        } else {
            p9Var2.h();
        }
        this.totalPreviewDurationMs_ = 0L;
        int i16 = this.bitField0_ & (-5);
        this.exportDurationMs_ = 0L;
        this.exportTemplateId_ = "";
        this.exportMusicId_ = "";
        this.bitField0_ = i16 & (-9) & (-17) & (-33);
        t9 t9Var = this.templateRecommendationBuilder_;
        if (t9Var == null) {
            this.templateRecommendation_ = null;
        } else {
            t9Var.c();
        }
        int i17 = this.bitField0_ & (-65);
        this.exportMusicSongName_ = "";
        this.exportMusicSourceType_ = 1;
        this.exportTemplateSourceType_ = 0;
        int i18 = i17 & (-129) & (-257) & (-513);
        this.bitField0_ = i18;
        this.fixedTemplateIds_ = f7.f26702f;
        this.bitField0_ = i18 & (-1025);
        return this;
    }

    public m addAssets(int i16, e eVar) {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            eVar.getClass();
            ensureAssetsIsMutable();
            this.assets_.add(i16, eVar);
            onChanged();
        } else {
            p9Var.e(i16, eVar);
        }
        return this;
    }

    public m addTemplateActions(int i16, w wVar) {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            wVar.getClass();
            ensureTemplateActionsIsMutable();
            this.templateActions_.add(i16, wVar);
            onChanged();
        } else {
            p9Var.e(i16, wVar);
        }
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m m361clone() {
        return (m) super.m361clone();
    }

    public m setAssets(int i16, d dVar) {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            ensureAssetsIsMutable();
            this.assets_.set(i16, dVar.build());
            onChanged();
        } else {
            p9Var.s(i16, dVar.build());
        }
        return this;
    }

    public m setTemplateActions(int i16, v vVar) {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            ensureTemplateActionsIsMutable();
            this.templateActions_.set(i16, vVar.build());
            onChanged();
        } else {
            p9Var.s(i16, vVar.build());
        }
        return this;
    }

    public m setTemplateRecommendation(z zVar) {
        t9 t9Var = this.templateRecommendationBuilder_;
        if (t9Var == null) {
            this.templateRecommendation_ = zVar.build();
            onChanged();
        } else {
            t9Var.i(zVar.build());
        }
        this.bitField0_ |= 64;
        return this;
    }

    public /* synthetic */ m(r5 r5Var, b bVar) {
        this(r5Var);
    }

    public /* synthetic */ m(b bVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    m(r5 r5Var) {
        super(r5Var);
        this.assets_ = Collections.emptyList();
        this.templateActions_ = Collections.emptyList();
        this.exportTemplateId_ = "";
        this.exportMusicId_ = "";
        this.exportMusicSongName_ = "";
        this.exportMusicSourceType_ = 1;
        this.exportTemplateSourceType_ = 0;
        this.fixedTemplateIds_ = f7.f26702f;
        maybeForceBuilderInitialization();
    }

    public m addAssets(d dVar) {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            ensureAssetsIsMutable();
            this.assets_.add(dVar.build());
            onChanged();
        } else {
            p9Var.f(dVar.build());
        }
        return this;
    }

    public m addTemplateActions(v vVar) {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            ensureTemplateActionsIsMutable();
            this.templateActions_.add(vVar.build());
            onChanged();
        } else {
            p9Var.f(vVar.build());
        }
        return this;
    }

    public m addAssets(int i16, d dVar) {
        p9 p9Var = this.assetsBuilder_;
        if (p9Var == null) {
            ensureAssetsIsMutable();
            this.assets_.add(i16, dVar.build());
            onChanged();
        } else {
            p9Var.e(i16, dVar.build());
        }
        return this;
    }

    public m addTemplateActions(int i16, v vVar) {
        p9 p9Var = this.templateActionsBuilder_;
        if (p9Var == null) {
            ensureTemplateActionsIsMutable();
            this.templateActions_.add(i16, vVar.build());
            onChanged();
        } else {
            p9Var.e(i16, vVar.build());
        }
        return this;
    }
}
