package bs0;

import com.tencent.mm.sdk.platformtools.m2;
import ls0.m7;

/* loaded from: classes6.dex */
public final class l implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f17636d;

    public l(d0 d0Var) {
        this.f17636d = d0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        m7 m7Var = (m7) obj;
        m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "initView: recommend " + m7Var, null);
        if (m7Var.f299828b) {
            int iYa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_finder_maas_recomend_fallback_type, v55.y.RepairerConfig_Maas_FinderFallBack_Int, 0);
            m2.j("FinderMaasXConfigImpl", "finder fallback " + iYa, null);
            if (iYa == 1) {
                d0 d0Var = this.f17636d;
                kotlinx.coroutines.l.d(d0Var.getLifecycleScope(), null, null, new q(d0Var, null), 3, null);
            }
        }
    }
}
