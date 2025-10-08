package pf;

import com.google.protobuf.b4;
import com.google.protobuf.g4;
import com.google.protobuf.j6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.m6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.t6;
import com.google.protobuf.wa;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class d extends q5 implements f {
    private Object aiTags_;
    private Object aspectRatio_;
    private Object assetFilePath_;
    private Object assetIdentifier_;
    private int bitField0_;
    private long durationMs_;
    private t6 imageClassExceeds_;
    private t6 imageClassLabels_;
    private boolean isOverThreshold_;
    private int mediaType_;
    private Object originId_;
    private t6 videoClassAudioLabels_;
    private t6 videoClassVisualExceeds_;
    private t6 videoClassVisualLabels_;

    private d() {
        super(null);
        this.mediaType_ = 1;
        this.aspectRatio_ = "";
        this.aiTags_ = "";
        this.originId_ = "";
        this.videoClassAudioLabels_ = l6.emptyIntList();
        this.imageClassLabels_ = l6.emptyIntList();
        this.imageClassExceeds_ = l6.emptyIntList();
        this.videoClassVisualLabels_ = l6.emptyIntList();
        this.videoClassVisualExceeds_ = l6.emptyIntList();
        this.assetIdentifier_ = "";
        this.assetFilePath_ = "";
        maybeForceBuilderInitialization();
    }

    private void ensureImageClassExceedsIsMutable() {
        if ((this.bitField0_ & 256) == 0) {
            this.imageClassExceeds_ = l6.mutableCopy(this.imageClassExceeds_);
            this.bitField0_ |= 256;
        }
    }

    private void ensureImageClassLabelsIsMutable() {
        if ((this.bitField0_ & 128) == 0) {
            this.imageClassLabels_ = l6.mutableCopy(this.imageClassLabels_);
            this.bitField0_ |= 128;
        }
    }

    private void ensureVideoClassAudioLabelsIsMutable() {
        if ((this.bitField0_ & 64) == 0) {
            this.videoClassAudioLabels_ = l6.mutableCopy(this.videoClassAudioLabels_);
            this.bitField0_ |= 64;
        }
    }

    private void ensureVideoClassVisualExceedsIsMutable() {
        if ((this.bitField0_ & 1024) == 0) {
            this.videoClassVisualExceeds_ = l6.mutableCopy(this.videoClassVisualExceeds_);
            this.bitField0_ |= 1024;
        }
    }

    private void ensureVideoClassVisualLabelsIsMutable() {
        if ((this.bitField0_ & 512) == 0) {
            this.videoClassVisualLabels_ = l6.mutableCopy(this.videoClassVisualLabels_);
            this.bitField0_ |= 512;
        }
    }

    public static final r3 getDescriptor() {
        return y0.f326844c;
    }

    private void maybeForceBuilderInitialization() {
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    public d addAllImageClassExceeds(Iterable<? extends Integer> iterable) {
        ensureImageClassExceedsIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.imageClassExceeds_);
        onChanged();
        return this;
    }

    public d addAllImageClassLabels(Iterable<? extends Integer> iterable) {
        ensureImageClassLabelsIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.imageClassLabels_);
        onChanged();
        return this;
    }

    public d addAllVideoClassAudioLabels(Iterable<? extends Integer> iterable) {
        ensureVideoClassAudioLabelsIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.videoClassAudioLabels_);
        onChanged();
        return this;
    }

    public d addAllVideoClassVisualExceeds(Iterable<? extends Integer> iterable) {
        ensureVideoClassVisualExceedsIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.videoClassVisualExceeds_);
        onChanged();
        return this;
    }

    public d addAllVideoClassVisualLabels(Iterable<? extends Integer> iterable) {
        ensureVideoClassVisualLabelsIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.videoClassVisualLabels_);
        onChanged();
        return this;
    }

    public d addImageClassExceeds(int i16) {
        ensureImageClassExceedsIsMutable();
        ((m6) this.imageClassExceeds_).e(i16);
        onChanged();
        return this;
    }

    public d addImageClassLabels(int i16) {
        ensureImageClassLabelsIsMutable();
        ((m6) this.imageClassLabels_).e(i16);
        onChanged();
        return this;
    }

    public d addVideoClassAudioLabels(int i16) {
        ensureVideoClassAudioLabelsIsMutable();
        ((m6) this.videoClassAudioLabels_).e(i16);
        onChanged();
        return this;
    }

    public d addVideoClassVisualExceeds(int i16) {
        ensureVideoClassVisualExceedsIsMutable();
        ((m6) this.videoClassVisualExceeds_).e(i16);
        onChanged();
        return this;
    }

    public d addVideoClassVisualLabels(int i16) {
        ensureVideoClassVisualLabelsIsMutable();
        ((m6) this.videoClassVisualLabels_).e(i16);
        onChanged();
        return this;
    }

    public d clearAiTags() {
        this.bitField0_ &= -9;
        this.aiTags_ = e.getDefaultInstance().getAiTags();
        onChanged();
        return this;
    }

    public d clearAspectRatio() {
        this.bitField0_ &= -5;
        this.aspectRatio_ = e.getDefaultInstance().getAspectRatio();
        onChanged();
        return this;
    }

    public d clearAssetFilePath() {
        this.bitField0_ &= -4097;
        this.assetFilePath_ = e.getDefaultInstance().getAssetFilePath();
        onChanged();
        return this;
    }

    public d clearAssetIdentifier() {
        this.bitField0_ &= -2049;
        this.assetIdentifier_ = e.getDefaultInstance().getAssetIdentifier();
        onChanged();
        return this;
    }

    public d clearDurationMs() {
        this.bitField0_ &= -3;
        this.durationMs_ = 0L;
        onChanged();
        return this;
    }

    public d clearImageClassExceeds() {
        this.imageClassExceeds_ = l6.emptyIntList();
        this.bitField0_ &= -257;
        onChanged();
        return this;
    }

    public d clearImageClassLabels() {
        this.imageClassLabels_ = l6.emptyIntList();
        this.bitField0_ &= -129;
        onChanged();
        return this;
    }

    public d clearIsOverThreshold() {
        this.bitField0_ &= -33;
        this.isOverThreshold_ = false;
        onChanged();
        return this;
    }

    public d clearMediaType() {
        this.bitField0_ &= -2;
        this.mediaType_ = 1;
        onChanged();
        return this;
    }

    public d clearOriginId() {
        this.bitField0_ &= -17;
        this.originId_ = e.getDefaultInstance().getOriginId();
        onChanged();
        return this;
    }

    public d clearVideoClassAudioLabels() {
        this.videoClassAudioLabels_ = l6.emptyIntList();
        this.bitField0_ &= -65;
        onChanged();
        return this;
    }

    public d clearVideoClassVisualExceeds() {
        this.videoClassVisualExceeds_ = l6.emptyIntList();
        this.bitField0_ &= -1025;
        onChanged();
        return this;
    }

    public d clearVideoClassVisualLabels() {
        this.videoClassVisualLabels_ = l6.emptyIntList();
        this.bitField0_ &= -513;
        onChanged();
        return this;
    }

    @Override // pf.f
    public String getAiTags() {
        Object obj = this.aiTags_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.aiTags_ = strS;
        }
        return strS;
    }

    @Override // pf.f
    public com.google.protobuf.y getAiTagsBytes() {
        Object obj = this.aiTags_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.aiTags_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.f
    public String getAspectRatio() {
        Object obj = this.aspectRatio_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.aspectRatio_ = strS;
        }
        return strS;
    }

    @Override // pf.f
    public com.google.protobuf.y getAspectRatioBytes() {
        Object obj = this.aspectRatio_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.aspectRatio_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.f
    public String getAssetFilePath() {
        Object obj = this.assetFilePath_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.assetFilePath_ = strS;
        }
        return strS;
    }

    @Override // pf.f
    public com.google.protobuf.y getAssetFilePathBytes() {
        Object obj = this.assetFilePath_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.assetFilePath_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.f
    public String getAssetIdentifier() {
        Object obj = this.assetIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.assetIdentifier_ = strS;
        }
        return strS;
    }

    @Override // pf.f
    public com.google.protobuf.y getAssetIdentifierBytes() {
        Object obj = this.assetIdentifier_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.assetIdentifier_ = yVarJ;
        return yVarJ;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326844c;
    }

    @Override // pf.f
    public long getDurationMs() {
        return this.durationMs_;
    }

    @Override // pf.f
    public int getImageClassExceeds(int i16) {
        return ((m6) this.imageClassExceeds_).h(i16);
    }

    @Override // pf.f
    public int getImageClassExceedsCount() {
        return ((m6) this.imageClassExceeds_).f26945f;
    }

    @Override // pf.f
    public List<Integer> getImageClassExceedsList() {
        return (this.bitField0_ & 256) != 0 ? Collections.unmodifiableList(this.imageClassExceeds_) : this.imageClassExceeds_;
    }

    @Override // pf.f
    public int getImageClassLabels(int i16) {
        return ((m6) this.imageClassLabels_).h(i16);
    }

    @Override // pf.f
    public int getImageClassLabelsCount() {
        return ((m6) this.imageClassLabels_).f26945f;
    }

    @Override // pf.f
    public List<Integer> getImageClassLabelsList() {
        return (this.bitField0_ & 128) != 0 ? Collections.unmodifiableList(this.imageClassLabels_) : this.imageClassLabels_;
    }

    @Override // pf.f
    public boolean getIsOverThreshold() {
        return this.isOverThreshold_;
    }

    @Override // pf.f
    public k getMediaType() {
        k kVarA = k.a(this.mediaType_);
        return kVarA == null ? k.IMAGE : kVarA;
    }

    @Override // pf.f
    public String getOriginId() {
        Object obj = this.originId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.originId_ = strS;
        }
        return strS;
    }

    @Override // pf.f
    public com.google.protobuf.y getOriginIdBytes() {
        Object obj = this.originId_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.originId_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.f
    public int getVideoClassAudioLabels(int i16) {
        return ((m6) this.videoClassAudioLabels_).h(i16);
    }

    @Override // pf.f
    public int getVideoClassAudioLabelsCount() {
        return ((m6) this.videoClassAudioLabels_).f26945f;
    }

    @Override // pf.f
    public List<Integer> getVideoClassAudioLabelsList() {
        return (this.bitField0_ & 64) != 0 ? Collections.unmodifiableList(this.videoClassAudioLabels_) : this.videoClassAudioLabels_;
    }

    @Override // pf.f
    public int getVideoClassVisualExceeds(int i16) {
        return ((m6) this.videoClassVisualExceeds_).h(i16);
    }

    @Override // pf.f
    public int getVideoClassVisualExceedsCount() {
        return ((m6) this.videoClassVisualExceeds_).f26945f;
    }

    @Override // pf.f
    public List<Integer> getVideoClassVisualExceedsList() {
        return (this.bitField0_ & 1024) != 0 ? Collections.unmodifiableList(this.videoClassVisualExceeds_) : this.videoClassVisualExceeds_;
    }

    @Override // pf.f
    public int getVideoClassVisualLabels(int i16) {
        return ((m6) this.videoClassVisualLabels_).h(i16);
    }

    @Override // pf.f
    public int getVideoClassVisualLabelsCount() {
        return ((m6) this.videoClassVisualLabels_).f26945f;
    }

    @Override // pf.f
    public List<Integer> getVideoClassVisualLabelsList() {
        return (this.bitField0_ & 512) != 0 ? Collections.unmodifiableList(this.videoClassVisualLabels_) : this.videoClassVisualLabels_;
    }

    @Override // pf.f
    public boolean hasAiTags() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // pf.f
    public boolean hasAspectRatio() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // pf.f
    public boolean hasAssetFilePath() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // pf.f
    public boolean hasAssetIdentifier() {
        return (this.bitField0_ & 2048) != 0;
    }

    @Override // pf.f
    public boolean hasDurationMs() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // pf.f
    public boolean hasIsOverThreshold() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // pf.f
    public boolean hasMediaType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // pf.f
    public boolean hasOriginId() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326845d;
        j6Var.c(e.class, d.class);
        return j6Var;
    }

    public d setAiTags(String str) {
        str.getClass();
        this.bitField0_ |= 8;
        this.aiTags_ = str;
        onChanged();
        return this;
    }

    public d setAiTagsBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 8;
        this.aiTags_ = yVar;
        onChanged();
        return this;
    }

    public d setAspectRatio(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.aspectRatio_ = str;
        onChanged();
        return this;
    }

    public d setAspectRatioBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 4;
        this.aspectRatio_ = yVar;
        onChanged();
        return this;
    }

    public d setAssetFilePath(String str) {
        str.getClass();
        this.bitField0_ |= 4096;
        this.assetFilePath_ = str;
        onChanged();
        return this;
    }

    public d setAssetFilePathBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 4096;
        this.assetFilePath_ = yVar;
        onChanged();
        return this;
    }

    public d setAssetIdentifier(String str) {
        str.getClass();
        this.bitField0_ |= 2048;
        this.assetIdentifier_ = str;
        onChanged();
        return this;
    }

    public d setAssetIdentifierBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 2048;
        this.assetIdentifier_ = yVar;
        onChanged();
        return this;
    }

    public d setDurationMs(long j16) {
        this.bitField0_ |= 2;
        this.durationMs_ = j16;
        onChanged();
        return this;
    }

    public d setImageClassExceeds(int i16, int i17) {
        ensureImageClassExceedsIsMutable();
        ((m6) this.imageClassExceeds_).l(i16, i17);
        onChanged();
        return this;
    }

    public d setImageClassLabels(int i16, int i17) {
        ensureImageClassLabelsIsMutable();
        ((m6) this.imageClassLabels_).l(i16, i17);
        onChanged();
        return this;
    }

    public d setIsOverThreshold(boolean z16) {
        this.bitField0_ |= 32;
        this.isOverThreshold_ = z16;
        onChanged();
        return this;
    }

    public d setMediaType(k kVar) {
        kVar.getClass();
        this.bitField0_ |= 1;
        this.mediaType_ = kVar.f326835d;
        onChanged();
        return this;
    }

    public d setOriginId(String str) {
        str.getClass();
        this.bitField0_ |= 16;
        this.originId_ = str;
        onChanged();
        return this;
    }

    public d setOriginIdBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 16;
        this.originId_ = yVar;
        onChanged();
        return this;
    }

    public d setVideoClassAudioLabels(int i16, int i17) {
        ensureVideoClassAudioLabelsIsMutable();
        ((m6) this.videoClassAudioLabels_).l(i16, i17);
        onChanged();
        return this;
    }

    public d setVideoClassVisualExceeds(int i16, int i17) {
        ensureVideoClassVisualExceedsIsMutable();
        ((m6) this.videoClassVisualExceeds_).l(i16, i17);
        onChanged();
        return this;
    }

    public d setVideoClassVisualLabels(int i16, int i17) {
        ensureVideoClassVisualLabelsIsMutable();
        ((m6) this.videoClassVisualLabels_).l(i16, i17);
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public d addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public e build() {
        e eVarBuildPartial = buildPartial();
        if (eVarBuildPartial.isInitialized()) {
            return eVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) eVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public e buildPartial() {
        e eVar = new e(this);
        int i16 = this.bitField0_;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        eVar.mediaType_ = this.mediaType_;
        if ((i16 & 2) != 0) {
            eVar.durationMs_ = this.durationMs_;
            i17 |= 2;
        }
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        eVar.aspectRatio_ = this.aspectRatio_;
        if ((i16 & 8) != 0) {
            i17 |= 8;
        }
        eVar.aiTags_ = this.aiTags_;
        if ((i16 & 16) != 0) {
            i17 |= 16;
        }
        eVar.originId_ = this.originId_;
        if ((i16 & 32) != 0) {
            eVar.isOverThreshold_ = this.isOverThreshold_;
            i17 |= 32;
        }
        int i18 = this.bitField0_;
        if ((i18 & 64) != 0) {
            ((com.google.protobuf.h) this.videoClassAudioLabels_).f26761d = false;
            this.bitField0_ = i18 & (-65);
        }
        eVar.videoClassAudioLabels_ = this.videoClassAudioLabels_;
        int i19 = this.bitField0_;
        if ((i19 & 128) != 0) {
            ((com.google.protobuf.h) this.imageClassLabels_).f26761d = false;
            this.bitField0_ = i19 & (-129);
        }
        eVar.imageClassLabels_ = this.imageClassLabels_;
        int i26 = this.bitField0_;
        if ((i26 & 256) != 0) {
            ((com.google.protobuf.h) this.imageClassExceeds_).f26761d = false;
            this.bitField0_ = i26 & (-257);
        }
        eVar.imageClassExceeds_ = this.imageClassExceeds_;
        int i27 = this.bitField0_;
        if ((i27 & 512) != 0) {
            ((com.google.protobuf.h) this.videoClassVisualLabels_).f26761d = false;
            this.bitField0_ = i27 & (-513);
        }
        eVar.videoClassVisualLabels_ = this.videoClassVisualLabels_;
        int i28 = this.bitField0_;
        if ((i28 & 1024) != 0) {
            ((com.google.protobuf.h) this.videoClassVisualExceeds_).f26761d = false;
            this.bitField0_ = i28 & (-1025);
        }
        eVar.videoClassVisualExceeds_ = this.videoClassVisualExceeds_;
        if ((i16 & 2048) != 0) {
            i17 |= 64;
        }
        eVar.assetIdentifier_ = this.assetIdentifier_;
        if ((i16 & 4096) != 0) {
            i17 |= 128;
        }
        eVar.assetFilePath_ = this.assetFilePath_;
        eVar.bitField0_ = i17;
        onBuilt();
        return eVar;
    }

    @Override // com.google.protobuf.q5
    public d clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public e getDefaultInstanceForType() {
        return e.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public d setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public d setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final d setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d m325clearOneof(g4 g4Var) {
        super.m325clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final d m330mergeUnknownFields(wa waVar) {
        return (d) super.m330mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d m324clear() {
        super.m324clear();
        this.mediaType_ = 1;
        int i16 = this.bitField0_ & (-2);
        this.durationMs_ = 0L;
        this.aspectRatio_ = "";
        this.aiTags_ = "";
        this.originId_ = "";
        this.isOverThreshold_ = false;
        this.bitField0_ = i16 & (-3) & (-5) & (-9) & (-17) & (-33);
        this.videoClassAudioLabels_ = l6.emptyIntList();
        this.bitField0_ &= -65;
        this.imageClassLabels_ = l6.emptyIntList();
        this.bitField0_ &= -129;
        this.imageClassExceeds_ = l6.emptyIntList();
        this.bitField0_ &= -257;
        this.videoClassVisualLabels_ = l6.emptyIntList();
        this.bitField0_ &= -513;
        this.videoClassVisualExceeds_ = l6.emptyIntList();
        int i17 = this.bitField0_ & (-1025);
        this.assetIdentifier_ = "";
        this.assetFilePath_ = "";
        this.bitField0_ = i17 & (-2049) & (-4097);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d m329clone() {
        return (d) super.m329clone();
    }

    private d(r5 r5Var) {
        super(r5Var);
        this.mediaType_ = 1;
        this.aspectRatio_ = "";
        this.aiTags_ = "";
        this.originId_ = "";
        this.videoClassAudioLabels_ = l6.emptyIntList();
        this.imageClassLabels_ = l6.emptyIntList();
        this.imageClassExceeds_ = l6.emptyIntList();
        this.videoClassVisualLabels_ = l6.emptyIntList();
        this.videoClassVisualExceeds_ = l6.emptyIntList();
        this.assetIdentifier_ = "";
        this.assetFilePath_ = "";
        maybeForceBuilderInitialization();
    }
}
