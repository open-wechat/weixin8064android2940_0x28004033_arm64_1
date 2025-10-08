package xl3;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import y64.v;

/* loaded from: classes9.dex */
public final class o extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f424731d;

    /* renamed from: e, reason: collision with root package name */
    public final i2 f424732e;

    /* renamed from: f, reason: collision with root package name */
    public final e3 f424733f;

    /* renamed from: g, reason: collision with root package name */
    public final i2 f424734g;

    /* renamed from: h, reason: collision with root package name */
    public final e3 f424735h;

    /* renamed from: i, reason: collision with root package name */
    public long f424736i;

    /* renamed from: m, reason: collision with root package name */
    public v f424737m;

    /* renamed from: n, reason: collision with root package name */
    public ua4.b f424738n;

    /* renamed from: o, reason: collision with root package name */
    public cm3.i f424739o;

    /* renamed from: p, reason: collision with root package name */
    public q2 f424740p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f424741q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f424742r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f424743s;

    public o(x0 lifeCycleScope) {
        kotlin.jvm.internal.o.g(lifeCycleScope, "lifeCycleScope");
        this.f424731d = lifeCycleScope;
        i2 i2VarA = h3.a(new e(0L, 3));
        this.f424732e = i2VarA;
        this.f424733f = i2VarA;
        i2 i2VarA2 = h3.a(new f(0L, null, 1));
        this.f424734g = i2VarA2;
        this.f424735h = i2VarA2;
    }

    public final void A3() {
        c7.a aVar;
        v vVar = this.f424737m;
        if (vVar != null) {
            try {
                vVar.R();
                v vVar2 = this.f424737m;
                if (vVar2 != null) {
                    y64.b.i(vVar2, null, 1, null);
                }
                v vVar3 = this.f424737m;
                if (vVar3 != null) {
                    vVar3.P();
                }
                ua4.b bVar = this.f424738n;
                if (bVar != null && (aVar = bVar.f371687a) != null) {
                    h7.f fVar = aVar.f19824b;
                    if (fVar != null) {
                        fVar.pause();
                    }
                    if (fVar != null) {
                        fVar.b();
                    }
                    if (fVar != null) {
                        fVar.release();
                    }
                }
                v vVar4 = this.f424737m;
                if (vVar4 != null) {
                    vVar4.recycle();
                }
                this.f424737m = null;
                m2.j("MicroMsg.RingtonePlayerFlow", "Player destroyed", null);
            } catch (Exception unused) {
            } catch (Throwable th6) {
                this.f424737m = null;
                throw th6;
            }
            this.f424737m = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B3(cm3.i r12) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl3.o.B3(cm3.i):void");
    }

    public final void C3(cm3.i iVar, long j16, boolean z16, boolean z17, boolean z18) {
        StringBuilder sb6 = new StringBuilder("requestPlayFlow, id:");
        sb6.append(j16);
        sb6.append(", play:");
        sb6.append(z16);
        sb6.append(", withVibrate:");
        sb6.append(z17);
        sb6.append(", info:");
        sb6.append(iVar != null ? iVar.f25276a : null);
        m2.j("MicroMsg.RingtonePlayerFlow", sb6.toString(), null);
        this.f424741q = z17;
        this.f424742r = z18;
        ((g3) this.f424734g).i(new f(j16, iVar, z16 ? 2 : 3));
    }

    public final void D3() {
        m2.j("MicroMsg.RingtonePlayerFlow", "requestStopPlay", null);
        E3();
        ((g3) this.f424734g).i(new f(0L, null, 3));
    }

    public final void E3() {
        c7.a aVar;
        StringBuilder sb6 = new StringBuilder("stop play sync id is");
        sb6.append(this.f424736i);
        sb6.append(" and ");
        cm3.i iVar = this.f424739o;
        sb6.append(iVar != null ? iVar.n() : null);
        m2.j("MicroMsg.RingtonePlayerFlow", sb6.toString(), null);
        v vVar = this.f424737m;
        if (vVar != null) {
            vVar.f432474q = null;
            vVar.s();
        }
        v vVar2 = this.f424737m;
        if (vVar2 != null) {
            vVar2.f432478u = null;
        }
        if (vVar2 != null) {
            vVar2.D(null);
        }
        ua4.b bVar = this.f424738n;
        if (bVar != null && (aVar = bVar.f371687a) != null) {
            h7.f fVar = aVar.f19824b;
            if (fVar != null) {
                fVar.pause();
            }
            if (fVar != null) {
                fVar.b();
            }
            if (fVar != null) {
                fVar.release();
            }
        }
        v vVar3 = this.f424737m;
        if (vVar3 != null) {
            vVar3.R();
        }
        v vVar4 = this.f424737m;
        if (vVar4 != null) {
            y64.b.i(vVar4, null, 1, null);
        }
        v vVar5 = this.f424737m;
        if (vVar5 != null) {
            vVar5.stop();
        }
        v vVar6 = this.f424737m;
        if (vVar6 != null) {
            vVar6.recycle();
        }
    }
}
