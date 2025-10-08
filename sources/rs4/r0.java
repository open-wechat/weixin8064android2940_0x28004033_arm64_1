package rs4;

import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sandbox.updater.Updater;
import com.tencent.mm.sandbox.updater.UpdaterService;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.Map;
import rg0.j1;
import wq4.qd3;
import wq4.rd3;

/* loaded from: classes9.dex */
public class r0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.network.s f349322d;

    /* renamed from: e */
    public final /* synthetic */ s0 f349323e;

    public r0(s0 s0Var, com.tencent.mm.network.s sVar) {
        this.f349323e = s0Var;
        this.f349322d = sVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Map mapC;
        s1 s1Var = j1.n().f345592b;
        s0 s0Var = this.f349323e;
        s1Var.s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, s0Var.f349327b.f181847m);
        s0Var.f349327b.f181847m = null;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.modelbase.o oVar = ((com.tencent.mm.modelsimple.q0) n1Var).f67253d;
            long jU = 0;
            if (((qd3) oVar.f66620a.f66594a).f408212d == 0) {
                String str2 = ((rd3) oVar.f66621b.f66604a).f408974d;
                if (!x8.K0(str2) && (mapC = da.c(str2, "resourcecontrolinfo", null)) != null) {
                    String str3 = (String) mapC.get(".resourcecontrolinfo.enableupdate");
                    String str4 = (String) mapC.get(".resourcecontrolinfo.expiredtime");
                    m2.j("MicroMsg.NetSceneGetResourceControlInfo", "summerupdate getDisableUpdateTime values[%s]", mapC);
                    if (x8.O(str3, 1) == 0) {
                        jU = x8.U(str4, 0L);
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (jU > jCurrentTimeMillis) {
                m2.j("MicroMsg.Updater", "summerupdate checkcontrol time[%d] > now[%d] control not auto download and ret", Long.valueOf(jU), Long.valueOf(jCurrentTimeMillis));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 0L, 1L, true);
                return;
            }
        }
        m2.j("MicroMsg.Updater", "summerupdate gonna start UpdaterService after checkcontrol", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 59L, 1L, true);
        Intent intent = new Intent(s0Var.f349327b.getContext(), (Class<?>) UpdaterService.class);
        Updater.a(s0Var.f349327b, intent, this.f349322d, s0Var.f349326a);
        intent.putExtra("intent_extra_run_in_foreground", true);
        intent.putExtra("intent_extra_download_mode", 2);
        gu4.f0.e(intent, "sandbox", true, oq4.l.e("sandbox"));
    }
}
