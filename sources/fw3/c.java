package fw3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.util.Iterator;
import js0.g8;
import kk3.j;
import kk3.k;
import kk3.n;
import kotlin.jvm.internal.o;
import oc4.x;
import oy1.e;
import rd5.t0;
import rr4.f;
import zj0.o0;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final c f233932d = new c();

    @Override // java.lang.Runnable
    public final void run() {
        Iterable iterableT;
        String str;
        Iterator it;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager$triggerClean$1");
        String sessionId = "SNS_TRIGGER-" + System.currentTimeMillis();
        long jA = d.a() > 0 ? d.a() : ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_post_media_clean_interval_day, 3) * 86400000;
        m2.j("MicroMsg.SnsPostMediaCleanManager", "triggerClean success,interval:" + jA + "  " + sessionId, null);
        ((x) ((f) n0.c(f.class))).getClass();
        o.g(sessionId, "sessionId");
        ((t0) t0.f344539d).h(new rc4.a(jA, sessionId), "Background_video_storage_clear");
        ((g8) ((o0) n0.c(o0.class))).getClass();
        ((t0) t0.f344539d).h(new ts0.a(jA), "TEMPLATE_Background_video_storage_clear");
        boolean z17 = false;
        if (((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_post_media_remain_clean_enable, false)) {
            long jA2 = d.a() > 0 ? d.a() : ((e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_post_media_fail_clean_interval_day, 7) * 86400000;
            ((x) ((f) n0.c(f.class))).getClass();
            ((t0) t0.f344539d).h(new rc4.b(jA2, sessionId), "Background_video_remain_clear");
        }
        SnsMethodCalculate.markStartTimeMs("access$cleanSnsDraftDir", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
        SnsMethodCalculate.markStartTimeMs("cleanSnsDraftDir", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
        String strA = z04.c.f440988a.a();
        r6[] r6VarArrE = new r6(strA).E();
        int i16 = 9;
        if ((r6VarArrE != null ? r6VarArrE.length : 0) <= 9 || (iterableT = w6.t(strA, false)) == null) {
            SnsMethodCalculate.markEndTimeMs("cleanSnsDraftDir", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
            SnsMethodCalculate.markEndTimeMs("access$cleanSnsDraftDir", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
            k kVar = k.f290941a;
            ((t0) t0.f344539d).a(new j(sessionId));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager$triggerClean$1");
        }
        Iterator it5 = ph5.n0.D0(ph5.n0.Q0(iterableT), new b()).iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            x1 x1Var = (x1) next;
            if (i17 <= i16 || System.currentTimeMillis() - x1Var.f199921e < jA) {
                str = strA;
                it = it5;
                z16 = z17;
            } else {
                String str2 = strA + x1Var.f199918b;
                m2.j("MicroMsg.SnsPostMediaCleanManager", "cleanSnsDraftDir delete file path:" + str2, null);
                k kVar2 = k.f290941a;
                kVar2.c(str2, sessionId);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (x1Var.f199922f) {
                    kk3.c0 c0Var = kk3.c0.f290904a;
                    m2.j("MicroMsg.MediaFileUtil", "deleteDir >> dir: ".concat(str2), null);
                    boolean zK = w6.k(str2);
                    str = strA;
                    it = it5;
                    z16 = false;
                    m2.o("MicroMsg.MediaFileUtil", "path:" + str2 + "  fileExist:" + zK, new Object[0]);
                    if (!(wk5.n0.y(str2, "DCIM", true)) && zK) {
                        ((t0) t0.f344539d).h(new n(str2), "MediaFileUtil_deleteMediaFile");
                    }
                } else {
                    str = strA;
                    it = it5;
                    z16 = z17;
                    kk3.c0.f290904a.j(str2);
                }
                kVar2.e(str2, System.currentTimeMillis() - jCurrentTimeMillis);
            }
            z17 = z16;
            i17 = i18;
            it5 = it;
            strA = str;
            i16 = 9;
        }
        SnsMethodCalculate.markEndTimeMs("cleanSnsDraftDir", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
        SnsMethodCalculate.markEndTimeMs("access$cleanSnsDraftDir", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
        k kVar3 = k.f290941a;
        ((t0) t0.f344539d).a(new j(sessionId));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager$triggerClean$1");
    }
}
