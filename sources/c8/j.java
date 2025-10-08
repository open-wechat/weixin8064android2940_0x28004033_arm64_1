package c8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes15.dex */
public class j extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f20513a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Looper looper) {
        super(looper);
        this.f20513a = kVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        k kVar = this.f20513a;
        kVar.getClass();
        int i16 = message.what;
        CopyOnWriteArraySet copyOnWriteArraySet = kVar.f20529e;
        switch (i16) {
            case 0:
                kVar.f20537m--;
                return;
            case 1:
                kVar.f20535k = message.arg1;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ((z) it.next()).w(kVar.f20533i, kVar.f20535k);
                }
                return;
            case 2:
                kVar.f20538n = message.arg1 != 0;
                Iterator it5 = copyOnWriteArraySet.iterator();
                while (it5.hasNext()) {
                    ((z) it5.next()).b(kVar.f20538n);
                }
                return;
            case 3:
                if (kVar.f20537m == 0) {
                    g9.p pVar = (g9.p) message.obj;
                    kVar.f20532h = true;
                    kVar.f20541q = pVar.f236833a;
                    kVar.f20542r = pVar.f236834b;
                    g9.k kVar2 = (g9.k) kVar.f20525a;
                    kVar2.getClass();
                    kVar2.f236829c = (g9.j) pVar.f236835c;
                    Iterator it6 = copyOnWriteArraySet.iterator();
                    while (it6.hasNext()) {
                        ((z) it6.next()).k(kVar.f20541q, kVar.f20542r);
                    }
                    return;
                }
                return;
            case 4:
                int i17 = kVar.f20536l - 1;
                kVar.f20536l = i17;
                if (i17 == 0) {
                    kVar.f20544t = (m) message.obj;
                    if (kVar.f20539o.k()) {
                        kVar.f20545u = 0;
                        kVar.f20546v = 0L;
                    }
                    if (message.arg1 != 0) {
                        Iterator it7 = copyOnWriteArraySet.iterator();
                        while (it7.hasNext()) {
                            ((z) it7.next()).z();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (kVar.f20536l == 0) {
                    kVar.f20544t = (m) message.obj;
                    Iterator it8 = copyOnWriteArraySet.iterator();
                    while (it8.hasNext()) {
                        ((z) it8.next()).z();
                    }
                    return;
                }
                return;
            case 6:
                o oVar = (o) message.obj;
                int i18 = kVar.f20536l - oVar.f20583d;
                kVar.f20536l = i18;
                if (kVar.f20537m == 0) {
                    l0 l0Var = oVar.f20580a;
                    kVar.f20539o = l0Var;
                    kVar.f20540p = oVar.f20581b;
                    kVar.f20544t = oVar.f20582c;
                    if (i18 == 0 && l0Var.k()) {
                        kVar.f20545u = 0;
                        kVar.f20546v = 0L;
                    }
                    Iterator it9 = copyOnWriteArraySet.iterator();
                    while (it9.hasNext()) {
                        ((z) it9.next()).i(kVar.f20539o, kVar.f20540p);
                    }
                    return;
                }
                return;
            case 7:
                y yVar = (y) message.obj;
                if (kVar.f20543s.equals(yVar)) {
                    return;
                }
                kVar.f20543s = yVar;
                Iterator it10 = copyOnWriteArraySet.iterator();
                while (it10.hasNext()) {
                    ((z) it10.next()).y(yVar);
                }
                return;
            case 8:
                e eVar = (e) message.obj;
                Iterator it11 = copyOnWriteArraySet.iterator();
                while (it11.hasNext()) {
                    ((z) it11.next()).m(eVar);
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }
}
