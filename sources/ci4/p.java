package ci4;

import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import ph5.d0;
import ph5.n0;
import ph5.p0;

/* loaded from: classes9.dex */
public final class p extends c2 implements i {

    /* renamed from: d */
    public final k f23940d;

    /* renamed from: e */
    public final f f23941e;

    /* renamed from: f */
    public List f23942f;

    public p(k boxMgr, f uicDelegate) {
        kotlin.jvm.internal.o.g(boxMgr, "boxMgr");
        kotlin.jvm.internal.o.g(uicDelegate, "uicDelegate");
        this.f23940d = boxMgr;
        this.f23941e = uicDelegate;
        this.f23942f = p0.f327427d;
        boxMgr.f23921a.b(this);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f23940d.a()).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        m type;
        n nVar = (n) n0.Y(this.f23940d.a(), i16);
        if (nVar != null && (type = nVar.getType()) != null) {
            return type.f23937d;
        }
        l lVar = m.f23922e;
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        n nVar = (n) n0.Y(this.f23940d.a(), i16);
        if (nVar != null) {
            nVar.b(holder);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        Object next;
        kotlin.jvm.internal.o.g(parent, "parent");
        h hVar = this.f23940d.f23921a;
        m.f23922e.getClass();
        Iterator it = ((ph5.h) m.f23936v).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((m) next).f23937d == i16) {
                break;
            }
        }
        m mVar = (m) next;
        if (mVar == null) {
            mVar = m.f23923f;
        }
        return hVar.c(parent, mVar);
    }

    public JSONObject v() {
        return ((e) this.f23941e).f23915a.d();
    }

    public void w(boolean z16) {
        if (z16) {
            this.f23942f = p0.f327427d;
            notifyDataSetChanged();
            return;
        }
        List<n> listA = this.f23940d.a();
        c0 c0VarA = h0.a(new o(this.f23942f, listA), true);
        ArrayList arrayList = new ArrayList(d0.q(listA, 10));
        for (n nVar : listA) {
            arrayList.add(new fi4.g(nVar.v(), nVar.getType()));
        }
        this.f23942f = arrayList;
        c0VarA.b(this);
    }
}
