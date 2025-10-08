package xh0;

import java.util.Iterator;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f423662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar) {
        super(0);
        this.f423662d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = this.f423662d.f423678g.iterator();
        while (it.hasNext()) {
            ((x) it.next()).a();
        }
        return oh5.f0.f319900a;
    }
}
