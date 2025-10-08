package c75;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import pp2.f5;
import sf2.c3;
import wq4.o22;
import wq4.p22;
import wq4.w74;

/* loaded from: classes9.dex */
public final class f extends s65.m0 {

    /* renamed from: a */
    public Set f20347a = new HashSet();

    /* renamed from: b */
    public final /* synthetic */ i f20348b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f20349c;

    public f(i iVar, di5.l lVar) {
        this.f20348b = iVar;
        this.f20349c = lVar;
    }

    @Override // s65.m0
    public boolean a(h3 h3Var) {
        kotlin.jvm.internal.o.d(h3Var);
        View itemView = h3Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        return ((Boolean) this.f20349c.invoke(itemView)).booleanValue();
    }

    @Override // s65.m0
    public float b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return 0.0f;
    }

    @Override // s65.m0
    public long c(h3 h3Var) {
        FinderObject finderObject;
        p22 p22Var;
        LinkedList linkedList;
        i iVar = this.f20348b;
        if (iVar == null) {
            return super.c(h3Var);
        }
        com.tencent.mm.plugin.finder.live.view.l0 l0Var = (com.tencent.mm.plugin.finder.live.view.l0) iVar;
        o22 o22Var = null;
        if (h3Var != null && (p22Var = l0Var.f110080a.f109396u.f110225d) != null && (linkedList = p22Var.f407000h) != null) {
            o22Var = (o22) ph5.n0.Y(linkedList, h3Var.getAdapterPosition());
        }
        if (o22Var == null || (finderObject = (FinderObject) o22Var.getCustom(2)) == null) {
            return 0L;
        }
        return finderObject.getId();
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        String sessionBuffer;
        p22 p22Var;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        boolean zIsEmpty = exposedHolders.isEmpty();
        i iVar = this.f20348b;
        if (zIsEmpty) {
            m2.j("MicroMsg.EasyExposeTimeRecordListener", "current exposed exposeHolders is empty", null);
            h.a(this.f20347a);
            if (iVar != null) {
                iVar.a(this.f20347a);
            }
            this.f20347a.clear();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            if (iVar != null) {
                com.tencent.mm.plugin.finder.live.view.l0 l0Var = (com.tencent.mm.plugin.finder.live.view.l0) iVar;
                o22 o22Var = (h3Var == null || (p22Var = l0Var.f110080a.f109396u.f110225d) == null || (linkedList = p22Var.f407000h) == null) ? null : (o22) ph5.n0.Y(linkedList, h3Var.getAdapterPosition());
                if (o22Var != null) {
                    e eVar = new e(o22Var);
                    if (!this.f20347a.contains(eVar)) {
                        eVar.f20334b = fp.d.a();
                        eVar.f20337e = h3Var.getAdapterPosition();
                        eVar.f20338f = h3Var.itemView;
                        this.f20347a.add(eVar);
                        m2.j("MicroMsg.EasyExposeTimeRecordListener", "add new record: " + eVar, null);
                        l0Var.f110080a.getClass();
                        LinkedList linkedList2 = new LinkedList();
                        w74 w74Var = new w74();
                        FinderObject finderObject = (FinderObject) o22Var.getCustom(2);
                        w74Var.set(0, Long.valueOf(finderObject != null ? finderObject.getId() : 0L));
                        w74Var.set(9, Long.valueOf(eVar.f20334b));
                        w74Var.set(6, Integer.valueOf(eVar.f20337e));
                        FinderObject finderObject2 = (FinderObject) o22Var.getCustom(2);
                        if (finderObject2 == null || (sessionBuffer = finderObject2.getSessionBuffer()) == null) {
                            sessionBuffer = "";
                        }
                        w74Var.set(4, sessionBuffer);
                        w74Var.set(11, 2);
                        StringBuilder sb6 = new StringBuilder("handleOnItemExposeStart pos:");
                        sb6.append(eVar.f20337e);
                        sb6.append(" feedId: ");
                        sb6.append(ah0.v.t(w74Var.getLong(0)));
                        sb6.append(" start_expose_time_ms:");
                        sb6.append(w74Var.getLong(9));
                        sb6.append(" nick:");
                        FinderObject finderObject3 = (FinderObject) o22Var.getCustom(2);
                        sb6.append(finderObject3 != null ? finderObject3.getNickname() : null);
                        sb6.append(" sessionBuffer:");
                        sb6.append(w74Var.getString(4));
                        m2.j("Finder.FinderLiveAfterPluginRecommendLiveView", sb6.toString(), null);
                        linkedList2.add(w74Var);
                        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
                        c3.f355288d.d(linkedList2);
                    }
                    hashSet.add(eVar);
                }
            }
        }
        if (this.f20347a.size() > hashSet.size()) {
            Set setE = ph5.q1.e(this.f20347a, hashSet);
            m2.j("MicroMsg.EasyExposeTimeRecordListener", "find diff record: size = " + setE.size(), null);
            h.a(setE);
            if (iVar != null) {
                iVar.a(setE);
            }
            Set setE2 = ph5.q1.e(this.f20347a, setE);
            Set set = kotlin.jvm.internal.m0.i(setE2) ? setE2 : null;
            if (set != null) {
                this.f20347a = set;
            }
        }
    }
}
