package u33;

import bv4.n0;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$MagicPkgScene;
import com.tencent.mm.sdk.platformtools.m2;
import j23.g0;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes8.dex */
public class g implements g1 {

    /* renamed from: d */
    public final /* synthetic */ i f369569d;

    public g(i iVar) {
        this.f369569d = iVar;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        i iVar = this.f369569d;
        if (iVar.f369575d.contains(Long.valueOf(j16))) {
            m2.e("MicroMsg.MagicPkgDownloadPkg", "down fail, id:%d,errCode:%d", Long.valueOf(j16), Integer.valueOf(i16));
            h hVar = (h) ((ConcurrentHashMap) iVar.f369576e).get(Long.valueOf(j16));
            g0 g0Var = hVar.f369571b;
            if (g0Var != null) {
                g0Var.K("download fail");
            }
            WxaMagicPkgInfo wxaMagicPkgInfo = hVar.f369572c;
            String str = wxaMagicPkgInfo != null ? wxaMagicPkgInfo.f139145d : null;
            IMagicBrushMonitor$MagicPkgScene scene = IMagicBrushMonitor$MagicPkgScene.Download;
            o.g(scene, "scene");
            ((y33.i) n0.c(y33.i.class)).pf(str, wxaMagicPkgInfo != null ? wxaMagicPkgInfo.f139152n : null, wxaMagicPkgInfo != null ? wxaMagicPkgInfo.f139153o : null, wxaMagicPkgInfo != null ? wxaMagicPkgInfo.f139147f : null, 0, scene, 2, 10000);
            iVar.f369575d.remove(Long.valueOf(j16));
            ((ConcurrentHashMap) iVar.f369576e).remove(Long.valueOf(j16));
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        if (this.f369569d.f369575d.contains(Long.valueOf(j16))) {
            m2.j("MicroMsg.MagicPkgDownloadPkg", "onTaskFinished id:%s savedFilePath:%s", Long.valueOf(j16), str);
            h hVar = (h) ((ConcurrentHashMap) this.f369569d.f369576e).get(Long.valueOf(j16));
            ((t0) t0.f344539d).h(new f(this, hVar, j16, str), "MagicPkgDownloadPkg");
            this.f369569d.f369575d.remove(Long.valueOf(j16));
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        if (this.f369569d.f369575d.contains(Long.valueOf(j16))) {
            m2.j("MicroMsg.MagicPkgDownloadPkg", "onTaskStarted id:%s savedFilePath:%s", Long.valueOf(j16), str);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        i iVar = this.f369569d;
        iVar.f369575d.remove(Long.valueOf(j16));
        ((ConcurrentHashMap) iVar.f369576e).remove(Long.valueOf(j16));
    }
}
