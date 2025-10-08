package pt1;

import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.plugin.emoji.model.v;
import com.tencent.mm.storage.j4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.w1;
import wq4.gg0;

/* loaded from: classes10.dex */
public class f implements Cloneable, Iterable {

    /* renamed from: d */
    public ArrayList f330594d;

    /* renamed from: e */
    public HashMap f330595e;

    /* renamed from: f */
    public HashMap f330596f;

    /* renamed from: g */
    public final boolean f330597g;

    public f(v vVar) {
        List list = vVar == null ? null : vVar.f92224b;
        this.f330595e = new HashMap();
        this.f330596f = new HashMap();
        this.f330597g = w1.z();
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f330594d = arrayList;
        arrayList.addAll(list);
    }

    public Object clone() {
        try {
            f fVar = (f) super.clone();
            try {
                ArrayList arrayList = this.f330594d;
                if (arrayList == null) {
                    return fVar;
                }
                fVar.f330594d = (ArrayList) arrayList.clone();
                return fVar;
            } catch (CloneNotSupportedException unused) {
                return fVar;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public void d() {
        if (this.f330594d == null || ((b0) n0.c(b0.class)).sa().f92210b == null) {
            return;
        }
        Iterator it = this.f330594d.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            gg0 gg0Var = iVar.f330603b;
            if (gg0Var != null) {
                int iB = ((b0) n0.c(b0.class)).sa().b(gg0Var.f399871d);
                if (iB >= 0) {
                    iVar.c(6);
                    iVar.f330606e = iB;
                }
                if (iB < 0 && iVar.f330607f == 6) {
                    iVar.c(3);
                }
            }
        }
    }

    public j4 e(String str) {
        j4 j4Var = (j4) this.f330595e.get(str);
        if (j4Var != null) {
            return j4Var;
        }
        j4 j4Var2 = new j4(str);
        this.f330595e.put(str, j4Var2);
        return j4Var2;
    }

    public i g(String str) {
        String str2;
        ArrayList arrayList = this.f330594d;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            gg0 gg0Var = iVar.f330603b;
            if (gg0Var != null && (str2 = gg0Var.f399871d) != null && str2.equals(str)) {
                return iVar;
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new e(this, null);
    }
}
