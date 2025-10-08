package pf;

import com.google.protobuf.e9;
import com.google.protobuf.j6;
import com.google.protobuf.k6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.m6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.t4;
import com.google.protobuf.t6;
import com.google.protobuf.wa;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes14.dex */
public final class e extends l6 implements f {
    public static final int AI_TAGS_FIELD_NUMBER = 4;
    public static final int ASPECT_RATIO_FIELD_NUMBER = 3;
    public static final int ASSET_FILE_PATH_FIELD_NUMBER = 13;
    public static final int ASSET_IDENTIFIER_FIELD_NUMBER = 12;
    public static final int DURATION_MS_FIELD_NUMBER = 2;
    public static final int IMAGE_CLASS_EXCEEDS_FIELD_NUMBER = 9;
    public static final int IMAGE_CLASS_LABELS_FIELD_NUMBER = 8;
    public static final int IS_OVER_THRESHOLD_FIELD_NUMBER = 6;
    public static final int MEDIA_TYPE_FIELD_NUMBER = 1;
    public static final int ORIGIN_ID_FIELD_NUMBER = 5;
    public static final int VIDEO_CLASS_AUDIO_LABELS_FIELD_NUMBER = 7;
    public static final int VIDEO_CLASS_VISUAL_EXCEEDS_FIELD_NUMBER = 11;
    public static final int VIDEO_CLASS_VISUAL_LABELS_FIELD_NUMBER = 10;
    private static final long serialVersionUID = 0;
    private volatile Object aiTags_;
    private volatile Object aspectRatio_;
    private volatile Object assetFilePath_;
    private volatile Object assetIdentifier_;
    private int bitField0_;
    private long durationMs_;
    private t6 imageClassExceeds_;
    private t6 imageClassLabels_;
    private boolean isOverThreshold_;
    private int mediaType_;
    private volatile Object originId_;
    private t6 videoClassAudioLabels_;
    private t6 videoClassVisualExceeds_;
    private t6 videoClassVisualLabels_;
    private static final e DEFAULT_INSTANCE = new e();

    @Deprecated
    public static final e9 PARSER = new c();

    public /* synthetic */ e(q5 q5Var, b bVar) {
        this(q5Var);
    }

    public static e getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return y0.f326844c;
    }

    public static d newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static e parseDelimitedFrom(InputStream inputStream) {
        return (e) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static e parseFrom(ByteBuffer byteBuffer) {
        return (e) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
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
        return this.imageClassExceeds_;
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
        return this.imageClassLabels_;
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

    public e9 getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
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
        return this.videoClassAudioLabels_;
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
        return this.videoClassVisualExceeds_;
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
        return this.videoClassVisualLabels_;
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
        return (this.bitField0_ & 128) != 0;
    }

    @Override // pf.f
    public boolean hasAssetIdentifier() {
        return (this.bitField0_ & 64) != 0;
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

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326845d;
        j6Var.c(e.class, d.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    e(q5 q5Var) {
        super(q5Var);
    }

    public static d newBuilder(e eVar) {
        return (d) DEFAULT_INSTANCE.toBuilder().mergeFrom((k8) eVar);
    }

    public static e parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (e) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private e() {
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
    }

    public static e parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (e) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static e parseFrom(com.google.protobuf.y yVar) {
        return (e) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public e getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public d toBuilder() {
        return this == DEFAULT_INSTANCE ? new d() : (d) new d().mergeFrom((k8) this);
    }

    public static e parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (e) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public d newBuilderForType() {
        return newBuilder();
    }

    public static e parseFrom(byte[] bArr) {
        return (e) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public d newBuilderForType(r5 r5Var) {
        return new d(r5Var);
    }

    public static e parseFrom(byte[] bArr, t4 t4Var) {
        return (e) PARSER.parseFrom(bArr, t4Var);
    }

    public static e parseFrom(InputStream inputStream) {
        return (e) l6.parseWithIOException(PARSER, inputStream);
    }

    public static e parseFrom(InputStream inputStream, t4 t4Var) {
        return (e) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    public static e parseFrom(com.google.protobuf.d0 d0Var) {
        return (e) l6.parseWithIOException(PARSER, d0Var);
    }

    public static e parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (e) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
