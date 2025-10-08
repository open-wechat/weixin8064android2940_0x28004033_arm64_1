package y62;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class fu implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju f430671d;

    public fu(ju juVar) {
        this.f430671d = juVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Object next;
        Boolean bool = (Boolean) obj;
        ju juVar = this.f430671d;
        if (((zd2.v0) juVar.business(zd2.v0.class)).Q || kotlin.jvm.internal.o.b(Boolean.valueOf(juVar.f431043r), bool)) {
            return;
        }
        kotlin.jvm.internal.o.d(bool);
        juVar.f431043r = bool.booleanValue();
        boolean z16 = false;
        if (!bool.booleanValue()) {
            juVar.f431041p = false;
            return;
        }
        d62.q qVar = (d62.q) juVar.E3(d62.q.class);
        if (qVar != null) {
            Iterator it = qVar.f208383v.f226097e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((c62.a) next).f19814g instanceof com.tencent.mm.plugin.finder.live.plugin.vf) {
                        break;
                    }
                }
            }
            if (next != null) {
                z16 = true;
            }
        }
        if (z16 && (!juVar.f431038m.isEmpty())) {
            d62.q qVar2 = (d62.q) juVar.E3(d62.q.class);
            if (qVar2 != null) {
                qVar2.G1(null);
                return;
            }
            return;
        }
        if (juVar.f431041p) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveShopMsgDataController", "already done", null);
        } else {
            juVar.f431041p = true;
            ld2.u.p(juVar, kotlinx.coroutines.p1.f293216c, null, new eu(juVar, null), 2, null);
        }
    }
}
