package com.tencent.mm.plugin.mmsight.segment;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class VideoCompressUI extends MMBaseActivity {

    /* renamed from: r */
    public static int f140156r;

    /* renamed from: f */
    public String f140157f;

    /* renamed from: g */
    public String f140158g;

    /* renamed from: h */
    public ProgressDialog f140159h;

    /* renamed from: m */
    public VideoTransPara f140161m;

    /* renamed from: p */
    public boolean f140164p;

    /* renamed from: i */
    public final or4.k f140160i = new or4.k(this);

    /* renamed from: n */
    public ABAPrams f140162n = null;

    /* renamed from: o */
    public final q1 f140163o = new q1(this, null);

    /* renamed from: q */
    public final Runnable f140165q = new p1(this);

    public static String F6(VideoCompressUI videoCompressUI, String str, String str2) {
        videoCompressUI.getClass();
        if (!x8.K0(str2)) {
            return str2;
        }
        try {
            Intent intent = new Intent();
            intent.setData(Uri.parse("file://" + str));
            fo.a aVarB = fo.b.b(videoCompressUI, intent, -1);
            if (aVarB == null || aVarB.f232250b == null) {
                return str2;
            }
            str2 = videoCompressUI.K6(str);
            com.tencent.mm.sdk.platformtools.x.z0(aVarB.f232250b, 80, Bitmap.CompressFormat.JPEG, str2, true);
            return str2;
        } catch (Exception e16) {
            m2.n("MicroMsg.VideoCompressUI", e16, "get thumb error: %s", e16.getMessage());
            return str2;
        }
    }

    public static void G6(VideoCompressUI videoCompressUI, String str) {
        String str2;
        String str3;
        int i16;
        com.tencent.mm.plugin.sight.base.b bVarC;
        int i17;
        videoCompressUI.getClass();
        fo.c cVar = new fo.c();
        try {
            try {
                cVar.k(str);
                int iD = cVar.d();
                MediaFormat mediaFormat = null;
                MediaFormat mediaFormat2 = null;
                int i18 = 0;
                while (i18 < iD) {
                    MediaFormat mediaFormatE = cVar.e(i18);
                    if (mediaFormatE.containsKey("mime")) {
                        String string = mediaFormatE.getString("mime");
                        i17 = iD;
                        m2.j("MicroMsg.VideoCompressUI", "find video mime : %s", string);
                        if (string != null) {
                            if (string.startsWith("video/")) {
                                if (mediaFormat == null) {
                                    mediaFormat = mediaFormatE;
                                }
                            } else if (string.startsWith("audio/") && mediaFormat2 == null) {
                                mediaFormat2 = mediaFormatE;
                            }
                            if (mediaFormat2 != null && mediaFormat != null) {
                                break;
                            }
                        }
                    } else {
                        i17 = iD;
                    }
                    i18++;
                    iD = i17;
                }
                q1 q1Var = videoCompressUI.f140163o;
                if (q1Var != null) {
                    if (q1Var.f140273c == -1) {
                        String string2 = "";
                        if (mediaFormat != null) {
                            try {
                                q1Var.f140276f = !mediaFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) ? 0 : mediaFormat.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE);
                                if (mediaFormat.containsKey("durationUs")) {
                                    str3 = "MicroMsg.VideoCompressUI";
                                    try {
                                        i16 = (int) (mediaFormat.getLong("durationUs") / 1000);
                                    } catch (Exception e16) {
                                        e = e16;
                                        str2 = str3;
                                        m2.e(str2, "Video extractor init failed. video path = [%s] e = [%s]", str, e.getMessage());
                                    }
                                } else {
                                    str3 = "MicroMsg.VideoCompressUI";
                                    i16 = 0;
                                }
                                q1Var.f140273c = i16;
                                q1Var.f140274d = !mediaFormat.containsKey("height") ? 0 : mediaFormat.getInteger("height");
                                q1Var.f140275e = !mediaFormat.containsKey("width") ? 0 : mediaFormat.getInteger("width");
                                q1Var.f140271a = !mediaFormat.containsKey("mime") ? "" : mediaFormat.getString("mime");
                                q1Var.f140277g = !mediaFormat.containsKey("i-frame-interval") ? 0 : mediaFormat.getInteger("i-frame-interval");
                                q1Var.f140278h = !mediaFormat.containsKey("frame-rate") ? 0 : mediaFormat.getInteger("frame-rate");
                                if (!x8.K0(q1Var.f140271a) && q1Var.f140271a.equalsIgnoreCase("video/hevc")) {
                                    videoCompressUI.f140164p = true;
                                }
                            } catch (Exception e17) {
                                e = e17;
                                str3 = "MicroMsg.VideoCompressUI";
                                str2 = str3;
                                m2.e(str2, "Video extractor init failed. video path = [%s] e = [%s]", str, e.getMessage());
                            }
                        } else {
                            str3 = "MicroMsg.VideoCompressUI";
                        }
                        if (mediaFormat2 != null) {
                            q1Var.f140279i = !mediaFormat2.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) ? 0 : mediaFormat2.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE);
                            if (mediaFormat2.containsKey("mime")) {
                                string2 = mediaFormat2.getString("mime");
                            }
                            q1Var.f140272b = string2;
                        }
                        if ((q1Var.f140276f <= 0 || q1Var.f140274d <= 0 || q1Var.f140275e <= 0 || q1Var.f140273c <= 0) && (bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true)) != null) {
                            int i19 = bVarC.f152631b;
                            if (i19 > 0) {
                                q1Var.f140276f = i19;
                            }
                            int i26 = bVarC.f152633d;
                            if (i26 > 0) {
                                q1Var.f140274d = i26;
                            }
                            int i27 = bVarC.f152632c;
                            if (i27 > 0) {
                                q1Var.f140275e = i27;
                            }
                            int i28 = bVarC.f152630a;
                            if (i28 > 0) {
                                q1Var.f140273c = i28;
                            }
                        }
                        str2 = str3;
                        try {
                            m2.j(str2, "videoAnalysis result: %s", q1Var);
                        } catch (Exception e18) {
                            e = e18;
                            m2.e(str2, "Video extractor init failed. video path = [%s] e = [%s]", str, e.getMessage());
                        }
                    }
                }
            } finally {
                cVar.g();
            }
        } catch (Exception e19) {
            e = e19;
            str2 = "MicroMsg.VideoCompressUI";
        }
    }

    public static Point H6(VideoCompressUI videoCompressUI, int i16, int i17, int i18, int i19) {
        int i26;
        int iMin;
        videoCompressUI.getClass();
        if (i16 > i17 && i18 < i19) {
            int iMax = Math.max(i18, i19);
            i19 = Math.min(i18, i19);
            i18 = iMax;
        }
        m2.j("MicroMsg.VideoCompressUI", "scale() called with: decoderOutputWidth = [" + i16 + "], decoderOutputHeight = [" + i17 + "], specWidth = [" + i18 + "], specHeight = [" + i19 + "]", null);
        if (i16 <= i18 && i17 <= i19) {
            m2.j("MicroMsg.VideoCompressUI", "calc scale, small or equal to spec size", null);
            return null;
        }
        int iMax2 = Math.max(i16, i17);
        int iMin2 = Math.min(i16, i17);
        int iMax3 = Math.max(i18, i19);
        int iMin3 = Math.min(i18, i19);
        if (iMax2 % 16 == 0 && Math.abs(iMax2 - iMax3) < 16 && iMin2 % 16 == 0 && Math.abs(iMin2 - iMin3) < 16) {
            m2.j("MicroMsg.VideoCompressUI", "calc scale, same len divide by 16, no need scale", null);
            return null;
        }
        int i27 = iMax2 / 2;
        int i28 = iMin2 / 2;
        if (i27 % 16 == 0 && Math.abs(i27 - iMax3) < 16 && i28 % 16 == 0 && Math.abs(i28 - iMin3) < 16) {
            m2.j("MicroMsg.VideoCompressUI", "calc scale, double ratio divide by 16", null);
            int i29 = i16 / 2;
            int i36 = i17 / 2;
            if (i29 % 2 != 0) {
                i29++;
            }
            if (i36 % 2 != 0) {
                i36++;
            }
            return new Point(i29, i36);
        }
        Point point = new Point();
        if (i16 < i17) {
            iMin = Math.min(i18, i19);
            i26 = (int) (i17 / ((i16 * 1.0d) / iMin));
        } else {
            int iMin4 = Math.min(i18, i19);
            int i37 = (int) (i16 / ((i17 * 1.0d) / iMin4));
            i26 = iMin4;
            iMin = i37;
        }
        if (i26 % 2 != 0) {
            i26++;
        }
        if (iMin % 2 != 0) {
            iMin++;
        }
        m2.j("MicroMsg.VideoCompressUI", "calc scale, outputsize: %s %s", Integer.valueOf(iMin), Integer.valueOf(i26));
        point.x = iMin;
        point.y = i26;
        return point;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean I6(com.tencent.mm.plugin.mmsight.segment.VideoCompressUI r3, com.tencent.mm.modelcontrol.VideoTransPara r4) {
        /*
            r3.getClass()
            r0 = 1
            if (r4 == 0) goto L10
            int r4 = r4.f66756g
            com.tencent.mm.plugin.mmsight.segment.q1 r1 = r3.f140163o
            int r1 = r1.f140276f
            if (r4 >= r1) goto L18
            r4 = r0
            goto L19
        L10:
            java.lang.String r4 = "hy: given target trans param is null"
            r1 = 0
            java.lang.String r2 = "MicroMsg.VideoCompressUI"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r4, r1)
        L18:
            r4 = 0
        L19:
            boolean r3 = r3.f140164p
            if (r3 == 0) goto L1e
            goto L1f
        L1e:
            r0 = r4
        L1f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.segment.VideoCompressUI.I6(com.tencent.mm.plugin.mmsight.segment.VideoCompressUI, com.tencent.mm.modelcontrol.VideoTransPara):boolean");
    }

    public static String J6(VideoCompressUI videoCompressUI, String str) {
        videoCompressUI.getClass();
        String str2 = CaptureMMProxy.getInstance().getAccVideoPath() + "videoCompressTmp/";
        if (w6.k(str2)) {
            w6.g(str2, true);
        }
        w6.v(str2);
        String str3 = str2 + "video_send_preprocess_tmp_" + System.currentTimeMillis() + ".mp4";
        m2.j("MicroMsg.VideoCompressUI", "initAndGetTmpPath: %s", str3);
        return str3;
    }

    public final String K6(String str) {
        String str2 = CaptureMMProxy.getInstance().getAccVideoPath() + "videoCompressTmpThumb/";
        if (w6.k(str2)) {
            w6.g(str2, true);
        }
        w6.v(str2);
        String str3 = str2 + "video_send_preprocess_thumb_" + System.currentTimeMillis() + ResourcesUtils.JPG;
        m2.j("MicroMsg.VideoCompressUI", "thumbPath: %s", str3);
        return str3;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.j3);
        Intent intent = getIntent();
        if (intent == null || x8.K0(intent.getStringExtra("K_SEGMENTVIDEOPATH"))) {
            setResult(0);
            finish();
            return;
        }
        this.f140159h = tw4.e1.P(this, "", getString(R.string.zq), true, false, null);
        this.f140157f = intent.getStringExtra("K_SEGMENTVIDEOPATH");
        this.f140158g = intent.getStringExtra("KSEGMENTVIDEOTHUMBPATH");
        or4.k kVar = this.f140160i;
        CaptureMMProxy.createProxy(new CaptureMMProxy(kVar));
        kVar.a(new n1(this));
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        or4.k kVar = this.f140160i;
        if (kVar != null) {
            kVar.d();
        }
    }
}
