package wd4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.model.e;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.plugin.voip_cs.model.g;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import mf1.n;
import mf1.o;
import nd4.d0;
import nf1.f;
import rd5.t0;
import vn.v1;
import wk.w;

/* loaded from: classes13.dex */
public final class c extends o {

    /* renamed from: k */
    public w f391261k;

    /* renamed from: l */
    public e f391262l;

    public c() {
        a aVar = a.f391260a;
        b bVar = new b();
        h();
        int i16 = v2protocal.f166766c2;
        w wVar = new w(i16, 1, 1);
        this.f391261k = wVar;
        wVar.g(20);
        w wVar2 = this.f391261k;
        if (wVar2 != null) {
            wVar2.j(true);
        }
        w wVar3 = this.f391261k;
        if (wVar3 != null) {
            wVar3.f(true);
        }
        w wVar4 = this.f391261k;
        if (wVar4 != null) {
            wVar4.h(1, false);
        }
        w wVar5 = this.f391261k;
        if (wVar5 != null) {
            wVar5.i(true);
        }
        w wVar6 = this.f391261k;
        if (wVar6 != null) {
            wVar6.f392697y = bVar;
        }
        e eVar = new e();
        this.f391262l = eVar;
        eVar.c(i16, 1, 20, 0);
        e eVar2 = this.f391262l;
        if (eVar2 != null) {
            eVar2.b(a3.f181960a, false);
        }
        e eVar3 = this.f391262l;
        if (eVar3 != null) {
            eVar3.f166373q = aVar;
        }
        f.f310832h.h(this, "voipcs");
    }

    public final void C(boolean z16) throws IllegalStateException {
        e eVar;
        e eVar2;
        m2.m("MicroMsg.cs.VoIPCsAudioManager", "enableSpeaker: " + z16, new Object[0]);
        boolean z17 = f.f310832h.i() ? false : z16;
        vn.c cVar = v1.f384935c;
        if (cVar.f384701a) {
            cVar.c();
            if (cVar.f384703b > 0 && (eVar2 = this.f391262l) != null) {
                eVar2.j(z17);
            }
        }
        if ((cVar.E > -1 || cVar.F > -1) && (eVar = this.f391262l) != null) {
            eVar.j(z16);
        }
        e eVar3 = this.f391262l;
        if (eVar3 != null) {
            ((t0) t0.f344539d).g(new n(this, eVar3.g()));
            B(z16, false);
            com.tencent.mm.plugin.voip_cs.model.a aVar = g.da().f444390a;
            int iE = z16 ? aVar.E(401) : aVar.E(402);
            if (iE < 0) {
                d0.a("MicroMsg.VoipCSEngine", "voipContext trySwitchSpeakerPhone ret:" + iE);
            }
        }
    }

    public final int D(boolean z16) {
        e eVar;
        nf1.e eVar2 = f.f310832h;
        if (eVar2.i()) {
            return eVar2.c();
        }
        if (z16) {
            return 2;
        }
        if (g.fa().f167207n == 2 || (eVar = this.f391262l) == null) {
            return 0;
        }
        return eVar.g();
    }

    public final void E() {
        if (k() || f.f310832h.i()) {
            q("voipcs", 4);
            C(false);
        } else {
            q("voipcs", 1);
            C(true);
        }
    }

    @Override // mf1.h
    public void n(int i16) throws IllegalStateException {
        super.n(i16);
        switch (i16) {
            case 1:
            case 3:
            case 6:
            case 7:
                p("voipcs");
                C(true);
                break;
            case 2:
                C(false);
                break;
            case 8:
                C(false);
                Context context = a3.f181960a;
                co.a.makeText(context, context.getString(R.string.kdg), 0).show();
                break;
            case 9:
                C(true);
                Context context2 = a3.f181960a;
                co.a.makeText(context2, context2.getString(R.string.kdh), 0).show();
                break;
        }
    }
}
