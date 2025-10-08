package u33;

import bv4.n0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.downloader.model.t0;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$MagicPkgScene;
import com.tencent.mm.sdk.platformtools.m2;
import gx.v1;
import hj1.q;
import j23.g0;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public enum i {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f369575d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final Map f369576e = new ConcurrentHashMap();

    i() {
        g gVar = new g(this);
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        r0.i().a(gVar);
    }

    public void a(q qVar, WxaMagicPkgInfo wxaMagicPkgInfo, String str, g0 g0Var) {
        WxaMagicPkgInfo wxaMagicPkgInfo2 = new WxaMagicPkgInfo();
        if (wxaMagicPkgInfo == null) {
            wxaMagicPkgInfo2.f139145d = str;
            wxaMagicPkgInfo2.f139152n = "default";
            IMagicBrushMonitor$MagicPkgScene scene = IMagicBrushMonitor$MagicPkgScene.Download;
            o.g(scene, "scene");
            ((y33.i) n0.c(y33.i.class)).pf(str, wxaMagicPkgInfo2.f139152n, wxaMagicPkgInfo2.f139153o, wxaMagicPkgInfo2.f139147f, 0, scene, 0, 0);
        } else {
            String str2 = wxaMagicPkgInfo.f139145d;
            IMagicBrushMonitor$MagicPkgScene scene2 = IMagicBrushMonitor$MagicPkgScene.Download;
            o.g(scene2, "scene");
            ((y33.i) n0.c(y33.i.class)).pf(str2, wxaMagicPkgInfo.f139152n, wxaMagicPkgInfo.f139153o, wxaMagicPkgInfo.f139147f, 0, scene2, 0, 0);
        }
        t0 t0Var = new t0(null);
        t0Var.f91793g = str;
        t0Var.f91787a = qVar.f262091d;
        t0Var.f91790d = qVar.f262092e;
        t0Var.f91792f = 2;
        t0Var.f91796j = false;
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        long jB = r0.i().b(t0Var);
        ((ConcurrentHashMap) this.f369576e).put(Long.valueOf(jB), new h(this, "downloadMagicPkg", qVar, wxaMagicPkgInfo != null ? wxaMagicPkgInfo : wxaMagicPkgInfo2, g0Var));
        this.f369575d.add(Long.valueOf(jB));
        m2.j("MicroMsg.MagicPkgDownloadPkg", "downloadMagicPkg:taskId:%s", Long.valueOf(jB));
    }
}
