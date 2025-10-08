package q44;

import ah0.v;
import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wechat.aff.status.StatusXmlParseManager;
import gf5.e80;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.x0;
import r44.f0;
import r44.t;
import r44.u;
import rd5.t0;

@cv4.b(dependencies = {y20.i.class})
/* loaded from: classes10.dex */
public final class k extends w {

    /* renamed from: d */
    public volatile boolean f333097d;

    /* renamed from: e */
    public final CopyOnWriteArrayList f333098e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public c54.c f333099f;

    public final void aa(di5.a task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (this.f333097d) {
            task.invoke();
            return;
        }
        boolean z16 = x8.f182599a;
        c4.b(true);
        this.f333098e.add(task);
    }

    public final void da(String str, String str2) {
        StringBuilder sb6 = new StringBuilder("updateTextStatusModelDataByCgiData >> ");
        sb6.append(str == null || str.length() == 0);
        sb6.append(' ');
        sb6.append(str2);
        m2.j("MicroMsg.TextStatus.PluginTextStatus", sb6.toString(), null);
        if (!(str2 == null || str2.length() == 0)) {
            if (!(str == null || str.length() == 0)) {
                e80 e80VarDealCgiStatusModelData = StatusXmlParseManager.getInstance().dealCgiStatusModelData(str, str2);
                m2.j("MicroMsg.TextStatus.PluginTextStatus", "updateTextStatusModelDataByCgiData >> " + str2 + ' ' + e80VarDealCgiStatusModelData.f239572d + ' ' + e80VarDealCgiStatusModelData.f239573e, null);
                return;
            }
        }
        m2.j("MicroMsg.TextStatus.PluginTextStatus", "updateTextStatusModelDataByCgiData >> data invalid", null);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.TextStatus.PluginTextStatus", "onAccountInitialized: ready", null);
        u uVar = u.f342021a;
        if (u.f342023c) {
            m2.j("MicroMsg.StatusAffDBTransfer", "transferToAffDB: ready", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zG = uVar.g();
            boolean zF = uVar.f();
            if (zG && zF) {
                m2.j("MicroMsg.StatusAffDBTransfer", "transferToAffDB: skip", null);
                uVar.i();
            } else {
                int iM = u.f342022b.m(uVar.d());
                u.f342026f = iM;
                if (iM >= uVar.e()) {
                    m2.j("MicroMsg.StatusAffDBTransfer", "transferToAffDB: reach maxTryCount:" + uVar.e(), null);
                    f64.o.f226133a.l(3L, (122 & 2) != 0 ? null : null, (122 & 4) != 0 ? null : Integer.valueOf(u.f342026f), (122 & 8) != 0 ? null : null, (122 & 16) != 0 ? null : null, (122 & 32) != 0 ? null : null, (122 & 64) != 0 ? null : null);
                    uVar.i();
                } else {
                    ((b3) kotlinx.coroutines.l.d((x0) ((oh5.n) u.f342027g).getValue(), null, null, new t(zG, zF, null), 3, null)).N(new r44.l(jCurrentTimeMillis));
                }
            }
        } else {
            m2.j("MicroMsg.StatusAffDBTransfer", "transferToAffDB: unable", null);
            uVar.i();
        }
        this.f333097d = true;
        v.V(new i(this));
        d64.j jVar = d64.j.f208434a;
        ((t0) t0.f344539d).g(d64.e.f208430d);
        v.N("TextStatusThread", j.f333096d);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.TextStatus.PluginTextStatus", "onAccountRelease", null);
        p64.i.a().M();
        this.f333097d = false;
        this.f333098e.clear();
        f0.f341985a.a().close();
        ((nl1.d) ((ol1.u) n0.c(ol1.u.class))).aa(9);
    }
}
