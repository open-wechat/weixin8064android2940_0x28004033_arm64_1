package wd2;

import com.tencent.mm.autogen.events.FinderLiveSquareRefreshedEvent;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z5 f391188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSquareRefreshedEvent f391189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(z5 z5Var, FinderLiveSquareRefreshedEvent finderLiveSquareRefreshedEvent) {
        super(0);
        this.f391188d = z5Var;
        this.f391189e = finderLiveSquareRefreshedEvent;
    }

    @Override // di5.a
    public Object invoke() {
        z5 z5Var = this.f391188d;
        List list = z5Var.f391214i;
        Object obj = null;
        if (list == null) {
            kotlin.jvm.internal.o.o("pageList");
            throw null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((com.tencent.mm.plugin.finder.live.viewmodel.d3) next).f110571a == 1) {
                obj = next;
                break;
            }
        }
        com.tencent.mm.plugin.finder.live.viewmodel.d3 d3Var = (com.tencent.mm.plugin.finder.live.viewmodel.d3) obj;
        if (d3Var != null) {
            d3Var.f110573c = this.f391189e.f51638g.f214461a;
        }
        z5Var.f391211f.notifyItemChanged(1);
        return oh5.f0.f319900a;
    }
}
