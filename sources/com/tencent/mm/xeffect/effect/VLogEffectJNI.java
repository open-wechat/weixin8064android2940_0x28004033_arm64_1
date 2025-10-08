package com.tencent.mm.xeffect.effect;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.xeffect.XEffectLog;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;
import ra5.f;
import ra5.i;
import ra5.j;
import ra5.y;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\b \b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\bk\u0010lJ\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0082 J1\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0082 J9\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0082 J)\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0082 J!\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0082 J\u0019\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0010H\u0082 J\u0019\u0010 \u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\tH\u0082 J\u0019\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0014H\u0082 J!\u0010'\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0082 J\u000e\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(J\u001f\u00100\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0000\u00a2\u0006\u0004\b.\u0010/J\u001f\u00105\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u00102\u001a\u000201H\u0000\u00a2\u0006\u0004\b3\u00104J\u001f\u0010:\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u00107\u001a\u000206H\u0000\u00a2\u0006\u0004\b8\u00109J/\u0010=\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000\u00a2\u0006\u0004\b;\u0010<J'\u0010@\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000\u00a2\u0006\u0004\b>\u0010?J\u001f\u0010D\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\bB\u0010CJ\u001f\u0010G\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\bE\u0010FJ\u001f\u0010J\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\tH\u0000\u00a2\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\bK\u0010CJ+\u0010Q\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0MH\u0000\u00a2\u0006\u0004\bO\u0010PJ\u0019\u0010S\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u0014H\u0086 J\u0019\u0010U\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u0014H\u0086 J\u0019\u0010W\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010V\u001a\u00020\fH\u0086 J\u0019\u0010X\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u0014H\u0086 J\u0019\u0010Y\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u0014H\u0086 J\u0019\u0010[\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020\fH\u0086 J\u0019\u0010]\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020\fH\u0086 J1\u0010b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\f2\u0006\u0010_\u001a\u00020\f2\u0006\u0010`\u001a\u00020\f2\u0006\u0010a\u001a\u00020\fH\u0086 J)\u0010f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\f2\u0006\u0010d\u001a\u00020\f2\u0006\u0010e\u001a\u00020\fH\u0086 J\u0019\u0010h\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010g\u001a\u00020\fH\u0086 R\u0014\u0010i\u001a\u00020\u00108\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bi\u0010j\u00a8\u0006m"}, d2 = {"Lcom/tencent/mm/xeffect/effect/VLogEffectJNI;", "", "", "ptr", "Loh5/f0;", "nDestroy", "start", "end", "nSetEffectTime", "", "centerX", "centerY", "", "scale", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "nSetEffectLayout", "", MimeTypes.BASE_TYPE_TEXT, "fontSize", "fontFamily", "", "italic", "bold", "nSetEffectText", "textureId", "width", "height", "nSetEffectTexture", "nSetStickerSize", "json", "nSetConfigJson", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "nSetScene", "show", "nSetShowLandmarks", "", "keys", "", "values", "nSetEffectParams", "Lra5/y;", "effect", "destroyEffect", "nPtr", "Lra5/j;", "timeRange", "setEffectTime$renderlib_release", "(JLra5/j;)V", "setEffectTime", "Lra5/f;", "layout", "setEffectLayout$renderlib_release", "(JLra5/f;)V", "setEffectLayout", "Lra5/i;", "textInfo", "setEffectText$renderlib_release", "(JLra5/i;)V", "setEffectText", "setEffectTexture$renderlib_release", "(JIII)V", "setEffectTexture", "setStickerSize$renderlib_release", "(JII)V", "setStickerSize", "check", "setCheckMarker$renderlib_release", "(JZ)V", "setCheckMarker", "setConfigJson$renderlib_release", "(JLjava/lang/String;)V", "setConfigJson", "setScene$renderlib_release", "(JI)V", "setScene", "setShowLandmarks$renderlib_release", "setShowLandmarks", "", "effectParams", "setEffectParams$renderlib_release", "(JLjava/util/Map;)V", "setEffectParams", "isPreMultiplied", "nSetEffectIsPreMultiplied", "blur", "nSetGradientBlurEffectCenterCropBlur", "ratio", "nSetGradientBlurEffectBlurMaskRatio", "nSetGradientBlurEffectBlurTop", "nSetGradientBlurEffectBlurBottom", "offset", "nSetGradientBlurEffectContentOffset", "percent", "nSetGradientBlurContentOffsetPercent", "topStartY", "topEndY", "bottomStartY", "bottomEndY", "nSetGradientBlurEffectCustomBlurRegion", "red", "green", "blue", "nSetFadeEffectFadeBackgroundColor", "weight", "nSetLutFilterWeight", "TAG", "Ljava/lang/String;", "<init>", "()V", "renderlib_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class VLogEffectJNI {
    public static final VLogEffectJNI INSTANCE = new VLogEffectJNI();
    private static final String TAG = "VLogEffectJNI";

    private VLogEffectJNI() {
    }

    private final native void nDestroy(long j16);

    private final native void nSetConfigJson(long j16, String str);

    private final native void nSetEffectLayout(long j16, int i16, int i17, float f16, float f17);

    private final native void nSetEffectParams(long j16, int[] iArr, float[] fArr);

    private final native void nSetEffectText(long j16, String str, float f16, String str2, boolean z16, boolean z17);

    private final native void nSetEffectTexture(long j16, int i16, int i17, int i18);

    private final native void nSetEffectTime(long j16, long j17, long j18);

    private final native void nSetScene(long j16, int i16);

    private final native void nSetShowLandmarks(long j16, boolean z16);

    private final native void nSetStickerSize(long j16, int i16, int i17);

    public final void destroyEffect(y effect) {
        o.h(effect, "effect");
        long j16 = effect.f343886c;
        if (j16 == 0) {
            return;
        }
        nDestroy(j16);
    }

    public final native void nSetEffectIsPreMultiplied(long j16, boolean z16);

    public final native void nSetFadeEffectFadeBackgroundColor(long j16, float f16, float f17, float f18);

    public final native void nSetGradientBlurContentOffsetPercent(long j16, float f16);

    public final native void nSetGradientBlurEffectBlurBottom(long j16, boolean z16);

    public final native void nSetGradientBlurEffectBlurMaskRatio(long j16, float f16);

    public final native void nSetGradientBlurEffectBlurTop(long j16, boolean z16);

    public final native void nSetGradientBlurEffectCenterCropBlur(long j16, boolean z16);

    public final native void nSetGradientBlurEffectContentOffset(long j16, float f16);

    public final native void nSetGradientBlurEffectCustomBlurRegion(long j16, float f16, float f17, float f18, float f19);

    public final native void nSetLutFilterWeight(long j16, float f16);

    public final void setCheckMarker$renderlib_release(long nPtr, boolean check) {
    }

    public final void setConfigJson$renderlib_release(long ptr, String json) {
        o.h(json, "json");
        if (ptr == 0) {
            return;
        }
        nSetConfigJson(ptr, json);
    }

    public final void setEffectLayout$renderlib_release(long nPtr, f layout) {
        o.h(layout, "layout");
        if (nPtr != 0) {
            nSetEffectLayout(nPtr, layout.f343849a, layout.f343850b, layout.f343851c, layout.f343852d);
        }
    }

    public final void setEffectParams$renderlib_release(long ptr, Map<Integer, Float> effectParams) {
        o.h(effectParams, "effectParams");
        if (ptr == 0) {
            return;
        }
        int size = effectParams.size();
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        int i16 = 0;
        for (Object obj : effectParams.entrySet()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            Map.Entry entry = (Map.Entry) obj;
            iArr[i16] = ((Number) entry.getKey()).intValue();
            fArr[i16] = ((Number) entry.getValue()).floatValue();
            i16 = i17;
        }
        nSetEffectParams(ptr, n0.P0(effectParams.keySet()), n0.N0(effectParams.values()));
    }

    public final void setEffectText$renderlib_release(long nPtr, i textInfo) {
        o.h(textInfo, "textInfo");
        throw null;
    }

    public final void setEffectTexture$renderlib_release(long nPtr, int textureId, int width, int height) {
        if (nPtr == 0) {
            return;
        }
        nSetEffectTexture(nPtr, textureId, width, height);
    }

    public final void setEffectTime$renderlib_release(long nPtr, j timeRange) {
        o.h(timeRange, "timeRange");
        if (nPtr != 0) {
            nSetEffectTime(nPtr, timeRange.f343856a, timeRange.f343857b);
        }
    }

    public final void setScene$renderlib_release(long ptr, int i16) {
        if (ptr == 0) {
            return;
        }
        nSetScene(ptr, i16);
    }

    public final void setShowLandmarks$renderlib_release(long ptr, boolean show) {
        if (ptr == 0) {
            return;
        }
        nSetShowLandmarks(ptr, show);
    }

    public final void setStickerSize$renderlib_release(long nPtr, int width, int height) {
        XEffectLog.f201425a.i(TAG, "setStickerSize ptr:" + nPtr + ", width:" + width + ", height:" + height, new Object[0]);
        if (nPtr == 0) {
            return;
        }
        nSetStickerSize(nPtr, width, height);
    }
}
