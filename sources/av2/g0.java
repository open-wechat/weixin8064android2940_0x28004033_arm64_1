package av2;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.plugin.downloader.model.i1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gx.p1;
import gx.r1;
import hx.k1;
import hx.q1;
import hx.t1;
import org.json.JSONException;
import rd5.t0;

/* loaded from: classes9.dex */
public class g0 implements k1, i1 {
    @Override // hx.k1
    public void P(int i16, long j16) {
        if (i16 == 9) {
            com.tencent.mm.plugin.game.model.b0 b0Var = com.tencent.mm.plugin.game.model.b0.f131794a;
            ((t0) t0.f344539d).k(new com.tencent.mm.plugin.game.model.y(j16), 500L, "onInstallFinish");
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) throws JSONException {
        com.tencent.mm.plugin.game.model.b0.b().c(j16, i16, z16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) throws JSONException {
        com.tencent.mm.plugin.game.model.b0 b0VarB = com.tencent.mm.plugin.game.model.b0.b();
        b0VarB.getClass();
        m2.j("MicroMsg.GameDownloadEventBus", "onTaskFinished, path = %s, fileExists = %b", str, Boolean.valueOf(w6.k(str)));
        if (!x8.K0(str) && w6.k(str)) {
            b0VarB.a(j16, 3);
            if (z16) {
                ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
                if (aVarC != null) {
                    td0.a.a().c(aVarC.field_appId, 5, 0, null, null);
                }
            }
            b0VarB.d(j16);
            b0VarB.f(j16);
            return;
        }
        ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
        os1.a aVarC2 = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC2 != null) {
            aVarC2.field_status = 4;
            aVarC2.field_errCode = 805;
            ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC2);
        }
        b0VarB.c(j16, 805, z16);
        if (aVarC2 != null) {
            t1 t1Var = (t1) bv4.n0.c(t1.class);
            String str2 = aVarC2.field_appId;
            ((r1) t1Var).getClass();
            ns1.b.d(str2, 9L, 1L);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
        com.tencent.mm.plugin.game.model.b0.b().getClass();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
        com.tencent.mm.plugin.game.model.b0.b().a(j16, 6);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        com.tencent.mm.plugin.game.model.b0.b().a(j16, 7);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        com.tencent.mm.plugin.game.model.b0.b().a(j16, 2);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        com.tencent.mm.plugin.game.model.b0 b0VarB = com.tencent.mm.plugin.game.model.b0.b();
        b0VarB.a(j16, 1);
        b0VarB.f(j16);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        com.tencent.mm.plugin.game.model.b0 b0VarB = com.tencent.mm.plugin.game.model.b0.b();
        b0VarB.a(j16, 4);
        ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC != null) {
            Context context = a3.f181960a;
            String str = aVarC.field_appId;
            SharedPreferences sharedPreferences = context.getSharedPreferences("game_center_pref", 0);
            String string = sharedPreferences.getString("download_app_id_time_map", "");
            if (!x8.K0(string) && string.contains(str)) {
                String str2 = new String();
                String[] strArrSplit = string.split(",");
                for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                    String str3 = strArrSplit[i16];
                    if (!str3.contains(str)) {
                        str2 = i16 == strArrSplit.length - 1 ? str2 + str3 : str2 + str3 + ",";
                    }
                }
                sharedPreferences.edit().putString("download_app_id_time_map", str2).apply();
            }
        }
        b0VarB.f(j16);
    }
}
