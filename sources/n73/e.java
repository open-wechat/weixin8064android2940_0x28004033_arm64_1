package n73;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import java.util.LinkedList;
import rd5.t0;

/* loaded from: classes14.dex */
public class e {

    /* renamed from: a */
    public boolean f309260a = false;

    /* renamed from: b */
    public a f309261b;

    public LinkedList a() {
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList linkedList = new LinkedList();
        Cursor cursorS = ((q3) ig1.f.f().e().d()).s(1, zf1.l.t(), "*", -1);
        if (cursorS.getCount() == 0) {
            m2.e("MicroMsg.MsgSynchronizePack", "calculateConversationList empty conversation!", null);
            cursorS.close();
            return linkedList;
        }
        m2.j("MicroMsg.MsgSynchronizePack", "calculateConversationList count[%d]", Integer.valueOf(cursorS.getCount()));
        int i16 = 0;
        while (true) {
            if (!cursorS.moveToNext()) {
                break;
            }
            if (this.f309260a) {
                cursorS.close();
                m2.e("MicroMsg.MsgSynchronizePack", "calculateConversationList is cancel!", null);
                return linkedList;
            }
            if (i16 >= b.f309248f) {
                m2.j("MicroMsg.MsgSynchronizePack", "calculateConversationList convCount has reach the max, finish. convCount:%d", Integer.valueOf(i16));
                break;
            }
            p3 p3Var = new p3();
            p3Var.convertFrom(cursorS);
            if (!x8.K0(p3Var.l1())) {
                int iV8 = ((k8) ig1.f.f().e().g()).V8(p3Var.l1());
                m2.j("MicroMsg.MsgSynchronizePack", "calculateConversationList user:%s convMsgCount:%d, convCount:%d", p3Var.l1(), Integer.valueOf(iV8), Integer.valueOf(i16));
                if (iV8 > 0) {
                    linkedList.add(new d(p3Var.l1()));
                    i16++;
                }
            }
        }
        cursorS.close();
        m2.j("MicroMsg.MsgSynchronizePack", "calculateConversationList loading time:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return linkedList;
    }

    public void b(f fVar, LinkedList linkedList, long j16, long j17, int i16) {
        ((t0) t0.f344539d).p(new c(this, linkedList, fVar, j16, j17, i16));
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(n73.f r29, n73.d r30, long r31, long r33, java.lang.String r35, int r36, com.tencent.mm.pointers.PInt r37, com.tencent.mm.pointers.PLong r38, int r39) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n73.e.c(n73.f, n73.d, long, long, java.lang.String, int, com.tencent.mm.pointers.PInt, com.tencent.mm.pointers.PLong, int):boolean");
    }
}
