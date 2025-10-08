package np3;

import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.support.CancellationSignal;
import dz0.ua;
import hm.k0;
import iw1.e0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import nt0.g9;
import nt0.g9$$a;
import nt0.kc;
import nt0.m9;
import nt0.q1;
import nt0.w1;
import r53.i3;
import r53.s3;
import rd5.t0;
import rg0.j1;
import vj.a8;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f313293d;

    public l(m mVar) {
        this.f313293d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        List listQ = ((u1) ((i3) j1.s(i3.class))).ga().q(null);
        ArrayList arrayList = (ArrayList) listQ;
        if (arrayList.size() > 0) {
            List listE = q1.e(listQ);
            if (listE != null) {
                int i16 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) listE;
                    if (i16 >= arrayList2.size()) {
                        break;
                    }
                    if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                        qo4.q1 q1VarA = hp3.g.a();
                        String str = (String) arrayList.get(i16);
                        ((f7) q1VarA).getClass();
                        com.tencent.mm.modelgetchatroommsg.f.d().b(str);
                    }
                    i16++;
                }
            }
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                m2.j("MicroMsg.SettingChattingResetHelper", "doResetChatHistory >> delete history: %s", arrayList.get(i17));
                ((ua) ((a8) n0.c(a8.class))).da((String) arrayList.get(i17));
            }
        }
        ((k0) ((s3) n0.c(s3.class))).da();
        if (vs4.c.a() || ((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_sync_delete_message", "1").equals("1")) {
            j jVar = new j(this);
            CancellationSignal cancellationSignal = this.f313293d.f313297d;
            Map map = g9.f314231b;
            ((t0) t0.f344539d).a(new g9$$a(jVar, kc.c(), cancellationSignal));
        } else {
            k kVar = new k(this);
            Map map2 = g9.f314231b;
            long jC = kc.c();
            r4.E("LATEST_STORAGE_DATA", j1.b().h(), 1).putLong("latest_clean_chat_log_time", System.currentTimeMillis());
            ot4.d.b(new m9(jC, kVar), "deleteAllMsg");
        }
        p90.j jVar2 = (p90.j) n0.c(p90.j.class);
        String str2 = "" + (System.currentTimeMillis() / 1000);
        ((o90.e) jVar2).getClass();
        HashSet hashSet = h1.f67197g;
        m2.j("MicroMsg.NetSceneStatusNotify", "enterSessionFunction %s %s %s", 9, "clearAllMsg", str2);
        if (h1.K()) {
            j1.n().f345592b.g(new h1(w1.s(), 9, "clearAllMsg", str2));
        }
    }
}
