package rf;

import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.d4;
import com.google.protobuf.j6;
import com.google.protobuf.r3;
import com.tencent.tav.asset.Asset;

/* loaded from: classes14.dex */
public abstract class q2 {
    public static final r3 A;
    public static final j6 B;
    public static final r3 C;
    public static final j6 D;
    public static final r3 E;
    public static final j6 F;
    public static final r3 G;
    public static final j6 H;
    public static final r3 I;

    /* renamed from: J */
    public static final j6 f344800J;
    public static final r3 K;
    public static final j6 L;
    public static final r3 M;
    public static final j6 N;
    public static final r3 O;
    public static final j6 P;

    /* renamed from: a */
    public static final r3 f344801a;

    /* renamed from: b */
    public static final j6 f344802b;

    /* renamed from: c */
    public static final r3 f344803c;

    /* renamed from: d */
    public static final j6 f344804d;

    /* renamed from: e */
    public static final r3 f344805e;

    /* renamed from: f */
    public static final j6 f344806f;

    /* renamed from: g */
    public static final r3 f344807g;

    /* renamed from: h */
    public static final j6 f344808h;

    /* renamed from: i */
    public static final r3 f344809i;

    /* renamed from: j */
    public static final j6 f344810j;

    /* renamed from: k */
    public static final r3 f344811k;

    /* renamed from: l */
    public static final j6 f344812l;

    /* renamed from: m */
    public static final r3 f344813m;

    /* renamed from: n */
    public static final j6 f344814n;

    /* renamed from: o */
    public static final r3 f344815o;

    /* renamed from: p */
    public static final j6 f344816p;

    /* renamed from: q */
    public static final r3 f344817q;

    /* renamed from: r */
    public static final j6 f344818r;

    /* renamed from: s */
    public static final r3 f344819s;

    /* renamed from: t */
    public static final j6 f344820t;

    /* renamed from: u */
    public static final r3 f344821u;

    /* renamed from: v */
    public static final j6 f344822v;

    /* renamed from: w */
    public static final r3 f344823w;

    /* renamed from: x */
    public static final j6 f344824x;

    /* renamed from: y */
    public static final r3 f344825y;

    /* renamed from: z */
    public static final j6 f344826z;

