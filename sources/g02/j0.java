package g02;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import vz1.d2;
import vz1.g4;
import vz1.r3;
import wq4.am0;
import wq4.rd;

/* loaded from: classes4.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f234608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f234609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f234610f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.q f234611g;

    public j0(String str, String str2, k0 k0Var, di5.q qVar) {
        this.f234608d = str;
        this.f234609e = str2;
        this.f234610f = k0Var;
        this.f234611g = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3VarTa = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta();
        String str = this.f234608d;
        d2 d2VarW6 = r3VarTa.w6(str);
        if (d2VarW6 == null) {
            return;
        }
        rd rdVar = new rd();
        rdVar.f408965d = 1;
        am0 am0Var = new am0();
        am0Var.f394894d = str;
        am0Var.f394895e = d2VarW6.field_type;
        String str2 = this.f234609e;
        am0Var.f394896f = str2;
        rdVar.f408966e.add(am0Var);
        m2.j("MicroMsg.Fav.FavDeleteService", "[deleteBySourceId] do, sourceId = " + str + ", type = " + d2VarW6.field_type + ", ctx = " + str2, null);
        LifecycleScope lifecycleScopeFa = this.f234610f.f372752d.fa();
        if (lifecycleScopeFa != null) {
            us4.i.d(lifecycleScopeFa, null, new i0(rdVar, this.f234611g, d2VarW6, null), 1, null);
        }
    }
}
