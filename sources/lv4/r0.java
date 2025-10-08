package lv4;

import com.google.protobuf.d4;
import com.google.protobuf.j6;
import com.google.protobuf.r3;
import com.google.protobuf.v5;
import com.google.protobuf.x5;

/* loaded from: classes14.dex */
public abstract class r0 {
    public static final r3 A;
    public static final j6 B;

    /* renamed from: a */
    public static final r3 f301043a;

    /* renamed from: b */
    public static final j6 f301044b;

    /* renamed from: c */
    public static final r3 f301045c;

    /* renamed from: d */
    public static final j6 f301046d;

    /* renamed from: e */
    public static final r3 f301047e;

    /* renamed from: f */
    public static final j6 f301048f;

    /* renamed from: g */
    public static final r3 f301049g;

    /* renamed from: h */
    public static final j6 f301050h;

    /* renamed from: i */
    public static final r3 f301051i;

    /* renamed from: j */
    public static final j6 f301052j;

    /* renamed from: k */
    public static final r3 f301053k;

    /* renamed from: l */
    public static final j6 f301054l;

    /* renamed from: m */
    public static final r3 f301055m;

    /* renamed from: n */
    public static final j6 f301056n;

    /* renamed from: o */
    public static final r3 f301057o;

    /* renamed from: p */
    public static final j6 f301058p;

    /* renamed from: q */
    public static final r3 f301059q;

    /* renamed from: r */
    public static final j6 f301060r;

    /* renamed from: s */
    public static final r3 f301061s;

    /* renamed from: t */
    public static final j6 f301062t;

    /* renamed from: u */
    public static final r3 f301063u;

    /* renamed from: v */
    public static final j6 f301064v;

    /* renamed from: w */
    public static final r3 f301065w;

    /* renamed from: x */
    public static final j6 f301066x;

    /* renamed from: y */
    public static final r3 f301067y;

    /* renamed from: z */
    public static final j6 f301068z;

