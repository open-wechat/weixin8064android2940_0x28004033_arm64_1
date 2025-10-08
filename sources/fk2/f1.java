package fk2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.xc;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class f1 extends a4 {
    public static final a1 H = new a1(null);
    public static LinkedList I = new LinkedList();
    public final oh5.g E;
    public final oh5.g F;
    public final boolean G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.E = oh5.h.a(new e1(contextObj));
        this.F = oh5.h.a(new b1(activity, this));
        a20 a20Var = a20.f118939a;
        this.G = ((Number) ((o32.g) ((oh5.n) a20.f119124m5).getValue()).p()).intValue() == 1;
    }

    @Override // fk2.a4, fk2.o0
    public LinkedList A0() {
        LinkedList linkedListA0 = super.A0();
        xc xcVarU0 = U0();
        if (xcVarU0 != null) {
            xcVarU0.F3(linkedListA0);
        }
        return linkedListA0;
    }

    public final xc U0() {
        FinderHomeTabFragment finderHomeTabFragment;
        if (!this.G || (finderHomeTabFragment = (FinderHomeTabFragment) ((oh5.n) this.F).getValue()) == null) {
            return null;
        }
        return (xc) d05.z.f207384a.b(finderHomeTabFragment).e(xc.class);
    }

    @Override // fk2.a4, fk2.o0, h42.d
    public void n0(h42.a event) throws JSONException {
        xc xcVarU0;
        kotlin.jvm.internal.o.g(event, "event");
        d4 d4Var = this.f230209y;
        if (d4Var != null && (xcVarU0 = U0()) != null) {
            xcVarU0.L3(((Number) ((oh5.n) this.E).getValue()).intValue(), event, this.f230518h, new c1(d4Var, this));
        }
        super.n0(event);
        if (event instanceof h42.v) {
            h42.v vVar = (h42.v) event;
            if (vVar.f258979o != vVar.f258972k) {
                ah0.v.N("FinderReporterThread", new d1(this));
            }
        }
    }
}
