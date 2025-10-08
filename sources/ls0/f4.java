package ls0;

import com.tencent.maas.MJMaasCore;

/* loaded from: classes6.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f4 f299578d = new f4();

    public f4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMaasCore.OnComplete it = (MJMaasCore.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MJMaasCore mJMaasCoreQ = g5.f299614a.q();
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_maas_cleanup_max_limit, 100000000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasAlbumTemplateGlobalConfig", "cleanupMaxLimit: " + iSa, null);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_maas_cleanup_min_limit, 100000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasAlbumTemplateGlobalConfig", "cleanupMinLimit: " + iSa2, null);
        mJMaasCoreQ.a(new MJMaasCore.ResourceCacheCleanupOptions(iSa, iSa2), it);
        return null;
    }
}
