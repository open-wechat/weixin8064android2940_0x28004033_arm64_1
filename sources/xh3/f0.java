package xh3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.HandlerThread;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.background.VideoMixer$MixConfig;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import ii3.h1;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class f0 implements ai3.g {

    /* renamed from: a */
    public final yh3.a f423832a;

    /* renamed from: b */
    public di5.r f423833b;

    /* renamed from: c */
    public long f423834c;

    /* renamed from: d */
    public gk3.a f423835d;

    /* renamed from: e */
    public gk3.g f423836e;

    /* renamed from: f */
    public final ei3.f f423837f;

    /* renamed from: g */
    public int f423838g;

    /* renamed from: h */
    public int f423839h;

    /* renamed from: i */
    public int f423840i;

    /* renamed from: j */
    public int f423841j;

    /* renamed from: k */
    public int f423842k;

    /* renamed from: l */
    public int f423843l;

    /* renamed from: m */
    public int f423844m;

    /* renamed from: n */
    public int f423845n;

    /* renamed from: o */
    public int f423846o;

    /* renamed from: p */
    public int f423847p;

    /* renamed from: q */
    public AdaptiveAdjustBitrate f423848q;

    /* renamed from: r */
    public ABAPrams f423849r;

    /* renamed from: s */
    public int f423850s;

    /* renamed from: t */
    public boolean f423851t;

    /* renamed from: u */
    public final int f423852u;

    /* renamed from: v */
    public final int f423853v;

    /* renamed from: w */
    public final int f423854w;

    /* renamed from: x */
    public final di5.l f423855x;

    /* renamed from: y */
    public final di5.l f423856y;

    /* renamed from: z */
    public HandlerThread f423857z;

    public f0(yh3.a videoMixData) {
        kotlin.jvm.internal.o.g(videoMixData, "videoMixData");
        this.f423832a = videoMixData;
        this.f423834c = -1L;
        this.f423837f = videoMixData.f436946a;
        this.f423852u = 1;
        this.f423853v = 2;
        this.f423854w = 4;
        m2.j("MicroMsg.Media.VideoMixer", "create VideoMixer, " + videoMixData, null);
        this.f423855x = new x(this);
        this.f423856y = new y(this);
    }

    public static final String b(f0 f0Var) throws JSONException, IOException {
        int height;
        Bitmap bitmapCreateScaledBitmap;
        yh3.a aVar = f0Var.f423832a;
        String str = aVar.f436950e;
        int width = aVar.f436955j;
        Bitmap bitmapQ = s63.d.q(str, 200000L);
        String str2 = aVar.f436951f;
        if (bitmapQ != null) {
            try {
                m2.j("MicroMsg.Media.VideoMixer", "createThumb getParentAbsolutePath: " + w6.s(str2) + "  thumb size:" + width, null);
                w6.f(str2);
                if (width > 0 && Math.min(bitmapQ.getWidth(), bitmapQ.getHeight()) > width) {
                    if (bitmapQ.getWidth() < bitmapQ.getHeight()) {
                        height = (int) (((bitmapQ.getHeight() * width) * 1.0f) / bitmapQ.getWidth());
                    } else {
                        width = (int) (((bitmapQ.getWidth() * width) * 1.0f) / bitmapQ.getHeight());
                        height = width;
                    }
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapQ, width, height, true);
                    kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                } else {
                    bitmapCreateScaledBitmap = bitmapQ;
                }
                com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateScaledBitmap, 60, Bitmap.CompressFormat.JPEG, str2, true);
            } catch (IOException unused) {
                m2.j("MicroMsg.StoryRemuxIDKeyStat", "markCreateThumbFailed", null);
                g0.INSTANCE.B(986L, 9L, 1L);
            }
        } else {
            m2.j("MicroMsg.StoryRemuxIDKeyStat", "markCreateThumbFailed", null);
            g0.INSTANCE.B(986L, 9L, 1L);
        }
        StringBuilder sb6 = new StringBuilder(" mixVideoPath : ");
        sb6.append(aVar.f436950e);
        sb6.append(" mixThumbPath:");
        sb6.append(str2);
        sb6.append("   thumb-bitmap is null:");
        sb6.append(bitmapQ == null);
        m2.j("MicroMsg.Media.VideoMixer", sb6.toString(), null);
        if (bitmapQ == null) {
            return null;
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x010f A[Catch: Exception -> 0x021a, TryCatch #1 {Exception -> 0x021a, blocks: (B:94:0x00c2, B:97:0x00cc, B:102:0x00e5, B:104:0x00ed, B:111:0x0109, B:113:0x010f, B:115:0x0116, B:116:0x0156, B:118:0x0187, B:120:0x018e), top: B:147:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(xh3.f0 r51) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xh3.f0.c(xh3.f0):void");
    }

    public static Bitmap d(f0 f0Var, Bitmap bitmap, Bitmap bitmap2, float f16, float f17, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            f16 = 0.0f;
        }
        if ((i16 & 8) != 0) {
            f17 = 0.0f;
        }
        f0Var.getClass();
        new Canvas(bitmap2).drawBitmap(bitmap, f16, f17, (Paint) null);
        return bitmap2;
    }

    @Override // ai3.g
    public void a(di5.r rVar) {
        StringBuilder sb6 = new StringBuilder("Start mixer ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.Media.VideoMixer", sb6.toString(), null);
        this.f423833b = new c0(rVar, this);
        e0 e0Var = new e0(this);
        yh3.a aVar = this.f423832a;
        AudioCacheInfo audioCacheInfo = aVar.f436946a.f221630m;
        if (audioCacheInfo == null || audioCacheInfo.f146501m) {
            e0Var.invoke();
            return;
        }
        h1 h1Var = h1.f270361b;
        AudioCacheInfo audioCacheInfo2 = aVar.f436946a.f221630m;
        kotlin.jvm.internal.o.d(audioCacheInfo2);
        h1Var.c(audioCacheInfo2, new z(e0Var));
    }

    public final void e(Canvas canvas, Bitmap bitmap, Point point) {
        float f16;
        float f17;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i16 = point.x;
        float f18 = 0.0f;
        if (width == i16 && height == point.y) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return;
        }
        int i17 = point.y;
        if (width * i17 > height * i16) {
            f17 = i17 / height;
            float f19 = (i16 - (width * f17)) * 0.5f;
            f16 = 0.0f;
            f18 = f19;
        } else {
            float f26 = i16 / width;
            f16 = (i17 - (height * f26)) * 0.5f;
            f17 = f26;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f17, f17);
        matrix.postTranslate(f18, f16);
        canvas.drawBitmap(bitmap, matrix, null);
    }

    public final void f(Canvas canvas, Bitmap bitmap, Point point) {
        float f16;
        float f17;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i16 = point.x;
        float f18 = 0.0f;
        if (width == i16 && height == point.y) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return;
        }
        int i17 = point.y;
        if (width * i17 > i16 * height) {
            f16 = i16 / width;
            f17 = (i17 - (height * f16)) * 0.5f;
        } else {
            float f19 = i17 / height;
            float f26 = (i16 - (width * f19)) * 0.5f;
            f16 = f19;
            f17 = 0.0f;
            f18 = f26;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f16, f16);
        matrix.postTranslate(f18, f17);
        canvas.drawBitmap(bitmap, matrix, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x024a, code lost:
    
        if (r1.resolutionAdjust > 0) goto L253;
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g() {
        /*
            Method dump skipped, instructions count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xh3.f0.g():int");
    }

    public final VideoMixer$MixConfig h() {
        VideoMixer$MixConfig videoMixer$MixConfig = new VideoMixer$MixConfig();
        videoMixer$MixConfig.f146427d = this.f423838g;
        videoMixer$MixConfig.f146428e = this.f423839h;
        videoMixer$MixConfig.f146429f = this.f423840i;
        videoMixer$MixConfig.f146430g = this.f423841j;
        videoMixer$MixConfig.f146431h = this.f423842k;
        videoMixer$MixConfig.f146432i = this.f423843l;
        videoMixer$MixConfig.f146433m = this.f423844m;
        videoMixer$MixConfig.f146434n = this.f423845n;
        return videoMixer$MixConfig;
    }

    public final int i(String path) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ExifInterface exifInterface;
        Integer numValueOf;
        kotlin.jvm.internal.o.g(path, "path");
        try {
            InputStream inputStreamF = w6.F(path);
            if (inputStreamF != null) {
                try {
                    exifInterface = new ExifInterface(inputStreamF);
                    ai5.b.a(inputStreamF, null);
                } finally {
                }
            } else {
                exifInterface = null;
            }
            numValueOf = exifInterface != null ? Integer.valueOf(exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)) : null;
            if (numValueOf != null && numValueOf.intValue() == 6) {
                return 90;
            }
            if (numValueOf != null && numValueOf.intValue() == 3) {
                return 180;
            }
        } catch (IOException unused) {
        }
        return (numValueOf != null && numValueOf.intValue() == 8) ? 270 : 0;
    }

    public final void j(VideoTransPara videoParam, int i16, int i17) {
        kotlin.jvm.internal.o.g(videoParam, "videoParam");
        if (this.f423848q == null) {
            this.f423848q = new AdaptiveAdjustBitrate();
        }
        m2.j("MicroMsg.Media.VideoMixer", "Scene: [%d], ABASwitch: [%d] ceilingVideoBR:[%d]", Integer.valueOf(videoParam.G), Integer.valueOf(videoParam.f66767u), Integer.valueOf(videoParam.f66771y));
        AdaptiveAdjustBitrate adaptiveAdjustBitrate = this.f423848q;
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152610a = this.f423839h;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152611b = this.f423838g;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152612c = this.f423840i;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152613d = i17;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152614e = i16;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152615f = videoParam.G;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152616g = videoParam.f66767u;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152617h = videoParam.f66768v;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152618i = videoParam.f66769w;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152619j = videoParam.f66770x;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152620k = videoParam.f66771y;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152621l = videoParam.f66772z;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152623n = videoParam.B;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152622m = videoParam.A;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152624o = videoParam.C;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152625p = videoParam.D;
        }
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.f152626q = videoParam.E;
        }
        if (adaptiveAdjustBitrate == null) {
            return;
        }
        adaptiveAdjustBitrate.f152627r = videoParam.F;
    }

    public final void k(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37) {
        this.f423838g = i16;
        this.f423839h = i17;
        this.f423840i = i18;
        this.f423841j = i19;
        this.f423842k = i26;
        this.f423843l = i27;
        this.f423844m = i28;
        this.f423845n = i29;
        this.f423846o = i36;
        this.f423847p = i37;
        if (this.f423848q == null) {
            this.f423848q = new AdaptiveAdjustBitrate();
        }
        AdaptiveAdjustBitrate adaptiveAdjustBitrate = this.f423848q;
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.c();
        }
    }
}
