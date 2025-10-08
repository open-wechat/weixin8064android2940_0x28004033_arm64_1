package t42;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.w26;

/* loaded from: classes2.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b52.h f360969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f360970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f360971f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(b52.h hVar, int i16, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f360969d = hVar;
        this.f360970e = i16;
        this.f360971f = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y42.l0 l0Var;
        Object next;
        b52.h thatObserver = (b52.h) obj;
        kotlin.jvm.internal.o.g(thatObserver, "thatObserver");
        if (!kotlin.jvm.internal.o.b(thatObserver, this.f360969d) && (l0Var = thatObserver.f12658g) != null) {
            LinkedList<w26> style = l0Var.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((w26) next).getInteger(2) == l0Var.f429629s) {
                    break;
                }
            }
            w26 w26Var = (w26) next;
            if (w26Var != null) {
                if (this.f360970e == w26Var.getInteger(14) / 1000) {
                    this.f360971f.f292782d = thatObserver;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
