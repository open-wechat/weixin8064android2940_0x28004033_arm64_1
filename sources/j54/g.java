package j54;

import android.database.Cursor;
import android.text.TextUtils;
import b64.m;
import b64.n;
import b64.p;
import b64.q;
import com.tencent.mm.sdk.platformtools.m2;
import e64.x;
import ht4.i0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.h;
import ph5.g0;
import wk5.n0;

/* loaded from: classes9.dex */
public final class g implements a {

    /* renamed from: a */
    public final i0 f277353a;

    /* renamed from: b */
    public final a f277354b;

    /* renamed from: c */
    public final oh5.g f277355c;

    /* renamed from: d */
    public final HashMap f277356d;

    public g(i0 db6, a aVar) {
        o.g(db6, "db");
        this.f277353a = db6;
        this.f277354b = aVar;
        this.f277355c = h.a(new e(this));
        this.f277356d = new HashMap();
    }

    @Override // h54.a
    public void a(h54.b observer) {
        o.g(observer, "observer");
        f fVar = new f(observer);
        w().add(fVar);
        this.f277356d.put(observer, fVar);
    }

    @Override // j54.a
    public b64.f c(String str) {
        return w().G0(str);
    }

    @Override // j54.a
    public boolean d(String userName, int i16) {
        b64.f fVar;
        o.g(userName, "userName");
        a aVar = this.f277354b;
        if (aVar != null) {
            aVar.d(userName, i16);
        }
        q qVarW = w();
        qVarW.getClass();
        boolean z16 = qVarW.f12830d.delete("TextStatus", "UserName = ? and CreateTime<?", new String[]{userName, String.valueOf(i16)}) > 0;
        m2.j("MicroMsg.TextStatus.TextStatusStorage", "deleteByCreateTime " + userName + ' ' + i16 + ", " + z16, null);
        if (z16 && (fVar = (b64.f) qVarW.x0().get(userName)) != null && fVar.field_CreateTime < i16) {
            qVarW.x0().remove(userName);
            qVarW.doNotify(userName);
        }
        return z16;
    }

    @Override // j54.a
    public int e() {
        q qVarW = w();
        Collection<b64.f> collectionValues = qVarW.x0().values();
        o.f(collectionValues, "<get-values>(...)");
        for (b64.f fVar : collectionValues) {
            o.d(fVar);
            LinkedList linkedList = ja0.i0.x(fVar, false, 1, null).f219276t;
            if (!(linkedList == null || linkedList.isEmpty())) {
                if (!(linkedList == null || linkedList.isEmpty())) {
                    String str = ((x) linkedList.get(linkedList.size() - 1)).f219375g;
                    if (str == null || str.length() == 0) {
                    }
                }
            }
            m2.j("MicroMsg.TextStatus.TextStatusStorage", "NewClusterId invalid %s", fVar.field_UserName);
            Collection<b64.f> collectionValues2 = qVarW.x0().values();
            o.f(collectionValues2, "<get-values>(...)");
            for (b64.f fVar2 : collectionValues2) {
                String str2 = fVar2.field_ClusterId;
                if (str2 == null || n0.K(str2)) {
                    m2.j("MicroMsg.TextStatus.TextStatusStorage", "cluster invalid %s", fVar2.field_UserName);
                    return 0;
                }
            }
            return 1;
        }
        return 1;
    }

    @Override // j54.a
    public boolean f(b64.f item) {
        o.g(item, "item");
        a aVar = this.f277354b;
        if (aVar != null) {
            aVar.f(item);
        }
        return w().replace(item);
    }

