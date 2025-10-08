package c75;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class l extends s65.m0 {

    /* renamed from: a, reason: collision with root package name */
    public Set f20394a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f20395b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f20396c;

    public l(p pVar, di5.l lVar) {
        this.f20395b = pVar;
        this.f20396c = lVar;
    }

    @Override // s65.m0
    public boolean a(h3 h3Var) {
        kotlin.jvm.internal.o.d(h3Var);
        View itemView = h3Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        return ((Boolean) this.f20396c.invoke(itemView)).booleanValue();
    }

    @Override // s65.m0
    public float b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        p pVar = this.f20395b;
        if (pVar != null) {
            return pVar.a(view);
        }
        return 0.0f;
    }

    @Override // s65.m0
    public long c(h3 h3Var) {
        if (this.f20395b == null) {
            return super.c(h3Var);
        }
        s0 s0Var = h3Var instanceof s0 ? (s0) h3Var : null;
        c cVar = s0Var != null ? (c) s0Var.f20435i : null;
        c cVar2 = cVar instanceof c ? cVar : null;
        if (cVar2 != null) {
            return cVar2.getItemId();
        }
        return 0L;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        boolean zIsEmpty = exposedHolders.isEmpty();
        p pVar = this.f20395b;
        if (zIsEmpty) {
            m2.j("MicroMsg.ExposeTimeRecordListener", "current exposed exposeHolders is empty", null);
            o.a(this.f20394a);
            if (pVar != null) {
                pVar.b(this.f20394a);
            }
            this.f20394a.clear();
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList<s0> arrayList = new ArrayList();
        for (Object obj : exposedHolders) {
            if (obj instanceof s0) {
                arrayList.add(obj);
            }
        }
        for (s0 s0Var : arrayList) {
            c cVar = (c) s0Var.f20435i;
            if (cVar != null) {
                j jVar = new j(cVar);
                if (!this.f20394a.contains(jVar)) {
                    jVar.f20382b = fp.d.a();
                    jVar.f20385e = s0Var.getAdapterPosition();
                    jVar.f20386f = s0Var.itemView;
                    this.f20394a.add(jVar);
                    m2.j("MicroMsg.ExposeTimeRecordListener", "add new record: " + jVar, null);
                    if (pVar != null) {
                        pVar.c(jVar);
                    }
                }
                hashSet.add(jVar);
            }
        }
        if (this.f20394a.size() > hashSet.size()) {
            Set setE = ph5.q1.e(this.f20394a, hashSet);
            m2.j("MicroMsg.ExposeTimeRecordListener", "find diff record: size = " + setE.size(), null);
            o.a(setE);
            if (pVar != null) {
                pVar.b(setE);
            }
            Set setE2 = ph5.q1.e(this.f20394a, setE);
            Set set = kotlin.jvm.internal.m0.i(setE2) ? setE2 : null;
            if (set != null) {
                this.f20394a = set;
            }
        }
    }
}
