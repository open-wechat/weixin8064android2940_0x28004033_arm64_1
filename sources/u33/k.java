package u33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.plugin.magicbrush.g6;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$MagicPkgScene;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import hj1.p;
import hj1.q;
import j23.g0;
import l23.z;

/* loaded from: classes8.dex */
public class k implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f369580a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaMagicPkgInfo f369581b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f369582c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f369583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f369584e;

    public k(j jVar, String str, WxaMagicPkgInfo wxaMagicPkgInfo, boolean z16, g0 g0Var) {
        this.f369584e = jVar;
        this.f369580a = str;
        this.f369581b = wxaMagicPkgInfo;
        this.f369582c = z16;
        this.f369583d = g0Var;
    }

    @Override // hj1.p
    public void a(q qVar) {
        this.f369584e.getClass();
        j23.p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgSyncSTORAGE", null);
        String str = this.f369580a;
        if (pVarAa != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            z zVarG = ((z33.e) pVarAa).g("MagicPkgIntervalTime" + str, String.valueOf(jCurrentTimeMillis), "String");
            m2.j("MicroMsg.MagicPkgLogic", "pkg:%s,set interval time:%d,errNo:%d,errMsg:%s", str, Long.valueOf(jCurrentTimeMillis), Integer.valueOf(zVarG.f295377a), zVarG.f295378b);
        } else {
            m2.e("MicroMsg.MagicPkgLogic", "pkg:%s,set interval time fail mmkv is nil", str);
        }
        boolean zK0 = x8.K0(qVar.f262091d);
        g0 g0Var = this.f369583d;
        WxaMagicPkgInfo wxaMagicPkgInfo = this.f369581b;
        if (zK0) {
            m2.j("MicroMsg.MagicPkgLogic", "checkMagicPkgWithBoots, url is null, lowerPkgId:" + str, null);
            if (g0Var != null) {
                if (wxaMagicPkgInfo != null) {
                    g0Var.L(wxaMagicPkgInfo);
                } else {
                    g0Var.K("url is nil");
                }
            }
            this.f369584e.n(this.f369580a, this.f369581b, 0, IMagicBrushMonitor$MagicPkgScene.Check, 2, 10000, this.f369582c);
            return;
        }
        if (wxaMagicPkgInfo != null && !x8.K0(wxaMagicPkgInfo.f139153o) && !x8.K0(qVar.f262099l) && x8.O(wxaMagicPkgInfo.f139153o, 0) >= x8.O(qVar.f262099l, 0)) {
            m2.j("MicroMsg.MagicPkgLogic", "checkMagicPkgWithBoots, pkgId:%s,patchId:%s,cur version:%s big than svr version:%s", qVar.f262097j, qVar.f262093f, wxaMagicPkgInfo.f139153o, qVar.f262099l);
            this.f369584e.n(this.f369580a, this.f369581b, 0, IMagicBrushMonitor$MagicPkgScene.Check, 2, CodecError.CONFIG_SURFACE_NULL, this.f369582c);
            if (g0Var != null) {
                g0Var.K("cur version big than svr version");
                return;
            }
            return;
        }
        m2.j("MicroMsg.MagicPkgLogic", "start to download magicpkg:%s,patchid:%s,url:%s", qVar.f262097j, qVar.f262093f, qVar.f262091d);
        i.INSTANCE.a(qVar, wxaMagicPkgInfo, str, g0Var);
        this.f369584e.n(this.f369580a, this.f369581b, 0, IMagicBrushMonitor$MagicPkgScene.Check, 1, 0, this.f369582c);
        if (str.equalsIgnoreCase("MagicPkgConfig".toLowerCase())) {
            e.a().getClass();
            e.f369564b = true;
        }
    }
}
