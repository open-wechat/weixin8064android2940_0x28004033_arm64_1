package rf;

import com.google.protobuf.e9;
import com.google.protobuf.j6;
import com.google.protobuf.k6;
import com.google.protobuf.l6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.sa;
import com.google.protobuf.t4;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class x extends l6 implements r8 {
    public static final int BGM_CLIP_FIELD_NUMBER = 3;
    public static final int COORDINATING_DESC_FIELD_NUMBER = 1;
    public static final int LYRIC_OVERLAY_DESC_FIELD_NUMBER = 4;
    public static final int MAIN_CLIPS_FIELD_NUMBER = 2;
    public static final int STICKER_OVERLAY_DESCS_FIELD_NUMBER = 5;
    public static final int TEXT_OVERLAY_DESCS_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private j bgmClip_;
    private h0 coordinatingDesc_;
    private b1 lyricOverlayDesc_;
    private List<p> mainClips_;
    private byte memoizedIsInitialized;
    private List<k1> stickerOverlayDescs_;
    private List<o1> textOverlayDescs_;
    private static final x DEFAULT_INSTANCE = new x();
    private static final e9 PARSER = new v();

    public static x getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final r3 getDescriptor() {
        return q2.O;
    }

    public static w newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static x parseDelimitedFrom(InputStream inputStream) {
        return (x) l6.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static x parseFrom(ByteBuffer byteBuffer) {
        return (x) PARSER.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return super.equals(obj);
        }
        x xVar = (x) obj;
        if (hasCoordinatingDesc() != xVar.hasCoordinatingDesc()) {
            return false;
        }
        if ((hasCoordinatingDesc() && !getCoordinatingDesc().equals(xVar.getCoordinatingDesc())) || !getMainClipsList().equals(xVar.getMainClipsList()) || hasBgmClip() != xVar.hasBgmClip()) {
            return false;
        }
        if ((!hasBgmClip() || getBgmClip().equals(xVar.getBgmClip())) && hasLyricOverlayDesc() == xVar.hasLyricOverlayDesc()) {
            return (!hasLyricOverlayDesc() || getLyricOverlayDesc().equals(xVar.getLyricOverlayDesc())) && getStickerOverlayDescsList().equals(xVar.getStickerOverlayDescsList()) && getTextOverlayDescsList().equals(xVar.getTextOverlayDescsList()) && this.unknownFields.equals(xVar.unknownFields);
        }
        return false;
    }

    public j getBgmClip() {
        j jVar = this.bgmClip_;
        return jVar == null ? j.getDefaultInstance() : jVar;
    }

    public k getBgmClipOrBuilder() {
        return getBgmClip();
    }

    public h0 getCoordinatingDesc() {
        h0 h0Var = this.coordinatingDesc_;
        return h0Var == null ? h0.getDefaultInstance() : h0Var;
    }

    public i0 getCoordinatingDescOrBuilder() {
        return getCoordinatingDesc();
    }

    public b1 getLyricOverlayDesc() {
        b1 b1Var = this.lyricOverlayDesc_;
        return b1Var == null ? b1.getDefaultInstance() : b1Var;
    }

    public c1 getLyricOverlayDescOrBuilder() {
        return getLyricOverlayDesc();
    }

    public p getMainClips(int i16) {
        return this.mainClips_.get(i16);
    }

    public int getMainClipsCount() {
        return this.mainClips_.size();
    }

    public List<p> getMainClipsList() {
        return this.mainClips_;
    }

    public q getMainClipsOrBuilder(int i16) {
        return this.mainClips_.get(i16);
    }

    public List<? extends q> getMainClipsOrBuilderList() {
        return this.mainClips_;
    }

    public e9 getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = this.coordinatingDesc_ != null ? com.google.protobuf.k0.n(1, getCoordinatingDesc()) + 0 : 0;
        for (int i17 = 0; i17 < this.mainClips_.size(); i17++) {
            iN += com.google.protobuf.k0.n(2, this.mainClips_.get(i17));
        }
        if (this.bgmClip_ != null) {
            iN += com.google.protobuf.k0.n(3, getBgmClip());
        }
        if (this.lyricOverlayDesc_ != null) {
            iN += com.google.protobuf.k0.n(4, getLyricOverlayDesc());
        }
        for (int i18 = 0; i18 < this.stickerOverlayDescs_.size(); i18++) {
            iN += com.google.protobuf.k0.n(5, this.stickerOverlayDescs_.get(i18));
        }
        for (int i19 = 0; i19 < this.textOverlayDescs_.size(); i19++) {
            iN += com.google.protobuf.k0.n(6, this.textOverlayDescs_.get(i19));
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public k1 getStickerOverlayDescs(int i16) {
        return this.stickerOverlayDescs_.get(i16);
    }

    public int getStickerOverlayDescsCount() {
        return this.stickerOverlayDescs_.size();
    }

    public List<k1> getStickerOverlayDescsList() {
        return this.stickerOverlayDescs_;
    }

    public l1 getStickerOverlayDescsOrBuilder(int i16) {
        return this.stickerOverlayDescs_.get(i16);
    }

    public List<? extends l1> getStickerOverlayDescsOrBuilderList() {
        return this.stickerOverlayDescs_;
    }

    public o1 getTextOverlayDescs(int i16) {
        return this.textOverlayDescs_.get(i16);
    }

    public int getTextOverlayDescsCount() {
        return this.textOverlayDescs_.size();
    }

    public List<o1> getTextOverlayDescsList() {
        return this.textOverlayDescs_;
    }

    public p1 getTextOverlayDescsOrBuilder(int i16) {
        return this.textOverlayDescs_.get(i16);
    }

    public List<? extends p1> getTextOverlayDescsOrBuilderList() {
        return this.textOverlayDescs_;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasBgmClip() {
        return this.bgmClip_ != null;
    }

    public boolean hasCoordinatingDesc() {
        return this.coordinatingDesc_ != null;
    }

    public boolean hasLyricOverlayDesc() {
        return this.lyricOverlayDesc_ != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasCoordinatingDesc()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getCoordinatingDesc().hashCode();
        }
        if (getMainClipsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getMainClipsList().hashCode();
        }
        if (hasBgmClip()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getBgmClip().hashCode();
        }
        if (hasLyricOverlayDesc()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getLyricOverlayDesc().hashCode();
        }
        if (getStickerOverlayDescsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + getStickerOverlayDescsList().hashCode();
        }
        if (getTextOverlayDescsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + getTextOverlayDescsList().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.P;
        j6Var.c(x.class, w.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.memoizedIsInitialized;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new x();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.coordinatingDesc_ != null) {
            k0Var.J(1, getCoordinatingDesc());
        }
        for (int i16 = 0; i16 < this.mainClips_.size(); i16++) {
            k0Var.J(2, this.mainClips_.get(i16));
        }
        if (this.bgmClip_ != null) {
            k0Var.J(3, getBgmClip());
        }
        if (this.lyricOverlayDesc_ != null) {
            k0Var.J(4, getLyricOverlayDesc());
        }
        for (int i17 = 0; i17 < this.stickerOverlayDescs_.size(); i17++) {
            k0Var.J(5, this.stickerOverlayDescs_.get(i17));
        }
        for (int i18 = 0; i18 < this.textOverlayDescs_.size(); i18++) {
            k0Var.J(6, this.textOverlayDescs_.get(i18));
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static w newBuilder(x xVar) {
        w builder = DEFAULT_INSTANCE.toBuilder();
        builder.h(xVar);
        return builder;
    }

    public static x parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (x) PARSER.parseFrom(byteBuffer, t4Var);
    }

    private x(q5 q5Var) {
        super(q5Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static x parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (x) l6.parseDelimitedWithIOException(PARSER, inputStream, t4Var);
    }

    public static x parseFrom(com.google.protobuf.y yVar) {
        return (x) PARSER.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public x getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public w toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new w(null);
        }
        w wVar = new w(null);
        wVar.h(this);
        return wVar;
    }

    public static x parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (x) PARSER.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public w newBuilderForType() {
        return newBuilder();
    }

    private x() {
        this.memoizedIsInitialized = (byte) -1;
        this.mainClips_ = Collections.emptyList();
        this.stickerOverlayDescs_ = Collections.emptyList();
        this.textOverlayDescs_ = Collections.emptyList();
    }

    public static x parseFrom(byte[] bArr) {
        return (x) PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.l6
    public w newBuilderForType(r5 r5Var) {
        return new w(r5Var, null);
    }

    public static x parseFrom(byte[] bArr, t4 t4Var) {
        return (x) PARSER.parseFrom(bArr, t4Var);
    }

    public static x parseFrom(InputStream inputStream) {
        return (x) l6.parseWithIOException(PARSER, inputStream);
    }

    public static x parseFrom(InputStream inputStream, t4 t4Var) {
        return (x) l6.parseWithIOException(PARSER, inputStream, t4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    private x(com.google.protobuf.d0 d0Var, t4 t4Var) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        char c16 = 0;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                h0 h0Var = this.coordinatingDesc_;
                                g0 builder = h0Var != null ? h0Var.toBuilder() : null;
                                h0 h0Var2 = (h0) d0Var.v(h0.parser(), t4Var);
                                this.coordinatingDesc_ = h0Var2;
                                if (builder != null) {
                                    builder.e(h0Var2);
                                    this.coordinatingDesc_ = builder.buildPartial();
                                }
                            } else if (iF == 18) {
                                int i16 = (c16 == true ? 1 : 0) & 1;
                                c16 = c16;
                                if (i16 == 0) {
                                    this.mainClips_ = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | 1;
                                }
                                this.mainClips_.add((p) d0Var.v(p.parser(), t4Var));
                            } else if (iF == 26) {
                                j jVar = this.bgmClip_;
                                i builder2 = jVar != null ? jVar.toBuilder() : null;
                                j jVar2 = (j) d0Var.v(j.parser(), t4Var);
                                this.bgmClip_ = jVar2;
                                if (builder2 != null) {
                                    builder2.e(jVar2);
                                    this.bgmClip_ = builder2.buildPartial();
                                }
                            } else if (iF == 34) {
                                b1 b1Var = this.lyricOverlayDesc_;
                                a1 builder3 = b1Var != null ? b1Var.toBuilder() : null;
                                b1 b1Var2 = (b1) d0Var.v(b1.parser(), t4Var);
                                this.lyricOverlayDesc_ = b1Var2;
                                if (builder3 != null) {
                                    builder3.f(b1Var2);
                                    this.lyricOverlayDesc_ = builder3.buildPartial();
                                }
                            } else if (iF == 42) {
                                int i17 = (c16 == true ? 1 : 0) & 2;
                                c16 = c16;
                                if (i17 == 0) {
                                    this.stickerOverlayDescs_ = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | 2;
                                }
                                this.stickerOverlayDescs_.add((k1) d0Var.v(k1.parser(), t4Var));
                            } else if (iF != 50) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                int i18 = (c16 == true ? 1 : 0) & 4;
                                c16 = c16;
                                if (i18 == 0) {
                                    this.textOverlayDescs_ = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | 4;
                                }
                                this.textOverlayDescs_.add((o1) d0Var.v(o1.parser(), t4Var));
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = this;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = this;
                    throw e17;
                }
            } finally {
                if (((c16 == true ? 1 : 0) & 1) != 0) {
                    this.mainClips_ = Collections.unmodifiableList(this.mainClips_);
                }
                if (((c16 == true ? 1 : 0) & 2) != 0) {
                    this.stickerOverlayDescs_ = Collections.unmodifiableList(this.stickerOverlayDescs_);
                }
                if (((c16 == true ? 1 : 0) & 4) != 0) {
                    this.textOverlayDescs_ = Collections.unmodifiableList(this.textOverlayDescs_);
                }
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static x parseFrom(com.google.protobuf.d0 d0Var) {
        return (x) l6.parseWithIOException(PARSER, d0Var);
    }

    public static x parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (x) l6.parseWithIOException(PARSER, d0Var, t4Var);
    }
}
