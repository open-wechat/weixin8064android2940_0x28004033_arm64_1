package nc4;

import android.os.Bundle;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import java.util.ArrayList;
import kk3.c0;
import kk3.e0;
import q90.t4;
import r90.p4;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a */
    public static final r f309981a = new r();

    public static boolean b(r rVar, boolean z16, String thumbPath, int i16, String inputVideoPath, String outputVideoPath, boolean z17, boolean z18, boolean z19, fn0.b bVar, boolean z26, int i17, Object obj) {
        fn0.b bVar2 = (i17 & 256) != 0 ? null : bVar;
        boolean z27 = (i17 & 512) != 0 ? false : z26;
        rVar.getClass();
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        kotlin.jvm.internal.o.g(inputVideoPath, "inputVideoPath");
        kotlin.jvm.internal.o.g(outputVideoPath, "outputVideoPath");
        if (!z27) {
            boolean zA = c0.f290904a.A(outputVideoPath, thumbPath, ((t4) ((p4) n0.c(p4.class))).ga() ? i16 : -1);
            m2.j("MicroMsg.VideoExportUtil", "dealAfterRemuxSuccess >> saveResult: " + zA, null);
            if (!zA) {
                return false;
            }
        }
        m2.j("MicroMsg.VideoExportUtil", "dealAfterRemuxSuccess >> video thumbPath " + thumbPath + ", videoPath: " + outputVideoPath, null);
        if (w6.k(outputVideoPath)) {
            m2.j("MicroMsg.VideoExportUtil", "dealAfterRemuxSuccess >> info:" + e0.f290924a.a(outputVideoPath), null);
            boolean z28 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            SightVideoJNI.optimizeMP4VFS(outputVideoPath);
            m2.j("MicroMsg.RemuxFileUtil", "time cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            c0.f290904a.u(z16, inputVideoPath, outputVideoPath, z17, z18, z19);
        } else {
            m2.s("MicroMsg.VideoExportUtil", "dealAfterRemuxSuccess >> videoPath: " + outputVideoPath + " is no exist", null);
        }
        rVar.g(bVar2);
        if (!z27) {
            yi3.j.f437087a.n(outputVideoPath);
        }
        return true;
    }

    public static void e(r rVar, ei3.r rVar2, RecordConfigProvider recordConfigProvider, String str, int i16, Object obj) {
        int i17;
        String str2 = (i16 & 4) != 0 ? "" : str;
        rVar.getClass();
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(985L, 154L, 1L, false);
        int i18 = 0;
        if (str2.length() > 0) {
            rc4.e.f344350a.e(str2, true);
        } else {
            yi3.j.f437087a.t(0);
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.VideoExportUtil", "start forceRemux", null);
        String str3 = recordConfigProvider.B + "_tmp";
        VideoTransPara videoTransPara = recordConfigProvider.f146462n;
        if (videoTransPara.f66768v == 2) {
            m2.j("MicroMsg.VideoExportUtil", "ABA: Using Min Max QP Limitation: [%d], [%d] ", Integer.valueOf(videoTransPara.D), Integer.valueOf(recordConfigProvider.f146462n.E));
            VideoTransPara videoTransPara2 = recordConfigProvider.f146462n;
            int i19 = videoTransPara2.D;
            i17 = videoTransPara2.E;
            i18 = i19;
        } else {
            i17 = 51;
        }
        int i26 = rVar2.f221669f;
        oh5.l lVar = (i26 == 90 || i26 == 270) ? new oh5.l(Integer.valueOf(rVar2.f221664a), Integer.valueOf(rVar2.f221665b)) : new oh5.l(Integer.valueOf(rVar2.f221665b), Integer.valueOf(rVar2.f221664a));
        int iIntValue = ((Number) lVar.f319907d).intValue();
        int iIntValue2 = ((Number) lVar.f319908e).intValue();
        String str4 = recordConfigProvider.B;
        int i27 = rVar2.f221666c;
        VideoTransPara videoTransPara3 = recordConfigProvider.f146462n;
        int iRemuxingVFS = SightVideoJNI.remuxingVFS(str4, str3, iIntValue2, iIntValue, i27, videoTransPara3.f66764r, 8, videoTransPara3.f66763q, 25.0f, rVar2.f221668e, null, 0, false, i18, i17);
        w6.c(str3, recordConfigProvider.B);
        w6.h(str3);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        m2.j("MicroMsg.VideoExportUtil", "minQP :" + i18 + "  maxQP :" + i17 + "  duration:" + iRemuxingVFS + " cost:" + jElapsedRealtime2, null);
        g0Var.idkeyStat(985L, 155L, jElapsedRealtime2, false);
    }

    public final jc4.a a(RecordConfigProvider configProvider, ei3.s editConfig, ei3.r encode, fn0.b bVar, boolean z16, boolean z17) {
        String str;
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        kotlin.jvm.internal.o.g(editConfig, "editConfig");
        kotlin.jvm.internal.o.g(encode, "encode");
        jc4.a aVar = new jc4.a();
        int i16 = configProvider.F;
        float fMa = 1.0f;
        if (i16 == 1) {
            fMa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).ma(d0.clicfg_c2c_generate_multiple_kbps, 1.0f);
        } else if (i16 == 2) {
            fMa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).ma(d0.clicfg_sns_generate_multiple_kbps, 1.0f);
        }
        m2.j("MicroMsg.ABAParamsUtil", "final kbps: " + fMa + "  " + (encode.f221666c * fMa), null);
        aVar.f279140e = encode.f221665b;
        aVar.f279139d = encode.f221664a;
        aVar.f279141f = (int) (((float) encode.f221666c) * fMa);
        aVar.f279142g = encode.f221668e;
        aVar.f279143h = encode.f221669f;
        if (aVar.f279136a == null) {
            aVar.f279136a = new AdaptiveAdjustBitrate();
        }
        AdaptiveAdjustBitrate adaptiveAdjustBitrate = aVar.f279136a;
        if (adaptiveAdjustBitrate != null) {
            adaptiveAdjustBitrate.c();
        }
        boolean z18 = configProvider.M.getBoolean("key_use_aba_change_resolution", true);
        if (configProvider.f146465q == 3 || !z18) {
            aVar.f279138c = true;
        }
        if (bVar == null || (str = bVar.f231923a) == null) {
            str = "";
        }
        aVar.f279146k = str;
        if (z16 || z17) {
            m2.j("MicroMsg.VideoExportUtil", "createABAParameter exportHevcHard:" + z16 + ", exportHevcSoft:" + z17, null);
            VideoTransPara videoTransPara = configProvider.f146462n;
            if (videoTransPara != null) {
                videoTransPara.A = z17 ? 1 : 2;
            }
        }
        VideoTransPara videoTransPara2 = configProvider.f146462n;
        kotlin.jvm.internal.o.d(videoTransPara2);
        if (aVar.f279136a == null) {
            aVar.f279136a = new AdaptiveAdjustBitrate();
        }
        m2.j("MicroMsg.ABAParamsUtil", "Scene: [%d], ABASwitch: [%d] ceilingVideoBR:[%d]", Integer.valueOf(videoTransPara2.G), Integer.valueOf(videoTransPara2.f66767u), Integer.valueOf(videoTransPara2.f66771y));
        AdaptiveAdjustBitrate adaptiveAdjustBitrate2 = aVar.f279136a;
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152610a = aVar.f279140e;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152611b = aVar.f279139d;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152612c = aVar.f279141f;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152613d = editConfig.f221683f;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152614e = editConfig.f221684g;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152615f = videoTransPara2.G;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152616g = videoTransPara2.f66767u;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152617h = videoTransPara2.f66768v;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152618i = videoTransPara2.f66769w;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152619j = videoTransPara2.f66770x;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152620k = videoTransPara2.f66771y;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152621l = videoTransPara2.f66772z;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152623n = videoTransPara2.B;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152622m = videoTransPara2.A;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152624o = videoTransPara2.C;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152625p = videoTransPara2.D;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152626q = videoTransPara2.E;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152627r = videoTransPara2.F;
        }
        if (adaptiveAdjustBitrate2 != null) {
            adaptiveAdjustBitrate2.f152628s = videoTransPara2.P;
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.vlog.model.n c(wq4.c40 r15, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r16, int r17, ei3.r r18, int r19, int r20, di5.p r21, java.lang.String r22, di5.l r23) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nc4.r.c(wq4.c40, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, int, ei3.r, int, int, di5.p, java.lang.String, di5.l):com.tencent.mm.plugin.vlog.model.n");
    }

    /* JADX WARN: Removed duplicated region for block: B:282:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x033a A[LOOP:5: B:271:0x0278->B:286:0x033a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x05b4 A[LOOP:2: B:366:0x05ae->B:368:0x05b4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x04da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:? A[LOOP:4: B:349:0x04b7->B:399:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0332 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.c40 f(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r28, ei3.s r29, jc4.x r30, boolean r31, boolean r32, java.lang.String r33, int r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nc4.r.f(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, ei3.s, jc4.x, boolean, boolean, java.lang.String, int):wq4.c40");
    }

    public final void g(fn0.b bVar) {
        if (bVar != null) {
            gi3.e eVar = gi3.e.f247261c;
            eVar.f247263b.putBoolean("key_is_capture_video", bVar.f231925c);
            Bundle bundle = eVar.f247263b;
            ArrayList arrayList = bVar.f231933k;
            bundle.putBoolean("key_is_photo_video", !(arrayList == null || arrayList.isEmpty()));
            ArrayList arrayList2 = bVar.f231933k;
            if (!(arrayList2 == null || arrayList2.isEmpty())) {
                eVar.f247263b.putStringArrayList("key_src_list", bVar.f231933k);
                return;
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            arrayList3.add(bVar.f231923a);
            eVar.f247263b.putStringArrayList("key_src_list", arrayList3);
        }
    }
}
