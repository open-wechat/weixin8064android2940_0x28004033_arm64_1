package ba2;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import qb2.h4;
import wq4.fv1;
import wq4.o76;
import zd2.d4;

/* loaded from: classes3.dex */
public final class w extends c0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(context, basePlugin);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
    }

    @Override // ba2.c0
    public void B(z viewHolder) {
        List list;
        Object obj;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        h4 h4Var = ((d4) this.f13736h.P0(d4.class)).Y;
        if (h4Var == null || (list = h4Var.f334439f) == null) {
            return;
        }
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = ((xd2.k) next).f422671a;
                xd2.p pVar = viewHolder.f13898g;
                if (kotlin.jvm.internal.o.b(str, pVar != null ? pVar.f422721c : null)) {
                    obj = next;
                    break;
                }
            }
        }
        xd2.k kVar = (xd2.k) obj;
        if (kVar != null) {
            boolean z16 = kVar.f422675e;
            viewHolder.f13896e.setVisibility(4);
            ViewGroup viewGroup = viewHolder.f13899h;
            if (z16) {
                viewGroup.setVisibility(0);
            } else {
                viewGroup.setVisibility(8);
            }
        }
    }

    @Override // ba2.c0
    public void E() {
        xd2.k kVarE;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f13736h;
        h4 h4Var = ((d4) iVar.P0(d4.class)).Y;
        if (h4Var == null || (kVarE = h4Var.e(((zd2.v0) iVar.P0(zd2.v0.class)).f444185n)) == null) {
            return;
        }
        Context context = this.f111732d;
        if (kVarE.f422678h) {
            this.f13743r = 2;
            v72.f fVar = this.f13739n;
            if (fVar == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            fVar.f379692e.setVisibility(0);
            v72.f fVar2 = this.f13739n;
            if (fVar2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            fVar2.f379697j.setVisibility(8);
            v72.f fVar3 = this.f13739n;
            if (fVar3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            fVar3.f379690c.setVisibility(8);
            v72.f fVar4 = this.f13739n;
            if (fVar4 != null) {
                fVar4.f379691d.setText(context.getResources().getString(R.string.d6o));
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        if (kVarE.f422675e) {
            this.f13743r = 4;
            v72.f fVar5 = this.f13739n;
            if (fVar5 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            fVar5.f379697j.setVisibility(0);
            v72.f fVar6 = this.f13739n;
            if (fVar6 != null) {
                fVar6.f379692e.setVisibility(4);
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        this.f13743r = 3;
        v72.f fVar7 = this.f13739n;
        if (fVar7 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        fVar7.f379692e.setVisibility(0);
        v72.f fVar8 = this.f13739n;
        if (fVar8 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        fVar8.f379697j.setVisibility(8);
        v72.f fVar9 = this.f13739n;
        if (fVar9 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        fVar9.f379690c.setVisibility(8);
        v72.f fVar10 = this.f13739n;
        if (fVar10 != null) {
            fVar10.f379691d.setText(context.getResources().getString(R.string.d6l));
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    @Override // ba2.c0
    public void F() {
        Iterator it = this.f13742q.entrySet().iterator();
        while (it.hasNext()) {
            B((z) ((Map.Entry) it.next()).getValue());
        }
    }

    public final xd2.p G(String str) {
        Object next;
        if (kotlin.jvm.internal.o.b(str, ((d4) this.f13736h.P0(d4.class)).M3().f422719a)) {
            return ((d4) this.f13736h.P0(d4.class)).M3();
        }
        List list = ((d4) this.f13736h.P0(d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, str)) {
                    break;
                }
            }
        }
        return (xd2.p) next;
    }

    @Override // ba2.c0
    public void z() {
        LinkedList linkedList = this.f13740o;
        linkedList.clear();
        LinkedList linkedList2 = this.f13741p;
        linkedList2.clear();
        h4 h4Var = ((d4) this.f13736h.P0(d4.class)).Y;
        if (h4Var != null) {
            fv1 fv1Var = (fv1) ph5.n0.Y(h4Var.f334443j, 0);
            if (fv1Var != null) {
                LinkedList list = fv1Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getMembers(...)");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String string = ((o76) it.next()).getString(1);
                    if (string == null) {
                        string = "";
                    }
                    xd2.p pVarG = G(string);
                    if (pVarG != null) {
                        linkedList.add(pVarG);
                    }
                }
            }
            fv1 fv1Var2 = (fv1) ph5.n0.Y(h4Var.f334443j, 1);
            if (fv1Var2 != null) {
                LinkedList list2 = fv1Var2.getList(0);
                kotlin.jvm.internal.o.f(list2, "getMembers(...)");
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    String string2 = ((o76) it5.next()).getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    xd2.p pVarG2 = G(string2);
                    if (pVarG2 != null) {
                        linkedList2.add(pVarG2);
                    }
                }
            }
        }
    }
}
