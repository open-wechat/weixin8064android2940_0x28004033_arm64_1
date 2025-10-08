package dl2;

import com.tencent.mm.plugin.finder.extension.reddot.q2;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import pp2.v8;

/* loaded from: classes9.dex */
public final class h0 implements v8 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f214841a = oh5.h.a(g0.f214838d);

    @Override // pp2.v8
    public LinkedList a() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        LinkedList linkedList;
        long jCurrentTimeMillis = System.currentTimeMillis();
        q2 q2VarF = f();
        if (q2VarF != null) {
            String[] strArr = q2.f99995e;
            linkedList = q2VarF.O0("FinderRedDotInfo2");
        } else {
            linkedList = new LinkedList();
        }
        StringBuilder sb6 = new StringBuilder("queryAll time cost=");
        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb6.append(" size=");
        sb6.append(linkedList.size());
        sb6.append("; ");
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((ra) it.next()).field_tips_uuid);
        }
        sb6.append(arrayList);
        m2.j("FinderRedDotCtrInfoNativeStorage", sb6.toString(), null);
        return linkedList;
    }

    @Override // pp2.v8
    public boolean b(ra raVar, boolean z16) {
        q2 q2VarF = f();
        if (q2VarF != null) {
            return q2VarF.replace(raVar, z16);
        }
        return false;
    }

    @Override // pp2.v8
    public boolean c(ra raVar) {
        q2 q2VarF = f();
        if (q2VarF != null) {
            return q2VarF.delete(raVar, false, null);
        }
        return false;
    }

    @Override // pp2.v8
    public boolean d(LinkedList linkedList) {
        if (linkedList == null) {
            return true;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ra raVar = (ra) it.next();
            q2 q2VarF = f();
            if (q2VarF != null) {
                q2VarF.delete(raVar, false, new String[0]);
            }
        }
        return true;
    }

    public boolean e(String table) {
        kotlin.jvm.internal.o.g(table, "table");
        q2 q2VarF = f();
        if (q2VarF == null) {
            return false;
        }
        boolean zI = q2VarF.f99996d.i(table, "DROP TABLE IF EXISTS ".concat(table));
        m2.j("Finder.RedDotCtrInfoStorage", "[dropTable] dropRet=" + zI, null);
        return zI;
    }

    public final q2 f() {
        return (q2) ((oh5.n) this.f214841a).getValue();
    }

    public LinkedList g(String table) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(table, "table");
        long jCurrentTimeMillis = System.currentTimeMillis();
        q2 q2VarF = f();
        LinkedList linkedListO0 = q2VarF != null ? q2VarF.O0(table) : null;
        StringBuilder sb6 = new StringBuilder("queryAllByTable time cost=");
        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb6.append(" table=");
        sb6.append(table);
        sb6.append(", size=");
        sb6.append(linkedListO0 != null ? Integer.valueOf(linkedListO0.size()) : null);
        sb6.append(',');
        if (linkedListO0 != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedListO0, 10));
            Iterator it = linkedListO0.iterator();
            while (it.hasNext()) {
                arrayList.add(((ra) it.next()).field_tips_uuid);
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        m2.j("FinderRedDotCtrInfoNativeStorage", sb6.toString(), null);
        return linkedListO0 == null ? new LinkedList() : linkedListO0;
    }
}