    static {
        d4 d4VarN = d4.n(new String[]{"\n\u0017video_composition.proto\"\u001d\n\u000bMatrixProto\u0012\u000e\n\u0006values\u0018\u0001 \u0003(\u0002\"E\n\tRectProto\u0012\f\n\u0004left\u0018\u0001 \u0001(\u0005\u0012\u000b\n\u0003top\u0018\u0002 \u0001(\u0005\u0012\r\n\u0005right\u0018\u0003 \u0001(\u0005\u0012\u000e\n\u0006bottom\u0018\u0004 \u0001(\u0005\")\n\u0007PbPoint\u0012\u000e\n\u0006pointX\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006pointY\u0018\u0002 \u0001(\u0005\"\u0099\u0001\n\u000fRotateRectProto\u0012\u001e\n\fpointLeftTop\u0018\u0001 \u0001(\u000b2\b.PbPoint\u0012\u001f\n\rpointRightTop\u0018\u0002 \u0001(\u000b2\b.PbPoint\u0012!\n\u000fpointLeftBottom\u0018\u0003 \u0001(\u000b2\b.PbPoint\u0012\"\n\u0010pointRightBottom\u0018\u0004 \u0001(\u000b2\b.PbPoint\"N\n\rCropInfoProto\u0012\u001c\n\bcropRect\u0018\u0001 \u0001(\u000b2\n.RectProto\u0012\u001f\n\u000bdisplayRect\u0018\u0002 \u0001(\u000b2\n.RectProto\"G\n\u0013TransitionInfoProto\u0012\f\n\u0004path\u0018\u0001 \u0001(\t\u0012\u0010\n\beffectId\u0018\u0002 \u0001(\u0003\u0012\u0010\n\bduration\u0018\u0003 \u0001(\u0003\"K\n\u0012TrackAnimationInfo\u0012#\n\u0004type\u0018\u0001 \u0001(\u000e2\u0015.PBTrackAnimationType\u0012\u0010\n\bprogress\u0018\u0002 \u0001(\u0002\"\u00d0\u0003\n\u000eTrackInfoProto\u0012\n\n\u0002id\u0018\u0001 \u0001(\u0004\u0012\f\n\u0004path\u0018\u0002 \u0001(\t\u0012\u001a\n\u0004type\u0018\u0003 \u0001(\u000e2\f.PBTrackType\u0012\u0013\n\u000bstartTimeMs\u0018\u0004 \u0001(\u0003\u0012\u0011\n\tendTimeMs\u0018\u0005 \u0001(\u0003\u0012\u0018\n\u0010trackStartTimeMs\u0018\u0006 \u0001(\u0003\u0012\u0016\n\u000etrackEndTimeMs\u0018\u0007 \u0001(\u0003\u0012\u0016\n\u000esourceDuration\u0018\b \u0001(\u0003\u0012\u0013\n\u000bsourceWidth\u0018\t \u0001(\u0005\u0012\u0014\n\fsourceHeight\u0018\n \u0001(\u0005\u0012\u0013\n\u000bsourceScale\u0018\u000b \u0001(\u0002\u0012\u000e\n\u0006volume\u0018\f \u0001(\u0002\u0012\u000e\n\u0006rotate\u0018\r \u0001(\u0005\u0012\u0010\n\bplayRate\u0018\u000e \u0001(\u0002\u0012 \n\bcropInfo\u0018\u000f \u0001(\u000b2\u000e.CropInfoProto\u0012,\n\u000etransitionInfo\u0018\u0010 \u0001(\u000b2\u0014.TransitionInfoProto\u0012(\n\u000bcontentCrop\u0018\u0011 \u0001(\u000e2\u0013.PBVideoContentCrop\u0012*\n\ranimationInfo\u0018\u0012 \u0001(\u000b2\u0013.TrackAnimationInfo\"|\n\u0015EffectLayoutInfoProto\u0012\u0010\n\beffectId\u0018\u0001 \u0001(\u0003\u0012%\n\u000bdrawingRect\u0018\u0002 \u0001(\u000b2\u0010.RotateRectProto\u0012*\n\ranimationInfo\u0018\u0003 \u0001(\u000b2\u0013.TrackAnimationInfo\"\u00db\u0002\n\u0017CompositionOutputConfig\u0012\u0012\n\noutputPath\u0018\u0001 \u0001(\t\u0012\u0013\n\u000boriginWidth\u0018\u0004 \u0001(\u0005\u0012\u0014\n\foriginHeight\u0018\u0005 \u0001(\u0005\u0012\u001e\n\noriginRect\u0018\u0006 \u0001(\u000b2\n.RectProto\u0012\u0013\n\u000boutputScale\u0018\u0007 \u0001(\u0002\u0012\u0013\n\u000btargetWidth\u0018\b \u0001(\u0005\u0012\u0014\n\ftargetHeight\u0018\t \u0001(\u0005\u0012\u0014\n\fvideoBitrate\u0018\n \u0001(\u0005\u0012\u000b\n\u0003fps\u0018\u000b \u0001(\u0005\u0012\u000e\n\u0006iFrame\u0018\f \u0001(\u0005\u0012\u0014\n\faudioBitrate\u0018\r \u0001(\u0005\u0012\u0017\n\u000faudioSampleRate\u0018\u000e \u0001(\u0005\u0012\u0019\n\u0011audioChannelCount\u0018\u000f \u0001(\u0005\u0012\u0011\n\tabaParams\u0018\u0010 \u0003(\u0005\u0012\u0011\n\tabaSwitch\u0018\u0011 \u0001(\u0005\"1\n\u0011SKBuiltinBuffer_t\u0012\f\n\u0004iLen\u0018\u0001 \u0001(\r\u0012\u000e\n\u0006Buffer\u0018\u0002 \u0001(\f\"F\n\fBaseItemData\u0012\u0010\n\bdataType\u0018\u0001 \u0001(\r\u0012$\n\bitemData\u0018\u0002 \u0001(\u000b2\u0012.SKBuiltinBuffer_t\"\u008f\u0001\n\u0013CompositionEditInfo\u0012\u001f\n\u000bdrawingRect\u0018\u0001 \u0001(\u000b2\n.RectProto\u0012#\n\fbaseItemData\u0018\u0002 \u0003(\u000b2\r.BaseItemData\u0012\u0013\n\u000brecordVideo\u0018\u0003 \u0001(\b\u0012\u001d\n\tvalidRect\u0018\u0004 \u0001(\u000b2\n.RectProto\":\n\u000eMagicInfoProto\u0012\f\n\u0004path\u0018\u0001 \u0001(\t\u0012\r\n\u0005start\u0018\u0002 \u0001(\u0003\u0012\u000b\n\u0003end\u0018\u0003 \u0001(\u0003\"t\n\u0016VideoTemplateInfoProto\u0012\u0014\n\ftemplatePath\u0018\u0001 \u0001(\t\u0012\u0011\n\tmusicPath\u0018\u0002 \u0001(\t\u0012\u0010\n\bduration\u0018\u0003 \u0001(\u0003\u0012\u001f\n\u0017trackCropToTemplateSize\u0018\u0004 \u0001(\b\"L\n\u0019CompositionTrackLabelInfo\u0012\f\n\u0004path\u0018\u0001 \u0001(\t\u0012\r\n\u0005label\u0018\u0002 \u0001(\u0005\u0012\u0012\n\nverifyCost\u0018\u0003 \u0001(\u0003\"\u008c\u0003\n\u000fCompositionInfo\u0012\u001f\n\u0006tracks\u0018\u0001 \u0003(\u000b2\u000f.TrackInfoProto\u0012\u0013\n\u000bplayStartMs\u0018\u0002 \u0001(\u0003\u0012\u0011\n\tplayEndMs\u0018\u0003 \u0001(\u0003\u0012\u0019\n\u0011enableOriginAudio\u0018\u0004 \u0001(\b\u0012&\n\beditData\u0018\u0005 \u0001(\u000b2\u0014.CompositionEditInfo\u0012&\n\rmagicInfoList\u0018\u0006 \u0003(\u000b2\u000f.MagicInfoProto\u0012.\n\rvideoTemplate\u0018\u0007 \u0001(\u000b2\u0017.VideoTemplateInfoProto\u0012\u001e\n\u0016enableVideoEnhancement\u0018\b \u0001(\b\u00126\n\u0012trackLabelInfoList\u0018\t \u0003(\u000b2\u001a.CompositionTrackLabelInfo\u0012\u001e\n\ncanvasRect\u0018\n \u0001(\u000b2\n.RectProto\u0012\u001d\n\tvalidRect\u0018\u000b \u0001(\u000b2\n.RectProto\"\u00e5\u0002\n\u0014TimelineEditorConfig\u0012\u0015\n\rtrackMaxScale\u0018\u0001 \u0001(\u0002\u0012\u0019\n\u0011dragVerticalTrack\u0018\u0002 \u0001(\b\u0012\u001b\n\u0013dragHorizontalTrack\u0018\u0003 \u0001(\b\u0012,\n\u0010trackOutsideType\u0018\u0004 \u0001(\u000e2\u0012.EditorOutSideType\u0012-\n\u0011editorOutsideType\u0018\u0005 \u0001(\u000e2\u0012.EditorOutSideType\u0012\u0016\n\u000eeditorMinScale\u0018\u0006 \u0001(\u0002\u0012\u0016\n\u000eeditorMaxScale\u0018\u0007 \u0001(\u0002\u0012\u001b\n\u0013editorDefaultPointX\u0018\b \u0001(\u0005\u0012\u001b\n\u0013editorDefaultPointY\u0018\t \u0001(\u0005\u0012\u0019\n\u0011enableOriginAudio\u0018\n \u0001(\b\u0012\u001c\n\u0014defaultImageDuration\u0018\u000b \u0001(\u0003\"Q\n\u0013TimelineTouchResult\u0012\u0015\n\rtouchEffectId\u0018\u0001 \u0001(\u0004\u0012#\n\ntouchTrack\u0018\u0002 \u0001(\u000b2\u000f.TrackInfoProto*B\n\u0012PBVideoContentCrop\u0012\n\n\u0006Custom\u0010\u0000\u0012\u000e\n\nCenterCrop\u0010\u0001\u0012\u0010\n\fCenterInside\u0010\u0002*?\n\u000bPBTrackType\u0012\u000f\n\u000bUnknownType\u0010\u0000\u0012\t\n\u0005Video\u0010\u0001\u0012\t\n\u0005Audio\u0010\u0002\u0012\t\n\u0005Image\u0010\u0003*i\n\u0014PBTrackAnimationType\u0012\u0011\n\rNoneAnimation\u0010\u0000\u0012\u0012\n\u000eAnimationStart\u0010\u0001\u0012\u0015\n\u0011AnimationProgress\u0010\u0002\u0012\u0013\n\u000fAnimationFinish\u0010\u0003*G\n\u0011EditorOutSideType\u0012\r\n\tPbDefault\u0010\u0000\u0012\u0013\n\u000fPbForbidOutside\u0010\u0001\u0012\u000e\n\nPbJumpBack\u0010\u0002B(\n$com.tencent.mm.timelineedit.model.pbP\u0001b\u0006proto3"}, new d4[0]);
        r3 r3Var = (r3) d4VarN.l().get(0);
        v5[] v5VarArr = new v5[r3Var.n().size()];
        x5[] x5VarArr = new x5[r3Var.p().size()];
        r3 r3Var2 = (r3) d4VarN.l().get(1);
        f301043a = r3Var2;
        f301044b = new j6(r3Var2, new String[]{"Left", "Top", "Right", "Bottom"});
        r3 r3Var3 = (r3) d4VarN.l().get(2);
        v5[] v5VarArr2 = new v5[r3Var3.n().size()];
        x5[] x5VarArr2 = new x5[r3Var3.p().size()];
        r3 r3Var4 = (r3) d4VarN.l().get(3);
        v5[] v5VarArr3 = new v5[r3Var4.n().size()];
        x5[] x5VarArr3 = new x5[r3Var4.p().size()];
        r3 r3Var5 = (r3) d4VarN.l().get(4);
        f301045c = r3Var5;
        f301046d = new j6(r3Var5, new String[]{"CropRect", "DisplayRect"});
        r3 r3Var6 = (r3) d4VarN.l().get(5);
        f301047e = r3Var6;
        f301048f = new j6(r3Var6, new String[]{"Path", "EffectId", "Duration"});
        r3 r3Var7 = (r3) d4VarN.l().get(6);
        f301049g = r3Var7;
        f301050h = new j6(r3Var7, new String[]{"Type", "Progress"});
        r3 r3Var8 = (r3) d4VarN.l().get(7);
        f301051i = r3Var8;
        f301052j = new j6(r3Var8, new String[]{"Id", "Path", "Type", "StartTimeMs", "EndTimeMs", "TrackStartTimeMs", "TrackEndTimeMs", "SourceDuration", "SourceWidth", "SourceHeight", "SourceScale", "Volume", "Rotate", "PlayRate", "CropInfo", "TransitionInfo", "ContentCrop", "AnimationInfo"});
        r3 r3Var9 = (r3) d4VarN.l().get(8);
        v5[] v5VarArr4 = new v5[r3Var9.n().size()];
        x5[] x5VarArr4 = new x5[r3Var9.p().size()];
        r3 r3Var10 = (r3) d4VarN.l().get(9);
        v5[] v5VarArr5 = new v5[r3Var10.n().size()];
        x5[] x5VarArr5 = new x5[r3Var10.p().size()];
        r3 r3Var11 = (r3) d4VarN.l().get(10);
        f301053k = r3Var11;
        f301054l = new j6(r3Var11, new String[]{"ILen", "Buffer"});
        r3 r3Var12 = (r3) d4VarN.l().get(11);
        f301055m = r3Var12;
        f301056n = new j6(r3Var12, new String[]{"DataType", "ItemData"});
        r3 r3Var13 = (r3) d4VarN.l().get(12);
        f301057o = r3Var13;
        f301058p = new j6(r3Var13, new String[]{"DrawingRect", "BaseItemData", "RecordVideo", "ValidRect"});
        r3 r3Var14 = (r3) d4VarN.l().get(13);
        f301059q = r3Var14;
        f301060r = new j6(r3Var14, new String[]{"Path", "Start", "End"});
        r3 r3Var15 = (r3) d4VarN.l().get(14);
        f301061s = r3Var15;
        f301062t = new j6(r3Var15, new String[]{"TemplatePath", "MusicPath", "Duration", "TrackCropToTemplateSize"});
        r3 r3Var16 = (r3) d4VarN.l().get(15);
        f301063u = r3Var16;
        f301064v = new j6(r3Var16, new String[]{"Path", "Label", "VerifyCost"});
        r3 r3Var17 = (r3) d4VarN.l().get(16);
        f301065w = r3Var17;
        f301066x = new j6(r3Var17, new String[]{"Tracks", "PlayStartMs", "PlayEndMs", "EnableOriginAudio", "EditData", "MagicInfoList", "VideoTemplate", "EnableVideoEnhancement", "TrackLabelInfoList", "CanvasRect", "ValidRect"});
        r3 r3Var18 = (r3) d4VarN.l().get(17);
        f301067y = r3Var18;
        f301068z = new j6(r3Var18, new String[]{"TrackMaxScale", "DragVerticalTrack", "DragHorizontalTrack", "TrackOutsideType", "EditorOutsideType", "EditorMinScale", "EditorMaxScale", "EditorDefaultPointX", "EditorDefaultPointY", "EnableOriginAudio", "DefaultImageDuration"});
        r3 r3Var19 = (r3) d4VarN.l().get(18);
        A = r3Var19;
        B = new j6(r3Var19, new String[]{"TouchEffectId", "TouchTrack"});
    }
}
