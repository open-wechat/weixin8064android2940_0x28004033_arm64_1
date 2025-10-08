package sy2;

import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.plugin.ipcall.ui.l6;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.e;
import mf1.i;
import nf1.f;
import uy2.c;
import uy2.h;

/* loaded from: classes13.dex */
public final class b extends i {

    /* renamed from: k, reason: collision with root package name */
    public a f359547k;

    /* renamed from: l, reason: collision with root package name */
    public final c f359548l;

    /* renamed from: m, reason: collision with root package name */
    public final h f359549m;

    /* renamed from: n, reason: collision with root package name */
    public final e f359550n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f359551o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f359552p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f359553q;

    public b() {
        e eVar = new e(a3.f181960a);
        this.f359550n = eVar;
        h();
        eVar.b();
        this.f359548l = new c(this);
        this.f359549m = new h();
        f.f310832h.h(this, "ipcall");
    }

    @Override // mf1.h, jt.u0
    public void a(boolean z16) throws IllegalStateException {
        c cVar = this.f359548l;
        if (cVar != null) {
            m2.j("MicroMsg.IPCallAudioPlayer", "setSpeakerPhoneOn, old isSpeakerPhoneOn: %b, new isSpeakerPhoneOn: %b", Boolean.valueOf(cVar.f376883d), Boolean.valueOf(z16));
            cVar.f376884e.z(z16);
            v2protocal v2protocalVar = r.ma().f387172a;
            int iE = z16 ? v2protocalVar.E(401) : v2protocalVar.E(402);
            if (iE < 0) {
                m2.e("MicroMsg.IPCallEngineManager", "setSpeakerPhoneOn, failed, ret: %d", Integer.valueOf(iE));
            }
            if (z16 != cVar.f376883d) {
                cVar.f376883d = z16;
                com.tencent.mm.plugin.voip.model.e eVar = cVar.f376880a;
                if (eVar != null && eVar.f166357a) {
                    eVar.j(z16);
                }
            }
        }
        this.f359551o = m();
    }

    @Override // mf1.h
    public void n(int i16) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        super.n(i16);
        switch (i16) {
            case 1:
            case 3:
            case 6:
            case 7:
                if (!l(3) && (aVar = this.f359547k) != null) {
                    ((l6) aVar).d(false);
                    break;
                }
                break;
            case 2:
                if (f.f310832h.i() && (aVar2 = this.f359547k) != null && aVar2 != null) {
                    ((l6) aVar2).d(true);
                    break;
                }
                break;
            case 8:
                m2.j("MicroMsg.IPCallAudioManager", "onHeadsetPlug connected", null);
                if (!l(4) && (aVar3 = this.f359547k) != null) {
                    ((l6) aVar3).e(true);
                    break;
                }
                break;
            case 9:
                m2.j("MicroMsg.IPCallAudioManager", "onHeadsetPlug disconnect", null);
                if (!l(4) && (aVar4 = this.f359547k) != null) {
                    ((l6) aVar4).e(false);
                    break;
                }
                break;
        }
    }
}
