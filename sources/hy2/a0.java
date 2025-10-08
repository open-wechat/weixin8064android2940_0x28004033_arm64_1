package hy2;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.app.q6;
import com.tencent.mm.app.r6;
import com.tencent.mm.plugin.hp.model.TinkerBootsActivateListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.Calendar;
import java.util.Random;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class a0 extends bv4.w {

    /* renamed from: d */
    public boolean f265620d = true;

    /* renamed from: e */
    public final TinkerBootsActivateListener f265621e = new TinkerBootsActivateListener();

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        this.f265621e.alive();
        ky2.z.b(a3.f181960a);
        try {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_TINKER_BOOTS_CHECK_LAST_TIME_LONG;
            long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue >= 3600000) {
                int i16 = Calendar.getInstance().get(11);
                m2.j("Tinker.SubCoreHotpatch", "try to fetch patch update hour %d ", Integer.valueOf(i16));
                if (i16 == 0) {
                    int iNextInt = new Random().nextInt(60);
                    jCurrentTimeMillis = (jCurrentTimeMillis - (a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).getInt("check_tinker_update_interval", 12) * 3600000)) + (iNextInt * 60000);
                    j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis));
                    m2.j("Tinker.SubCoreHotpatch", "try to fetch patch update after %d minute currentTime %s lastUpdate %s", Integer.valueOf(iNextInt), Long.valueOf(jCurrentTimeMillis), Long.valueOf(jLongValue));
                } else {
                    kg5.b.e().a(true);
                    j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis));
                    m2.j("Tinker.SubCoreHotpatch", "try to fetch patch update true when onAccountPostReset. current:%d lastUpdate:%d", Long.valueOf(System.currentTimeMillis()), Long.valueOf(jLongValue));
                }
            } else {
                kg5.b.e().a(this.f265620d);
                m2.j("Tinker.SubCoreHotpatch", "try to fetch patch update false when onAccountPostReset.", null);
            }
            this.f265621e.getClass();
            TinkerBootsActivateListener.f133933d = jCurrentTimeMillis;
        } catch (Exception e16) {
            m2.n("Tinker.SubCoreHotpatch", e16, "", new Object[0]);
        }
        if (a3.u()) {
            return;
        }
        r6 r6Var = q6.f51146a;
        synchronized (r6Var) {
            if (!r6Var.f51154b) {
                m2.s("MicroMsg.TinkerEnsuranceOnFault", "[!] Uninitialized or install failed, reportStats will be ignored.", null);
                return;
            }
            SharedPreferences sharedPreferences = r6Var.f51153a.getApplication().getSharedPreferences("tinker_ensurance_info", 4);
            if (!r6Var.d() && r6Var.e()) {
                ql3.f.INSTANCE.idkeyStat(338L, 231L, 1L, false);
                sharedPreferences.edit().putInt(vj0.a.f383343c + "_clean_patch_reported", 1).apply();
            }
            if (!r6Var.c() && !r6Var.a()) {
                ql3.f.INSTANCE.idkeyStat(338L, 232L, 1L, false);
                sharedPreferences.edit().putInt(vj0.a.f383343c + "_block_apply_patch_reported", 1).apply();
            }
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        this.f265621e.dead();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        so4.b.b(new p0(), "//tinker");
    }
}
