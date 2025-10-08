package n04;

import aw0.b3;
import aw0.t2;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.n7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class x implements t64.p {

    /* renamed from: a, reason: collision with root package name */
    public final q84 f308054a;

    /* renamed from: b, reason: collision with root package name */
    public final int f308055b;

    /* renamed from: c, reason: collision with root package name */
    public final String f308056c;

    /* renamed from: d, reason: collision with root package name */
    public final int f308057d;

    public x(q84 media, int i16, String localId) {
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(localId, "localId");
        this.f308054a = media;
        this.f308055b = i16;
        this.f308056c = localId;
        this.f308057d = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsVideoFullDownloadPercent", 101);
        m2.j("MicroMsg.SnsVideoCommonDownloadTask", "createTime=" + i16 + ", localId=" + localId + ", createTime=" + i16 + ", needFinish=" + d(), null);
    }

    @Override // t64.p
    public void a() {
        SnsMethodCalculate.markStartTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
    }

    @Override // t64.p
    public Long c() {
        SnsMethodCalculate.markStartTimeMs("getLocalMsgId", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        SnsMethodCalculate.markEndTimeMs("getLocalMsgId", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return null;
    }

    @Override // t64.p
    public int d() {
        SnsMethodCalculate.markStartTimeMs("getMinRemainPercent", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        SnsMethodCalculate.markEndTimeMs("getMinRemainPercent", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return this.f308057d;
    }

    @Override // t64.p
    public String e() {
        SnsMethodCalculate.markStartTimeMs("getFilename", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        String str = this.f308054a.F;
        SnsMethodCalculate.markEndTimeMs("getFilename", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return str;
    }

    @Override // t64.p
    public void f(int i16) {
        SnsMethodCalculate.markStartTimeMs("changeCdnTaskMode", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        SnsMethodCalculate.markEndTimeMs("changeCdnTaskMode", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
    }

    @Override // t64.p
    public boolean g() {
        SnsMethodCalculate.markStartTimeMs("isOriginVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        SnsMethodCalculate.markEndTimeMs("isOriginVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return false;
    }

    @Override // t64.p
    public long getLength() {
        SnsMethodCalculate.markStartTimeMs("getLength", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        q84 q84Var = this.f308054a;
        String str = q84Var.f408099d;
        String str2 = q84Var.U;
        String str3 = this.f308056c;
        t2 t2VarH = b3.h(str3, str, str2);
        if (t2VarH != null) {
            long j16 = t2VarH.f9976m;
            SnsMethodCalculate.markEndTimeMs("getLength", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
            return j16;
        }
        m2.s("MicroMsg.SnsVideoCommonDownloadTask", "Couldn't find video info for " + str3, null);
        SnsMethodCalculate.markEndTimeMs("getLength", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return 0L;
    }

    @Override // t64.p
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("isDownloading", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        boolean zS = l4.dd().s(this.f308054a, this.f308055b, this.f308056c);
        SnsMethodCalculate.markEndTimeMs("isDownloading", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return zS;
    }

    @Override // t64.p
    public String i() {
        SnsMethodCalculate.markStartTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        String strC = d7.c(this.f308055b, this.f308054a);
        SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return strC;
    }

    @Override // t64.p
    public boolean isFinished() {
        SnsMethodCalculate.markStartTimeMs("isFinished", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        String strI = d7.i(this.f308056c, this.f308054a);
        boolean z16 = !(strI == null || strI.length() == 0);
        SnsMethodCalculate.markEndTimeMs("isFinished", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return z16;
    }

    @Override // t64.p
    public String j() {
        SnsMethodCalculate.markStartTimeMs("getSavedPath", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        String strP = d7.p(this.f308054a);
        SnsMethodCalculate.markEndTimeMs("getSavedPath", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return strP;
    }

    @Override // t64.p
    public String k() {
        SnsMethodCalculate.markStartTimeMs("getDownloadFlag", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        SnsMethodCalculate.markEndTimeMs("getDownloadFlag", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return null;
    }

    @Override // t64.p
    public void l() {
        SnsMethodCalculate.markStartTimeMs("finishRemaining", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        m2.s("MicroMsg.SnsVideoCommonDownloadTask", "finishRemaining: savedPath=" + j() + ", mediaId=" + i(), null);
        l4.dd().m(this.f308054a, this.f308055b, this.f308056c, false, true, 36, i());
        SnsMethodCalculate.markEndTimeMs("finishRemaining", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
    }

    @Override // t64.p
    public boolean start() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        m2.j("MicroMsg.SnsVideoCommonDownloadTask", "start: savedPath=" + j() + ", mediaId=" + i(), null);
        String strJ = j();
        if (!(strJ == null || strJ.length() == 0)) {
            String strI = i();
            if (!(strI == null || strI.length() == 0)) {
                n7 n7VarDd = l4.dd();
                q84 q84Var = this.f308054a;
                int i16 = this.f308055b;
                String str = this.f308056c;
                SnsMethodCalculate.markStartTimeMs("getDownloadScene", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
                SnsMethodCalculate.markEndTimeMs("getDownloadScene", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
                n7VarDd.m(q84Var, i16, str, false, true, 40, i());
                SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        return false;
    }

    @Override // t64.p
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
        m2.s("MicroMsg.SnsVideoCommonDownloadTask", "stop: savedPath=" + j() + ", mediaId=" + i(), null);
        String strI = i();
        if (!(strI == null || strI.length() == 0)) {
            l4.dd().w(i(), null);
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.video.SnsVideoCommonDownloadTask");
    }
}
