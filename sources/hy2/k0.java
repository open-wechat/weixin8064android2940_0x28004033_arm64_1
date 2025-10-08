package hy2;

import android.widget.Toast;
import com.tencent.mm.plugin.hp.mmdiff.MMDiffPatchResultService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class k0 implements gy2.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f265655a;

    public k0(d0 d0Var) {
        this.f265655a = d0Var;
    }

    @Override // gy2.j
    public void a(gy2.b bVar) {
        MMDiffPatchResultService.f133930f = null;
        if (bVar != null) {
            m2.j("Tinker.SyncResponseProcessor", "HdiffApk, onPatchResult, result.isSuccess = %s, result = %s", Boolean.valueOf(bVar.f257031d), bVar);
        } else {
            m2.j("Tinker.SyncResponseProcessor", "HdiffApk, onPatchResult, result.isnull.", null);
        }
        d0 d0Var = this.f265655a;
        ly2.e.d(d0Var.f265627d, bVar.f257032e);
        ly2.e.u();
        ly2.e.e();
        m2.j("Tinker.SyncResponseProcessor", "HdiffApk merge finish. auto", null);
        if (!bVar.f257031d) {
            if (d0Var.f265629f) {
                Toast.makeText(a3.f181960a, "merge patch fail", 1).show();
                return;
            }
            return;
        }
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_upgrade_force_show_notifyupdate_ready, 0) == 1;
        m2.j("Tinker.SyncResponseProcessor", "HdiffApk merge finish. notifyExptKeyChange, isForceAutoMergeNotify = %s.", Boolean.valueOf(z16));
        if (z16) {
            fy2.a.e("mmdiff_apk_has_ready", 0, 4);
        }
        if (d0Var.f265629f) {
            Toast.makeText(a3.f181960a, "merge patch success, Switch wechat from background to foreground.", 1).show();
        }
    }
}