    static {
        d4 d4VarN = d4.n(new String[]{"\n\u0014MJComposingS12.proto\u0012\u000eMJComposingS12\"\u001c\n\u0004Vec2\u0012\t\n\u0001x\u0018\u0001 \u0001(\u0002\u0012\t\n\u0001y\u0018\u0002 \u0001(\u0002\"2\n\u0004Vec4\u0012\t\n\u0001x\u0018\u0001 \u0001(\u0002\u0012\t\n\u0001y\u0018\u0002 \u0001(\u0002\u0012\t\n\u0001z\u0018\u0003 \u0001(\u0002\u0012\t\n\u0001w\u0018\u0004 \u0001(\u0002\"Q\n\u0005Rect2\u0012$\n\u0006origin\u0018\u0001 \u0001(\u000b2\u0014.MJComposingS12.Vec2\u0012\"\n\u0004size\u0018\u0002 \u0001(\u000b2\u0014.MJComposingS12.Vec2\"+\n\u0005Color\u0012\"\n\u0004rgba\u0018\u0001 \u0001(\u000b2\u0014.MJComposingS12.Vec4\"L\n\u0004Time\u0012&\n\u0004type\u0018\u0001 \u0001(\u000e2\u0018.MJComposingS12.TimeType\u0012\r\n\u0005value\u0018\u0002 \u0001(\u0003\u0012\r\n\u0005scale\u0018\u0003 \u0001(\u0005\"]\n\tTimeRange\u0012(\n\nstart_time\u0018\u0001 \u0001(\u000b2\u0014.MJComposingS12.Time\u0012&\n\bduration\u0018\u0002 \u0001(\u000b2\u0014.MJComposingS12.Time\"I\n\u0005Asset\u0012\u0013\n\tfile_path\u0018\u0002 \u0001(\tH\u0000\u0012\u001d\n\u0013ph_local_identifier\u0018\u0003 \u0001(\tH\u0000B\f\n\nidentifier\"\u00ba\u0001\n\u0012ContentSpatialDesc\u00124\n\nscale_mode\u0018\u0001 \u0001(\u000e2 .MJComposingS12.ContentScaleMode\u0012:\n\rrotation_mode\u0018\u0002 \u0001(\u000e2#.MJComposingS12.ContentRotationMode\u00122\n\tflip_mode\u0018\u0003 \u0001(\u000e2\u001f.MJComposingS12.ContentFlipMode\"\u0087\u0001\n\u0010LayerSpatialDesc\u0012\r\n\u0005scale\u0018\u0001 \u0001(\u0002\u0012\u0010\n\brotation\u0018\u0002 \u0001(\u0002\u0012&\n\bposition\u0018\u0003 \u0001(\u000b2\u0014.MJComposingS12.Vec2\u0012*\n\fanchor_point\u0018\u0004 \u0001(\u000b2\u0014.MJComposingS12.Vec2\"\u00cd\u0001\n\tImageClip\u0012$\n\u0005asset\u0018\u0001 \u0001(\u000b2\u0015.MJComposingS12.Asset\u0012&\n\bduration\u0018\u0002 \u0001(\u000b2\u0014.MJComposingS12.Time\u0012@\n\u0014content_spatial_desc\u0018\u0003 \u0001(\u000b2\".MJComposingS12.ContentSpatialDesc\u00120\n\u0011content_crop_rect\u0018\u0004 \u0001(\u000b2\u0015.MJComposingS12.Rect2\"\u00d4\u0001\n\tVideoClip\u0012$\n\u0005asset\u0018\u0001 \u0001(\u000b2\u0015.MJComposingS12.Asset\u0012-\n\ntime_range\u0018\u0002 \u0001(\u000b2\u0019.MJComposingS12.TimeRange\u0012@\n\u0014content_spatial_desc\u0018\u0003 \u0001(\u000b2\".MJComposingS12.ContentSpatialDesc\u00120\n\u0011content_crop_rect\u0018\u0004 \u0001(\u000b2\u0015.MJComposingS12.Rect2\"\u0081\u0001\n\tAudioClip\u0012$\n\u0005asset\u0018\u0001 \u0001(\u000b2\u0015.MJComposingS12.Asset\u0012-\n\ntime_range\u0018\u0002 \u0001(\u000b2\u0019.MJComposingS12.TimeRange\u0012\u000e\n\u0006volume\u0018\u0003 \u0001(\u0002\u0012\u000f\n\u0007looping\u0018\u0004 \u0001(\b\"\u00a1\u0001\n\u0004Clip\u0012/\n\nimage_clip\u0018\u0001 \u0001(\u000b2\u0019.MJComposingS12.ImageClipH\u0000\u0012/\n\nvideo_clip\u0018\u0002 \u0001(\u000b2\u0019.MJComposingS12.VideoClipH\u0000\u0012/\n\naudio_clip\u0018\u0003 \u0001(\u000b2\u0019.MJComposingS12.AudioClipH\u0000B\u0006\n\u0004clip\"K\n\tLyricInfo\u0012-\n\ntime_range\u0018\u0001 \u0001(\u000b2\u0019.MJComposingS12.TimeRange\u0012\u000f\n\u0007content\u0018\u0002 \u0001(\t\"\u00ee\u0001\n\u0012StickerOverlayDesc\u00128\n\fdecoder_type\u0018\u0001 \u0001(\u000e2\".MJComposingS12.StickerDecoderType\u00128\n\u0010timing_fill_mode\u0018\u0002 \u0001(\u000e2\u001e.MJComposingS12.TimingFillMode\u0012\u0011\n\tfile_path\u0018\u0003 \u0001(\t\u0012<\n\u0012layer_spatial_desc\u0018\u0004 \u0001(\u000b2 .MJComposingS12.LayerSpatialDesc\u0012\u0013\n\u000blayer_index\u0018\u0005 \u0001(\u0005\"\u00a8\u0002\n\tTextStyle\u0012)\n\nfill_color\u0018\u0001 \u0001(\u000b2\u0015.MJComposingS12.Color\u0012+\n\fstroke_color\u0018\u0002 \u0001(\u000b2\u0015.MJComposingS12.Color\u0012\u0014\n\fstroke_width\u0018\u0003 \u0001(\u0002\u0012\u0011\n\tfont_size\u0018\u0004 \u0001(\u0002\u0012\u0011\n\tfont_name\u0018\u0005 \u0001(\t\u0012\u0016\n\u000efont_file_path\u0018\t \u0001(\t\u0012+\n\rshadow_offset\u0018\u0006 \u0001(\u000b2\u0014.MJComposingS12.Vec2\u0012+\n\fshadow_color\u0018\u0007 \u0001(\u000b2\u0015.MJComposingS12.Color\u0012\u0015\n\rshadow_radius\u0018\b \u0001(\u0002\"\u00c2\u0001\n\nLayerStyle\u0012\u0015\n\rcorner_radius\u0018\u0001 \u0001(\u0002\u0012+\n\fborder_color\u0018\u0002 \u0001(\u000b2\u0015.MJComposingS12.Color\u0012\u0014\n\fborder_width\u0018\u0003 \u0001(\u0002\u0012/\n\u0010background_color\u0018\u0004 \u0001(\u000b2\u0015.MJComposingS12.Color\u0012)\n\u000bedge_insets\u0018\u0005 \u0001(\u000b2\u0014.MJComposingS12.Vec4\"\u00e9\u0001\n\u000fTextOverlayDesc\u0012\f\n\u0004text\u0018\u0001 \u0001(\t\u0012-\n\ntext_style\u0018\u0002 \u0001(\u000b2\u0019.MJComposingS12.TextStyle\u0012/\n\u000blayer_style\u0018\u0003 \u0001(\u000b2\u001a.MJComposingS12.LayerStyle\u0012<\n\u0012layer_spatial_desc\u0018\u0004 \u0001(\u000b2 .MJComposingS12.LayerSpatialDesc\u0012\u0015\n\rmaximum_width\u0018\u0005 \u0001(\u0002\u0012\u0013\n\u000blayer_index\u0018\u0006 \u0001(\u0005\"\u008c\u0002\n\u0010LyricOverlayDesc\u0012.\n\u000blyric_infos\u0018\u0001 \u0003(\u000b2\u0019.MJComposingS12.LyricInfo\u0012<\n\u0012layer_spatial_desc\u0018\u0002 \u0001(\u000b2 .MJComposingS12.LayerSpatialDesc\u0012-\n\ntext_style\u0018\u0003 \u0001(\u000b2\u0019.MJComposingS12.TextStyle\u0012/\n\u000blayer_style\u0018\u0004 \u0001(\u000b2\u001a.MJComposingS12.LayerStyle\u0012\u0015\n\rmaximum_width\u0018\u0005 \u0001(\u0002\u0012\u0013\n\u000blayer_index\u0018\u0006 \u0001(\u0005\"{\n\u0010CoordinatingDesc\u0012)\n\u000bcanvas_size\u0018\u0001 \u0001(\u000b2\u0014.MJComposingS12.Vec2\u0012<\n\u0012canvas_origin_type\u0018\u0002 \u0001(\u000e2 .MJComposingS12.CanvasOriginType\"\u00e1\u0002\n\rComposingDesc\u0012;\n\u0011coordinating_desc\u0018\u0001 \u0001(\u000b2 .MJComposingS12.CoordinatingDesc\u0012(\n\nmain_clips\u0018\u0002 \u0003(\u000b2\u0014.MJComposingS12.Clip\u0012+\n\bbgm_clip\u0018\u0003 \u0001(\u000b2\u0019.MJComposingS12.AudioClip\u0012<\n\u0012lyric_overlay_desc\u0018\u0004 \u0001(\u000b2 .MJComposingS12.LyricOverlayDesc\u0012A\n\u0015sticker_overlay_descs\u0018\u0005 \u0003(\u000b2\".MJComposingS12.StickerOverlayDesc\u0012;\n\u0012text_overlay_descs\u0018\u0006 \u0003(\u000b2\u001f.MJComposingS12.TextOverlayDesc*p\n\bTimeType\u0012\u0013\n\u000fTimeTypeNumeric\u0010\u0000\u0012\u0013\n\u000fTimeTypeInvalid\u0010\u0001\u0012\u001c\n\u0018TimeTypePositiveInfinity\u0010\u0002\u0012\u001c\n\u0018TimeTypeNegativeInfinity\u0010\u0003*\u0087\u0001\n\u0010ContentScaleMode\u0012\u001a\n\u0016ContentScaleModeCenter\u0010\u0000\u0012\u0018\n\u0014ContentScaleModeFill\u0010\u0001\u0012\u001d\n\u0019ContentScaleModeAspectFit\u0010\u0002\u0012\u001e\n\u001aContentScaleModeAspectFill\u0010\u0003*\u0089\u0001\n\u0013ContentRotationMode\u0012\u001b\n\u0017ContentRotationModeNone\u0010\u0000\u0012\u001c\n\u0018ContentRotationModeCCW90\u0010\u0001\u0012\u001a\n\u0016ContentRotationMode180\u0010\u0002\u0012\u001b\n\u0017ContentRotationModeCW90\u0010\u0003*\u0090\u0001\n\u000fContentFlipMode\u0012\u0017\n\u0013ContentFlipModeNone\u0010\u0000\u0012\u001d\n\u0019ContentFlipModeHorizontal\u0010\u0001\u0012\u001b\n\u0017ContentFlipModeVertical\u0010\u0002\u0012(\n$ContentFlipModeHorizontalAndVertical\u0010\u0003*`\n\u000eTimingFillMode\u0012\u0016\n\u0012TimingFillModeNone\u0010\u0000\u0012\u0019\n\u0015TimingFillModeLooping\u0010\u0001\u0012\u001b\n\u0017TimingFillModeLastFrame\u0010\u0002*P\n\u0012StickerDecoderType\u0012\u001e\n\u001aStickerDecoderTypePlatform\u0010\u0000\u0012\u001a\n\u0016StickerDecoderTypeWxAM\u0010\u0001*O\n\u0010CanvasOriginType\u0012\u001b\n\u0017CanvasOriginTypeTopLeft\u0010\u0000\u0012\u001e\n\u001aCanvasOriginTypeBottomLeft\u0010\u0001B,\n\u001acom.tencent.maas.composingB\u000eMJComposingS12b\u0006proto3"}, new d4[0]);
        r3 r3Var = (r3) d4VarN.l().get(0);
        f344801a = r3Var;
        f344802b = new j6(r3Var, new String[]{"X", "Y"});
        r3 r3Var2 = (r3) d4VarN.l().get(1);
        f344803c = r3Var2;
        f344804d = new j6(r3Var2, new String[]{"X", "Y", "Z", ExifInterface.LONGITUDE_WEST});
        r3 r3Var3 = (r3) d4VarN.l().get(2);
        f344805e = r3Var3;
        f344806f = new j6(r3Var3, new String[]{"Origin", "Size"});
        r3 r3Var4 = (r3) d4VarN.l().get(3);
        f344807g = r3Var4;
        f344808h = new j6(r3Var4, new String[]{"Rgba"});
        r3 r3Var5 = (r3) d4VarN.l().get(4);
        f344809i = r3Var5;
        f344810j = new j6(r3Var5, new String[]{"Type", "Value", "Scale"});
        r3 r3Var6 = (r3) d4VarN.l().get(5);
        f344811k = r3Var6;
        f344812l = new j6(r3Var6, new String[]{"StartTime", "Duration"});
        r3 r3Var7 = (r3) d4VarN.l().get(6);
        f344813m = r3Var7;
        f344814n = new j6(r3Var7, new String[]{"FilePath", "PhLocalIdentifier", "Identifier"});
        r3 r3Var8 = (r3) d4VarN.l().get(7);
        f344815o = r3Var8;
        f344816p = new j6(r3Var8, new String[]{"ScaleMode", "RotationMode", "FlipMode"});
        r3 r3Var9 = (r3) d4VarN.l().get(8);
        f344817q = r3Var9;
        f344818r = new j6(r3Var9, new String[]{"Scale", "Rotation", "Position", "AnchorPoint"});
        r3 r3Var10 = (r3) d4VarN.l().get(9);
        f344819s = r3Var10;
        f344820t = new j6(r3Var10, new String[]{Asset.TAG, "Duration", "ContentSpatialDesc", "ContentCropRect"});
        r3 r3Var11 = (r3) d4VarN.l().get(10);
        f344821u = r3Var11;
        f344822v = new j6(r3Var11, new String[]{Asset.TAG, "TimeRange", "ContentSpatialDesc", "ContentCropRect"});
        r3 r3Var12 = (r3) d4VarN.l().get(11);
        f344823w = r3Var12;
        f344824x = new j6(r3Var12, new String[]{Asset.TAG, "TimeRange", "Volume", "Looping"});
        r3 r3Var13 = (r3) d4VarN.l().get(12);
        f344825y = r3Var13;
        f344826z = new j6(r3Var13, new String[]{"ImageClip", "VideoClip", "AudioClip", "Clip"});
        r3 r3Var14 = (r3) d4VarN.l().get(13);
        A = r3Var14;
        B = new j6(r3Var14, new String[]{"TimeRange", "Content"});
        r3 r3Var15 = (r3) d4VarN.l().get(14);
        C = r3Var15;
        D = new j6(r3Var15, new String[]{"DecoderType", "TimingFillMode", "FilePath", "LayerSpatialDesc", "LayerIndex"});
        r3 r3Var16 = (r3) d4VarN.l().get(15);
        E = r3Var16;
        F = new j6(r3Var16, new String[]{"FillColor", "StrokeColor", "StrokeWidth", "FontSize", "FontName", "FontFilePath", "ShadowOffset", "ShadowColor", "ShadowRadius"});
        r3 r3Var17 = (r3) d4VarN.l().get(16);
        G = r3Var17;
        H = new j6(r3Var17, new String[]{"CornerRadius", "BorderColor", "BorderWidth", "BackgroundColor", "EdgeInsets"});
        r3 r3Var18 = (r3) d4VarN.l().get(17);
        I = r3Var18;
        f344800J = new j6(r3Var18, new String[]{"Text", "TextStyle", "LayerStyle", "LayerSpatialDesc", "MaximumWidth", "LayerIndex"});
        r3 r3Var19 = (r3) d4VarN.l().get(18);
        K = r3Var19;
        L = new j6(r3Var19, new String[]{"LyricInfos", "LayerSpatialDesc", "TextStyle", "LayerStyle", "MaximumWidth", "LayerIndex"});
        r3 r3Var20 = (r3) d4VarN.l().get(19);
        M = r3Var20;
        N = new j6(r3Var20, new String[]{"CanvasSize", "CanvasOriginType"});
        r3 r3Var21 = (r3) d4VarN.l().get(20);
        O = r3Var21;
        P = new j6(r3Var21, new String[]{"CoordinatingDesc", "MainClips", "BgmClip", "LyricOverlayDesc", "StickerOverlayDescs", "TextOverlayDescs"});
    }
}
