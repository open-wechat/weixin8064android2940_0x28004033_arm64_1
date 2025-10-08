package gp1;

import com.tencent.mm.plugin.collect.reward.ui.o;
import com.tencent.mm.plugin.collect.reward.ui.p;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import dm.g;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f255131d;

    /* renamed from: e */
    public final /* synthetic */ g f255132e;

    /* renamed from: f */
    public final /* synthetic */ int f255133f;

    /* renamed from: g */
    public final /* synthetic */ c f255134g;

    public a(c cVar, String str, g gVar, int i16) {
        this.f255134g = cVar;
        this.f255131d = str;
        this.f255132e = gVar;
        this.f255133f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f255134g;
        HashMap map = (HashMap) cVar.f255136d;
        String str = this.f255131d;
        b bVar = (b) map.get(str);
        if (bVar == null) {
            m2.s("MicroMsg.QrRewardCdnDownloadHelper", "no callback", null);
            return;
        }
        g gVar = this.f255132e;
        if (gVar != null) {
            int i16 = gVar.field_retCode;
            p pVar = (p) bVar;
            int i17 = this.f255133f;
            m2.j("MicroMsg.QrRewardMainUI", "callback ret: %s, %s, %s", str, Integer.valueOf(i17), Integer.valueOf(i16));
            if (i17 == 0 && i16 == 0) {
                x3.h(new o(pVar));
            }
            ((HashMap) cVar.f255136d).remove(str);
            if (gVar.field_retCode == 0) {
                g0.INSTANCE.idkeyStat(724L, 8L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(724L, 9L, 1L, false);
            }
        }
    }
}
