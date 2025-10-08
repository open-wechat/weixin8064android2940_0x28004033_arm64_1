package h62;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import wq4.ek1;
import wq4.fk1;

/* loaded from: classes3.dex */
public final class n extends zd2.e {

    /* renamed from: f, reason: collision with root package name */
    public final String f259283f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f259284g;

    /* renamed from: h, reason: collision with root package name */
    public final h2 f259285h;

    /* renamed from: i, reason: collision with root package name */
    public final h2 f259286i;

    /* renamed from: m, reason: collision with root package name */
    public final h2 f259287m;

    /* renamed from: n, reason: collision with root package name */
    public final h2 f259288n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f259283f = "Finder.LiveGameDataBannerSlice";
        this.f259284g = oh5.h.a(m.f259282d);
        zk5.u uVar = zk5.u.DROP_OLDEST;
        this.f259285h = q2.a(1, 1, uVar);
        this.f259286i = q2.a(1, 1, uVar);
        this.f259287m = q2.a(1, 1, uVar);
        this.f259288n = q2.a(1, 1, uVar);
    }

    public final void A3(ek1 gameData) {
        kotlin.jvm.internal.o.g(gameData, "gameData");
        ah0.v.V(new k(gameData, this));
    }

    public final fk1 B3(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        com.tencent.mm.protobuf.e eVarFromJson = new fk1().fromJson(str);
        if (eVarFromJson instanceof fk1) {
            return (fk1) eVarFromJson;
        }
        return null;
    }

    public final synchronized j C3() {
        Object next;
        Iterator it = D3().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((j) next).a()) {
                break;
            }
        }
        return (j) next;
    }

    public final ConcurrentLinkedQueue D3() {
        return (ConcurrentLinkedQueue) ((oh5.n) this.f259284g).getValue();
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        D3().clear();
    }
}
