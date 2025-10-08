package bf;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class k0 implements tn5.a {

    /* renamed from: d */
    public final /* synthetic */ o0 f14921d;

    /* renamed from: e */
    public final /* synthetic */ m f14922e;

    public k0(o0 o0Var, m mVar) {
        this.f14921d = o0Var;
        this.f14922e = mVar;
    }

    @Override // tn5.a
    public final void call() {
        o0 o0Var = this.f14921d;
        o0Var.getClass();
        StringBuilder sb6 = new StringBuilder("handleBroadcast: ");
        m mVar = this.f14922e;
        sb6.append(mVar.f14925a.name());
        m2.j("MicroMsg.MediaCastController", sb6.toString(), null);
        int iOrdinal = mVar.f14925a.ordinal();
        t21.j jVar = t21.j.Stopped;
        e4 e4Var = o0Var.f14949i;
        e4 e4Var2 = o0Var.f14948h;
        j jVar2 = o0Var.f14942b;
        c1 c1Var = o0Var.f14945e;
        Object obj = mVar.f14926b;
        switch (iOrdinal) {
            case 5:
                c1Var.c().f360321e.f360333a = t21.j.Playing;
                u0 u0Var = new u0(c1Var);
                Iterator it = c1Var.f14867c.iterator();
                while (it.hasNext()) {
                    u0Var.invoke(it.next());
                }
                Iterator it5 = c1Var.f14868d.iterator();
                while (it5.hasNext()) {
                    u0Var.invoke(it5.next());
                }
                di5.a aVar = c1Var.f14869e;
                if (aVar != null) {
                    aVar.invoke();
                }
                if (e4Var2.e()) {
                    o0Var.f14947g = false;
                    e4Var2.c(5000L, 5000L);
                }
                if (d2.f14899d == ((o1) o0Var.f14941a).f14957f) {
                    e4Var.c(1000L, 1000L);
                }
                jVar2.g();
                jVar2.h(true);
                di5.a aVar2 = o0Var.f14952l;
                if (aVar2 != null) {
                    ((b0) aVar2).invoke();
                }
                o0Var.f14952l = null;
                a aVar3 = o0Var.f14951k;
                int i16 = aVar3 == null ? -1 : o.f14940a[aVar3.ordinal()];
                if (i16 == 1) {
                    l lVar = o0Var.f14943c;
                    t21.c cVar = c1Var.c().f360317a;
                    String str = cVar != null ? cVar.f360310h : null;
                    String str2 = str == null ? "" : str;
                    t21.c cVar2 = c1Var.c().f360317a;
                    l.a(lVar, aVar3, 0, str2, "", true, 2, null);
                } else if (i16 == 2 || i16 == 3) {
                    l.a(o0Var.f14943c, aVar3, 0, null, null, true, 14, null);
                }
                o0Var.f14951k = null;
                break;
            case 6:
                c1Var.c().f360321e.f360333a = t21.j.Paused;
                jVar2.onPause();
                break;
            case 7:
                c1Var.c().f360321e.f360333a = jVar;
                jVar2.b();
                break;
            case 8:
                StringBuilder sb7 = new StringBuilder("Receive Action : Volume = ");
                sb7.append(obj instanceof Integer ? (Integer) obj : null);
                m2.j("MicroMsg.MediaCastController", sb7.toString(), null);
                break;
            case 9:
                StringBuilder sb8 = new StringBuilder("Receive Action : Mute = ");
                sb8.append(obj instanceof Boolean ? (Boolean) obj : null);
                m2.j("MicroMsg.MediaCastController", sb8.toString(), null);
                break;
            case 11:
                if (c1Var.c().f360321e.f360333a != jVar) {
                    a aVar4 = obj instanceof a ? (a) obj : null;
                    int i17 = aVar4 == null ? -1 : o.f14940a[aVar4.ordinal()];
                    if (i17 == 1) {
                        l lVar2 = o0Var.f14943c;
                        t21.c cVar3 = c1Var.c().f360317a;
                        String str3 = cVar3 != null ? cVar3.f360310h : null;
                        String str4 = str3 == null ? "" : str3;
                        t21.c cVar4 = c1Var.c().f360317a;
                        l.a(lVar2, aVar4, 0, str4, "", false, 2, null);
                    } else if (i17 == 2 || i17 == 3) {
                        l.a(o0Var.f14943c, aVar4, 0, null, null, false, 14, null);
                    }
                    jVar2.h(false);
                    jVar2.a();
                    o0Var.f();
                    e4Var.d();
                    e4Var2.d();
                    t0 t0Var = new t0(c1Var);
                    Iterator it6 = c1Var.f14867c.iterator();
                    while (it6.hasNext()) {
                        t0Var.invoke(it6.next());
                    }
                    Iterator it7 = c1Var.f14868d.iterator();
                    while (it7.hasNext()) {
                        t0Var.invoke(it7.next());
                    }
                    di5.a aVar5 = c1Var.f14869e;
                    if (aVar5 != null) {
                        aVar5.invoke();
                    }
                    c1Var.c().f360321e.f360333a = jVar;
                    break;
                }
                break;
        }
    }
}
