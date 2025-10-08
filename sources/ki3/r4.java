package ki3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SightVideoLogStruct;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes13.dex */
public final class r4 implements r2 {

    /* renamed from: d */
    public final Context f290243d;

    /* renamed from: e */
    public cj3.f f290244e;

    /* renamed from: f */
    public fn0.b f290245f;

    /* renamed from: g */
    public RecordConfigProvider f290246g;

    /* renamed from: h */
    public boolean f290247h;

    /* renamed from: i */
    public ei3.s f290248i;

    /* renamed from: m */
    public ei3.r f290249m;

    /* renamed from: n */
    public di5.q f290250n;

    /* renamed from: o */
    public final kotlinx.coroutines.x0 f290251o;

    /* renamed from: p */
    public kotlinx.coroutines.q2 f290252p;

    /* renamed from: q */
    public int f290253q;

    public r4(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f290243d = context;
        this.f290247h = true;
        this.f290249m = new ei3.r(0, 0, 0, 0, 0, 0, 0, 0, false, false, 0, 0, 0, 0, 16383, null);
        this.f290251o = kotlinx.coroutines.y0.i(kotlinx.coroutines.y0.b(), kotlinx.coroutines.r3.a(null, 1, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(ki3.r4 r5, di5.a r6, kotlin.coroutines.Continuation r7) throws java.io.IOException {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof ki3.g4
            if (r0 == 0) goto L16
            r0 = r7
            ki3.g4 r0 = (ki3.g4) r0
            int r1 = r0.f290066i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f290066i = r1
            goto L1b
        L16:
            ki3.g4 r0 = new ki3.g4
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f290064g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f290066i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.f290062e
            r6 = r5
            di5.a r6 = (di5.a) r6
            java.lang.Object r5 = r0.f290061d
            ki3.r4 r5 = (ki3.r4) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5c
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r7 = r5.f290246g
            if (r7 == 0) goto L90
            ei3.r r2 = r5.f290249m
            boolean r2 = r2.f221673j
            if (r2 != 0) goto L62
            boolean r2 = r7.T
            if (r2 == 0) goto L62
            r0.f290061d = r5
            r0.f290062e = r6
            r0.f290063f = r7
            r0.f290066i = r3
            java.lang.Object r7 = r5.d(r6, r0)
            if (r7 != r1) goto L5c
            goto L94
        L5c:
            ki3.r4 r7 = (ki3.r4) r7
            if (r7 != 0) goto L62
        L60:
            r1 = r4
            goto L94
        L62:
            ei3.r r7 = r5.f290249m
            boolean r0 = r7.f221672i
            if (r0 == 0) goto L70
            boolean r7 = r7.f221673j
            if (r7 != 0) goto L90
            boolean r7 = hm0.b.f263307a
            if (r7 == 0) goto L90
        L70:
            ei3.s r7 = r5.f290248i
            if (r7 == 0) goto L77
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r7 = r7.f221679b
            goto L78
        L77:
            r7 = r4
        L78:
            if (r7 != 0) goto L90
            com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel r6 = r5.h()
            if (r6 != 0) goto L81
            goto L60
        L81:
            r5.f(r6)
            yi3.j r5 = yi3.j.f437087a
            r6 = 2
            r5.o(r6)
            r6 = 1
            r5.j(r3, r6)
            goto L60
        L90:
            r6.invoke()
            r1 = r5
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.r4.a(ki3.r4, di5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void b(r4 r4Var) {
        Context context = r4Var.f290243d;
        if (context instanceof Activity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            cj3.f fVar = r4Var.f290244e;
            boolean z16 = false;
            if (fVar != null) {
                com.tencent.mm.ui.widget.dialog.r3 r3Var = fVar.f24208a;
                if (r3Var != null ? r3Var.isShowing() : false) {
                    z16 = true;
                }
            }
            if (z16) {
                cj3.f fVar2 = r4Var.f290244e;
                if (fVar2 != null) {
                    fVar2.a();
                }
                r4Var.f290244e = null;
            }
        }
    }

    public final void c(String str, String str2) throws IOException {
        VideoTransPara videoTransPara;
        if (w6.k(str2)) {
            w6.h(str2);
        }
        Bitmap bitmapP = s63.d.p(str);
        if (bitmapP != null) {
            kk3.c0 c0Var = kk3.c0.f290904a;
            RecordConfigProvider recordConfigProvider = this.f290246g;
            com.tencent.mm.sdk.platformtools.x.z0(c0Var.f(bitmapP, (recordConfigProvider == null || (videoTransPara = recordConfigProvider.f146462n) == null) ? 0 : videoTransPara.f66766t), 60, Bitmap.CompressFormat.JPEG, str2, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(di5.a r11, kotlin.coroutines.Continuation r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.r4.d(di5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final xh3.f0 e(ei3.s sVar, ei3.r rVar) {
        String str;
        String str2;
        boolean z16;
        boolean z17;
        boolean z18;
        String str3;
        String str4;
        VideoTransPara videoTransPara;
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RecordConfigProvider recordConfigProvider = this.f290246g;
        String string2 = recordConfigProvider != null ? recordConfigProvider.B : null;
        if (string2 == null) {
            kk3.c0 c0Var = kk3.c0.f290904a;
            String strValueOf = String.valueOf(jCurrentTimeMillis);
            if (strValueOf == null) {
                str = "";
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(((String) ((oh5.n) kk3.c0.f290907d).getValue()) + strValueOf + ".v");
                sb6.append(".mixv");
                string2 = sb6.toString();
                str = string2;
            }
        } else {
            str = string2;
        }
        RecordConfigProvider recordConfigProvider2 = this.f290246g;
        String str5 = recordConfigProvider2 != null ? recordConfigProvider2.C : null;
        if (str5 == null) {
            kk3.c0 c0Var2 = kk3.c0.f290904a;
            String strValueOf2 = String.valueOf(jCurrentTimeMillis);
            if (strValueOf2 == null) {
                string = "";
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(((String) ((oh5.n) kk3.c0.f290907d).getValue()) + strValueOf2 + ".p");
                sb7.append(".mixt");
                string = sb7.toString();
            }
            str2 = string;
        } else {
            str2 = str5;
        }
        RecordConfigProvider recordConfigProvider3 = this.f290246g;
        int i16 = recordConfigProvider3 != null ? recordConfigProvider3.F : 0;
        if (i16 == 1) {
            boolean z19 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_c2c_video_edit_remux_encoder_usex264, 0) == 1;
            int i17 = vn.v1.f384941i.f384823y;
            z16 = i17 != -1 ? i17 == 1 : z19;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "c2c config use x264 encode: " + z19 + ", deviceUseX264Encode:" + i17, null);
        } else if (i16 == 2 || i16 == 11) {
            boolean z26 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_video_edit_remux_encoder_usex264, 0) == 1;
            int i18 = vn.v1.f384941i.f384824z;
            z16 = i18 != -1 ? i18 == 1 : z26;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "sns config use x264 encode: " + z26 + ", deviceUseX264Encode:" + i18, null);
        } else {
            z16 = false;
        }
        boolean z27 = com.tencent.mm.sdk.platformtools.r4.G().getBoolean("mediacodec_create_error", false) ? true : z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "final useX264Encode: " + z27, null);
        yi3.j jVar = yi3.j.f437087a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoWidgetReporter", "setUseSoftEncode >> " + z27, null);
        SightVideoLogStruct sightVideoLogStruct = yi3.j.f437088b;
        sightVideoLogStruct.C = sightVideoLogStruct.b("RemuxType", z27 ? "x264" : "mediacodec", true);
        boolean zD = com.tencent.mm.plugin.sight.base.c.d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoWidgetReporter", "isUseFFmpeg >> " + zD, null);
        SightVideoLogStruct sightVideoLogStruct2 = yi3.j.f437088b;
        sightVideoLogStruct2.B = sightVideoLogStruct2.b("RemuxMuxerType", zD ? "ffmpeg" : "mp4v2", true);
        if (i16 == 1 || i16 == 2) {
            ei3.n nVar = ei3.n.f221646a;
            boolean zD2 = nVar.d(true, i16);
            boolean zD3 = nVar.d(false, i16);
            boolean z28 = (z27 && zD2) || zD2 || zD3;
            boolean z29 = z27 || zD2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "checkEnableHevc, hwEnableHevc:" + zD3 + ", swEnableHevc:" + zD2 + ", enableHevc:" + z28 + ", useSoftEncode:" + z29, null);
            if (z28) {
                int i19 = z29 ? 1 : 2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoWidgetReporter", "setRemuxHevcEncode:" + i19, null);
                yi3.j.f437088b.S = (long) i19;
            }
            z17 = z29;
            z18 = z28;
        } else {
            z18 = false;
            z17 = z27;
        }
        ei3.f fVar = new ei3.f();
        fn0.b bVar = this.f290245f;
        if (bVar == null || (str3 = bVar.f231923a) == null) {
            str3 = "";
        }
        fVar.f221624d = str3;
        if (bVar == null || (str4 = bVar.f231924b) == null) {
            str4 = "";
        }
        fVar.f221625e = str4;
        AudioCacheInfo audioCacheInfo = sVar.f221679b;
        fVar.f221630m = audioCacheInfo;
        fVar.f221629i = sVar.f221678a ? audioCacheInfo == null ? 0 : 2 : audioCacheInfo == null ? 1 : 3;
        fVar.f221628h = bVar != null ? bVar.f231925c : true;
        fVar.f221631n = SightVideoJNI.getMp4RotateVFS(str3);
        int i26 = sVar.f221683f;
        fVar.f221626f = i26;
        int i27 = sVar.f221684g;
        fVar.f221627g = i27;
        ArrayList arrayList = sVar.f221685h;
        kotlin.jvm.internal.o.g(arrayList, "<set-?>");
        fVar.f221632o = arrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "getTransformInfo :" + fVar, null);
        if (i16 == 3 && !w6.k(fVar.f221624d)) {
            boolean z36 = fVar.f221628h;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StoryRemuxDetailIDKeyStat", "markMixVideoNotExist", null);
            if (z36) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1005L, 5L, 1L);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1005L, 6L, 1L);
            }
        }
        ArrayList arrayList2 = sVar.f221680c;
        float[] fArr = sVar.f221682e;
        float[] fArr2 = sVar.f221687j;
        RecordConfigProvider recordConfigProvider4 = this.f290246g;
        int i28 = (recordConfigProvider4 == null || (videoTransPara = recordConfigProvider4.f146462n) == null) ? 0 : videoTransPara.f66766t;
        String str6 = sVar.f221686i;
        if (str6 == null) {
            str6 = "";
        }
        xh3.f0 f0Var = new xh3.f0(new yh3.a(fVar, arrayList2, fArr, fArr2, str, str2, 0, z17, z18, i28, str6, 64, null));
        RecordConfigProvider recordConfigProvider5 = this.f290246g;
        float fMa = 1.0f;
        if (recordConfigProvider5 != null && recordConfigProvider5.F == 2) {
            fMa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.d0.clicfg_sns_generate_multiple_kbps, 1.0f);
        } else {
            if (recordConfigProvider5 != null && recordConfigProvider5.F == 1) {
                fMa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.d0.clicfg_c2c_generate_multiple_kbps, 1.0f);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "final kbps: " + fMa + "  " + (rVar.f221666c * fMa), null);
        f0Var.k(rVar.f221664a, rVar.f221665b, (int) (((float) rVar.f221666c) * fMa), rVar.f221667d, rVar.f221670g, rVar.f221671h, rVar.f221668e, rVar.f221669f, (768 & 256) != 0 ? 0 : 0, (768 & 512) != 0 ? 0 : 0);
        RecordConfigProvider recordConfigProvider6 = this.f290246g;
        VideoTransPara videoTransPara2 = recordConfigProvider6 != null ? recordConfigProvider6.f146462n : null;
        kotlin.jvm.internal.o.d(videoTransPara2);
        f0Var.j(videoTransPara2, i27, i26);
        return f0Var;
    }

    public final void f(CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        com.tencent.mm.sdk.platformtools.r4.G().putBoolean("mediacodec_create_error", false);
        gi3.e.f247261c.a(this.f290243d, captureDataManager$CaptureVideoNormalModel);
    }

    public final void g(ei3.r rVar) {
        int i16;
        int i17;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 154L, 1L, false);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "start forceRemux", null);
        StringBuilder sb6 = new StringBuilder();
        RecordConfigProvider recordConfigProvider = this.f290246g;
        sb6.append(recordConfigProvider != null ? recordConfigProvider.B : null);
        sb6.append("_tmp");
        String string = sb6.toString();
        RecordConfigProvider recordConfigProvider2 = this.f290246g;
        kotlin.jvm.internal.o.d(recordConfigProvider2);
        if (recordConfigProvider2.f146462n.f66768v == 2) {
            RecordConfigProvider recordConfigProvider3 = this.f290246g;
            kotlin.jvm.internal.o.d(recordConfigProvider3);
            Integer numValueOf = Integer.valueOf(recordConfigProvider3.f146462n.D);
            RecordConfigProvider recordConfigProvider4 = this.f290246g;
            kotlin.jvm.internal.o.d(recordConfigProvider4);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "ABA: Using Min Max QP Limitation: [%d], [%d] ", numValueOf, Integer.valueOf(recordConfigProvider4.f146462n.E));
            RecordConfigProvider recordConfigProvider5 = this.f290246g;
            kotlin.jvm.internal.o.d(recordConfigProvider5);
            i16 = recordConfigProvider5.f146462n.D;
            RecordConfigProvider recordConfigProvider6 = this.f290246g;
            kotlin.jvm.internal.o.d(recordConfigProvider6);
            i17 = recordConfigProvider6.f146462n.E;
        } else {
            i16 = 0;
            i17 = 51;
        }
        int i18 = i17;
        RecordConfigProvider recordConfigProvider7 = this.f290246g;
        String str = recordConfigProvider7 != null ? recordConfigProvider7.B : null;
        int i19 = rVar.f221664a;
        int i26 = rVar.f221665b;
        int i27 = rVar.f221666c;
        kotlin.jvm.internal.o.d(recordConfigProvider7);
        int i28 = recordConfigProvider7.f146462n.f66764r;
        RecordConfigProvider recordConfigProvider8 = this.f290246g;
        kotlin.jvm.internal.o.d(recordConfigProvider8);
        int iRemuxingVFS = SightVideoJNI.remuxingVFS(str, string, i19, i26, i27, i28, 8, recordConfigProvider8.f146462n.f66763q, 25.0f, rVar.f221668e, null, 0, false, i16, i18);
        RecordConfigProvider recordConfigProvider9 = this.f290246g;
        w6.c(string, recordConfigProvider9 != null ? recordConfigProvider9.B : null);
        w6.h(string);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "minQP :" + i16 + "  maxQP :" + i18 + "  duration:" + iRemuxingVFS + " cost:" + jElapsedRealtime2, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 155L, jElapsedRealtime2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel h() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.r4.h():com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel");
    }

    public final void i(xh3.f0 f0Var, ei3.s sVar, ei3.r rVar) {
        if (this.f290244e == null) {
            cj3.f fVar = new cj3.f();
            fVar.b(this.f290243d, false, R.string.i1q, j4.f290105d);
            this.f290244e = fVar;
        }
        xh3.v vVar = xh3.v.f423897a;
        l4 l4Var = new l4(this, rVar, f0Var, sVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.mix_background.VideoMixHandler", "VideoMixHandler stopBgMix!", null);
        xh3.v.f423902f = l4Var;
        xh3.v.f423899c = true;
        ArrayList arrayList = xh3.v.f423900d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xh3.u uVar = new xh3.u((xh3.r) it.next());
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.l(new ah0.p(uVar));
        }
        arrayList.clear();
        if (xh3.v.f423898b) {
            return;
        }
        di5.a aVar = xh3.v.f423902f;
        if (aVar != null) {
            aVar.invoke();
        }
        xh3.v.f423902f = null;
    }

    public final void j(fn0.b info, RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f290245f = info;
        this.f290246g = configProvider;
        yi3.h hVar = yi3.h.f437076a;
        hVar.n("KEY_IS_CAPUTRE_BOOLEAN", Boolean.valueOf(info.f231925c));
        if (info.f231925c) {
            hVar.n("KEY_CAPUTRE_VIDEO_PATH_STRING", info.d());
            hVar.n("KEY_CAPUTRE_THUMB_PATH_STRING", info.a() ? info.f231924b : info.f231929g);
        }
    }

    public final void k(String str) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SightVideoJNI.optimizeMP4VFS(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "time cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    public final void l(ei3.s editConfig) {
        boolean z16;
        kotlin.jvm.internal.o.g(editConfig, "editConfig");
        if (this.f290247h) {
            z16 = false;
            this.f290247h = false;
        } else {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "is repeat to return", null);
            return;
        }
        kotlinx.coroutines.q2 q2Var = this.f290252p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f290252p = kotlinx.coroutines.l.d(this.f290251o, null, null, new q4(this, editConfig, null), 3, null);
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.q2 q2Var = this.f290252p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