    @Override // j54.a
    public List g(String str, String str2, boolean z16) {
        if (z16) {
            q qVarW = w();
            qVarW.getClass();
            HashMap map = new HashMap();
            for (b64.f fVar : qVarW.x0().values()) {
                if (!o.b(str, fVar.field_IconID) && !o.b(str2, fVar.field_UserName)) {
                    if (!fVar.K0() && !TextUtils.isEmpty(b64.c.b(fVar))) {
                        r44.e eVar = (r44.e) map.get(b64.c.b(fVar));
                        if (eVar == null) {
                            String strB = b64.c.b(fVar);
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(fVar);
                            map.put(b64.c.b(fVar), new r44.e(strB, linkedList));
                        } else {
                            eVar.f341982b.add(fVar);
                        }
                    }
                    for (r44.e eVar2 : map.values()) {
                        eVar2.getClass();
                        eVar2.f341982b = new LinkedList(ph5.n0.D0(eVar2.f341982b, new r44.d()));
                    }
                }
            }
            return new LinkedList(ph5.n0.D0(map.values(), new p()));
        }
        q qVarW2 = w();
        qVarW2.getClass();
        HashMap map2 = new HashMap();
        for (b64.f fVar2 : qVarW2.x0().values()) {
            o.d(fVar2);
            if (!o.b(str, b64.c.b(fVar2)) && !o.b(str2, fVar2.field_UserName)) {
                if (!fVar2.K0() && !TextUtils.isEmpty(b64.c.b(fVar2))) {
                    r44.e eVar3 = (r44.e) map2.get(b64.c.b(fVar2));
                    if (eVar3 == null) {
                        String strB2 = b64.c.b(fVar2);
                        LinkedList linkedList2 = new LinkedList();
                        linkedList2.add(fVar2);
                        map2.put(b64.c.b(fVar2), new r44.e(strB2, linkedList2));
                    } else {
                        eVar3.f341982b.add(fVar2);
                    }
                }
                for (r44.e eVar4 : map2.values()) {
                    eVar4.getClass();
                    eVar4.f341982b = new LinkedList(ph5.n0.D0(eVar4.f341982b, new r44.d()));
                }
            }
        }
        return new LinkedList(ph5.n0.D0(map2.values(), new b64.o()));
    }

    @Override // j54.a
    public List h(String str, ArrayList arrayList) {
        q qVarW = w();
        qVarW.getClass();
        ArrayList arrayList2 = new ArrayList();
        if (!(str == null || n0.K(str))) {
            for (b64.f fVar : qVarW.x0().values()) {
                if (o.b(fVar.field_IconID, str) && !fVar.K0() && (arrayList == null || !arrayList.contains(fVar.field_UserName))) {
                    arrayList2.add(fVar);
                }
            }
            if (arrayList2.size() > 1) {
                g0.t(arrayList2, new m());
            }
        }
        return arrayList2;
    }

