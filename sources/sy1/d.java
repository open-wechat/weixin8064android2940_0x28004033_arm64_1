package sy1;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xu4.a0;

/* loaded from: classes8.dex */
public class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f359544e = {l0.getCreateSQLs(qy1.c.I, "ExptItem")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f359545f = new String[0];

    /* renamed from: d, reason: collision with root package name */
    public final i0 f359546d;

    public d(i0 i0Var) {
        super(i0Var, qy1.c.I, "ExptItem", f359545f);
        this.f359546d = i0Var;
    }

    public List G0(List list) {
        long jN;
        a0 a0Var = null;
        if (list == null || list.size() <= 0) {
            return null;
        }
        i0 i0Var = this.f359546d;
        if (i0Var instanceof a0) {
            a0Var = (a0) i0Var;
            jN = a0Var.n();
        } else {
            jN = -1;
        }
        try {
            LinkedList linkedList = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qy1.c cVar = (qy1.c) it.next();
                boolean zReplace = false;
                if (cVar != null) {
                    try {
                        zReplace = super.replace(cVar);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.ExptStorage", "replace expt error [%s]", e16.toString());
                    }
                    cVar.toString();
                }
                if (zReplace) {
                    linkedList.add(cVar);
                }
            }
            return linkedList;
        } finally {
            if (a0Var != null) {
                a0Var.h(jN);
            }
        }
    }

    public final boolean x0(int i16) {
        int iDelete;
        try {
            iDelete = this.f359546d.delete("ExptItem", "exptId=?", new String[]{i16 + ""});
        } catch (Exception e16) {
            m2.e("MicroMsg.ExptStorage", "delete expt by id [%s]", e16.toString());
            iDelete = 0;
        }
        return iDelete > 0;
    }
}
