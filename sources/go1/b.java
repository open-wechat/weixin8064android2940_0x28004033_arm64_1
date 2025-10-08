package go1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: c */
    public boolean f254802c;

    /* renamed from: a */
    public int f254800a = Integer.MAX_VALUE;

    /* renamed from: b */
    public Map f254801b = new ConcurrentHashMap();

    /* renamed from: d */
    public Set f254803d = new HashSet();

    public ArrayList a() {
        Map map = this.f254801b;
        if (map == null || ((ConcurrentHashMap) map).size() == 0) {
            m2.e("MicroMsg.ChooseMsgFileHelper", "msgIdToFilePath is null, return", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ConcurrentHashMap) this.f254801b).values().iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).f254797a);
        }
        return arrayList;
    }

    public synchronized void b(int i16) {
        m2.j("MicroMsg.ChooseMsgFileHelper", "init count:%d", Integer.valueOf(i16));
        this.f254800a = i16;
        this.f254801b.clear();
    }

    public boolean c() {
        Map map = this.f254801b;
        if (map != null) {
            return ((ConcurrentHashMap) map).size() == this.f254800a - 1 || ((ConcurrentHashMap) this.f254801b).size() == this.f254800a;
        }
        m2.e("MicroMsg.ChooseMsgFileHelper", "isChange() msgIdToMsgFile is null, return", null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(long r7, com.tencent.mm.choosemsgfile.compat.MsgFile r9, fo1.a r10, int r11) {
        /*
            r6 = this;
            r0 = -1
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r1 = 0
            r2 = 0
            java.lang.String r3 = "MicroMsg.ChooseMsgFileHelper"
            if (r0 != 0) goto L10
            java.lang.String r7 = "msgid is invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r7, r1)
            return r2
        L10:
            if (r9 != 0) goto L18
            java.lang.String r7 = "msgFile is null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r7, r1)
            return r2
        L18:
            java.lang.String r0 = r9.f61675e
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L26
            java.lang.String r7 = "filePath is invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r7, r1)
            return r2
        L26:
            java.util.Map r0 = r6.f254801b
            r4 = 1
            if (r0 != 0) goto L31
            java.lang.String r0 = "isInvalid() msgIdToMsgFile is null, return"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r1)
            goto L3d
        L31:
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            int r0 = r0.size()
            int r5 = r6.f254800a
            if (r0 < r5) goto L3d
            r0 = r4
            goto L3e
        L3d:
            r0 = r2
        L3e:
            if (r0 == 0) goto L50
            int r7 = r6.f254800a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "exceed max:%d"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r8, r7)
            return r2
        L50:
            java.util.Map r0 = r6.f254801b
            if (r0 != 0) goto L5a
            java.lang.String r7 = "msgIdToMsgFile is null, return"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r7, r1)
            return r2
        L5a:
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r9}
            java.lang.String r1 = "msgIdToFilePath put msgId:%d filePath:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r0)
            java.util.Map r0 = r6.f254801b
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            go1.a r8 = new go1.a
            r8.<init>(r6, r9, r10, r11)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            r0.put(r7, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: go1.b.d(long, com.tencent.mm.choosemsgfile.compat.MsgFile, fo1.a, int):boolean");
    }

    public boolean e(long j16) {
        if (j16 == -1) {
            m2.e("MicroMsg.ChooseMsgFileHelper", "msgid is invalid", null);
            return false;
        }
        if (this.f254801b == null) {
            m2.e("MicroMsg.ChooseMsgFileHelper", "msgIdToMsgFile is null, return", null);
            return false;
        }
        m2.j("MicroMsg.ChooseMsgFileHelper", "msgIdToFilePath remove msgId:%d", Long.valueOf(j16));
        ((ConcurrentHashMap) this.f254801b).remove(Long.valueOf(j16));
        return true;
    }

    public synchronized void f(long j16) {
        Set set = this.f254803d;
        if (set != null) {
            set.remove(Long.valueOf(j16));
        }
    }
}
