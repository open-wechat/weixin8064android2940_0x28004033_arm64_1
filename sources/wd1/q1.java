package wd1;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f390730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var) {
        super(1);
        this.f390730d = r1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList changed = (ArrayList) obj;
        kotlin.jvm.internal.o.g(changed, "changed");
        Iterator it = changed.iterator();
        while (it.hasNext()) {
            this.f390730d.notifyItemChanged(((Number) it.next()).intValue());
        }
        return oh5.f0.f319900a;
    }
}
