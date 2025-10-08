package uy2;

import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.m2;
import wk.v;
import wk.w;

/* loaded from: classes13.dex */
public class h {

    /* renamed from: a */
    public w f376894a = null;

    /* renamed from: b */
    public final Object f376895b = new Object();

    /* renamed from: d */
    public boolean f376897d = false;

    /* renamed from: e */
    public boolean f376898e = true;

    /* renamed from: f */
    public final v f376899f = new e(this);

    /* renamed from: c */
    public boolean f376896c = false;

    public static void a(h hVar) {
        hVar.getClass();
        w wVar = new w(v2protocal.f166766c2, 1, 6);
        hVar.f376894a = wVar;
        wVar.g(20);
        hVar.f376894a.j(true);
        hVar.f376894a.f(true);
        w wVar2 = hVar.f376894a;
        wVar2.f392685m = -19;
        wVar2.h(1, false);
        hVar.f376894a.i(true);
        w wVar3 = hVar.f376894a;
        wVar3.f392697y = hVar.f376899f;
        if (wVar3.k()) {
            hVar.f376894a.n(hVar.f376897d);
            return;
        }
        m2.e("MicroMsg.IPCallRecorder", "start record failed", null);
        if (hVar.f376894a.f392673a != 13) {
            vy2.d dVarCa = r.Ca();
            if (dVarCa.F == 0) {
                dVarCa.F = 1;
            }
        }
    }

    public void b(boolean z16) {
        w wVar;
        m2.j("MicroMsg.IPCallRecorder", "setMute: %b", Boolean.valueOf(z16));
        if (this.f376896c && (wVar = this.f376894a) != null) {
            wVar.n(z16);
        }
        this.f376897d = z16;
    }
}
