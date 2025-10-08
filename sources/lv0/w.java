package lv0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import s53.i0;

/* loaded from: classes7.dex */
public class w implements d4 {

    /* renamed from: d */
    public final /* synthetic */ b0 f300844d;

    public w(b0 b0Var) {
        this.f300844d = b0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        b0 b0Var = this.f300844d;
        b0Var.getClass();
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (b0Var.f300812d && jCurrentTimeMillis - b0Var.f300817i > 10000) {
            b0Var.f300812d = false;
        }
        if (b0Var.f300812d) {
            m2.s("MicroMsg.OplogService", "summeroplog tryStartNetscene netSceneRunning, return.", null);
        } else {
            r rVarL = b0Var.l();
            rVarL.getClass();
            ArrayList arrayList = new ArrayList();
            Cursor cursorA = rVarL.f300843d.a("select oplog2.id,oplog2.inserTime,oplog2.cmdId,oplog2.buffer,oplog2.reserved1,oplog2.reserved2,oplog2.reserved3,oplog2.reserved4 from oplog2  order by inserTime asc limit ?", new String[]{String.valueOf(20)}, 0);
            if (cursorA != null) {
                int count = cursorA.getCount();
                if (count <= 0) {
                    cursorA.close();
                } else {
                    for (int i16 = 0; i16 < count; i16++) {
                        cursorA.moveToPosition(i16);
                        i0 i0Var = new i0(0);
                        i0Var.f351959b = cursorA.getInt(0);
                        i0Var.f351960c = cursorA.getLong(1);
                        i0Var.f351961d = cursorA.getInt(2);
                        i0Var.f351962e = cursorA.getBlob(3);
                        i0Var.f351963f = cursorA.getInt(4);
                        i0Var.f351964g = cursorA.getLong(5);
                        i0Var.f351965h = cursorA.getString(6);
                        i0Var.f351966i = cursorA.getString(7);
                        arrayList.add(i0Var);
                    }
                    cursorA.close();
                }
            }
            if (arrayList.size() != 0) {
                if (!b0Var.f300812d && arrayList.size() > 0) {
                    b0Var.f300817i = jCurrentTimeMillis;
                    b0Var.f300812d = true;
                    LinkedList<i0> linkedList = new LinkedList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        i0 i0Var2 = (i0) it.next();
                        if (i0Var2.b() == 0 && i0Var2.f351963f > 0) {
                            linkedList.add(i0Var2);
                        }
                    }
                    arrayList.removeAll(linkedList);
                    for (i0 i0Var3 : linkedList) {
                        if ("@openim".equals(i0Var3.f351965h)) {
                            j1.i();
                            j1.n().f345592b.g(new ox0.c0(i0Var3));
                        } else {
                            b0Var.l().e0(i0Var3);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        j1.i();
                        j1.n().f345592b.g(new j(arrayList));
                    }
                }
                System.currentTimeMillis();
                arrayList.size();
            }
        }
        return false;
    }

    public String toString() {
        return super.toString() + "|pusherTry";
    }
}