    @Override // j54.a
    public b64.f j(String str, int i16) {
        q qVarW = w();
        qVarW.getClass();
        b64.f fVar = null;
        if (str != null && i16 > 0) {
            Cursor cursorJ = qVarW.f12830d.j("select rowid, * from TextStatus where UserName = ? and CreateTime = ?", new String[]{str, String.valueOf(i16)});
            if (cursorJ != null) {
                if (cursorJ.moveToNext()) {
                    b64.f fVar2 = new b64.f();
                    fVar2.convertFrom(cursorJ);
                    fVar = fVar2;
                }
                cursorJ.close();
            }
        }
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x004e  */
    @Override // j54.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            j54.a r0 = r9.f277354b
            if (r0 == 0) goto L7
            r0.k(r10, r11)
        L7:
            b64.q r0 = r9.w()
            r0.getClass()
            r1 = 1
            r2 = 0
            if (r11 == 0) goto L1b
            int r3 = r11.length()
            if (r3 != 0) goto L19
            goto L1b
        L19:
            r3 = r2
            goto L1c
        L1b:
            r3 = r1
        L1c:
            r4 = 0
            java.lang.String r5 = "MicroMsg.TextStatus.TextStatusStorage"
            java.lang.String r6 = ", "
            if (r3 != 0) goto L6f
            if (r10 == 0) goto L2e
            int r3 = r10.length()
            if (r3 != 0) goto L2c
            goto L2e
        L2c:
            r3 = r2
            goto L2f
        L2e:
            r3 = r1
        L2f:
            if (r3 == 0) goto L32
            goto L6f
        L32:
            b64.f r3 = r0.G0(r10)
            if (r3 == 0) goto L50
            java.lang.String r7 = r3.field_UserName
            boolean r7 = kotlin.jvm.internal.o.b(r7, r10)
            if (r7 == 0) goto L4e
            int r7 = r3.field_state
            int r8 = b64.f.f12814r2
            if (r7 == r8) goto L4e
            r3.field_state = r8
            java.lang.String[] r2 = new java.lang.String[r2]
            r0.update(r3, r2)
            goto L4f
        L4e:
            r1 = r2
        L4f:
            r2 = r1
        L50:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "markReadByStatusId "
            r0.<init>(r1)
            r0.append(r10)
            r0.append(r6)
            r0.append(r11)
            r0.append(r6)
            r0.append(r2)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)
            goto L87
        L6f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "markReadByStatusId: failed, "
            r0.<init>(r1)
            r0.append(r10)
            r0.append(r6)
            r0.append(r11)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j54.g.k(java.lang.String, java.lang.String):void");
    }

    @Override // j54.a
    public boolean l(String userName) {
        o.g(userName, "userName");
        a aVar = this.f277354b;
        if (aVar != null) {
            aVar.l(userName);
        }
        q qVarW = w();
        qVarW.getClass();
        boolean z16 = qVarW.f12830d.delete("TextStatus", "UserName = ?", new String[]{userName}) > 0;
        m2.o("MicroMsg.TextStatus.TextStatusStorage", "deleteByUserName " + userName + ' ' + z16, new Object[0]);
        if (z16) {
            qVarW.x0().remove(userName);
            qVarW.doNotify(userName);
        }
        return z16;
    }

    @Override // j54.a
    public int m(String str) {
        int i16 = 0;
        for (b64.f fVar : w().x0().values()) {
            if (!fVar.K0() && !fVar.field_UserName.equals(str)) {
                i16++;
            }
        }
        return i16;
    }

    @Override // j54.a
    public List n(String str) {
        b64.f fVar;
        q qVarW = w();
        qVarW.getClass();
        ArrayList arrayList = new ArrayList();
        if (!(str == null || str.length() == 0) && qVarW.x0().containsKey(str) && (fVar = (b64.f) qVarW.x0().get(str)) != null && !fVar.K0()) {
            arrayList.add(fVar);
        }
        return arrayList;
    }

    @Override // j54.a
    public int o(String str) {
        q qVarW = w();
        qVarW.getClass();
        if (!(str == null || str.length() == 0)) {
            b64.f fVar = (b64.f) qVarW.x0().get(str);
            if (fVar != null && !fVar.K0()) {
                return 1;
            }
            qVarW.x0().remove(str);
        }
        return 0;
    }

    @Override // j54.a
    public boolean p(b64.f item, boolean z16) {
        o.g(item, "item");
        a aVar = this.f277354b;
        if (aVar != null) {
            a.i(aVar, item, false, 2, null);
        }
        return w().update(item, new String[0]);
    }

    @Override // j54.a
    public b64.f r(String statusId) {
        o.g(statusId, "statusId");
        q qVarW = w();
        qVarW.getClass();
        for (b64.f fVar : qVarW.x0().values()) {
            if (o.b(fVar.field_StatusID, statusId) && !fVar.K0()) {
                return fVar;
            }
        }
        return null;
    }

    @Override // j54.a
    public boolean s(String userName, String statusId) {
        b64.f fVar;
        o.g(userName, "userName");
        o.g(statusId, "statusId");
        a aVar = this.f277354b;
        if (aVar != null) {
            aVar.s(userName, statusId);
        }
        q qVarW = w();
        qVarW.getClass();
        boolean z16 = qVarW.f12830d.delete("TextStatus", "StatusID = ?", new String[]{statusId}) > 0;
        m2.j("MicroMsg.TextStatus.TextStatusStorage", "deleteByStatusId: " + z16 + ", " + userName + ", " + statusId + ", " + z16, null);
        if (z16 && (fVar = (b64.f) qVarW.x0().get(userName)) != null && o.b(fVar.field_StatusID, statusId)) {
            qVarW.x0().remove(userName);
            qVarW.doNotify(userName);
        }
        return z16;
    }

    @Override // j54.a
    public boolean t() {
        q qVarW = w();
        qVarW.getClass();
        String strA = tf1.a.a();
        for (b64.f fVar : qVarW.x0().values()) {
            if (!o.b(fVar.field_UserName, strA) && !fVar.K0() && !fVar.P0()) {
                m2.j("MicroMsg.TextStatus.TextStatusStorage", "hasOtherFriendsStatusUnRead: " + fVar.field_StatusID + ", " + fVar.field_UserName, null);
                return true;
            }
        }
        return false;
    }

    @Override // j54.a
    public boolean u(b64.f item, boolean z16) {
        o.g(item, "item");
        a aVar = this.f277354b;
        if (aVar != null) {
            a.q(aVar, item, false, 2, null);
        }
        return w().insert(item);
    }

    @Override // j54.a
    public List v(String str, ArrayList arrayList) {
        q qVarW = w();
        qVarW.getClass();
        ArrayList arrayList2 = new ArrayList();
        if (!(str == null || n0.K(str))) {
            for (b64.f fVar : qVarW.x0().values()) {
                o.d(fVar);
                if (o.b(b64.c.b(fVar), str) && !fVar.K0() && (arrayList == null || !arrayList.contains(fVar.field_UserName))) {
                    arrayList2.add(fVar);
                }
            }
            if (arrayList2.size() > 1) {
                g0.t(arrayList2, new n());
            }
        }
        return arrayList2;
    }

    public final q w() {
        return (q) ((oh5.n) this.f277355c).getValue();
    }
}
