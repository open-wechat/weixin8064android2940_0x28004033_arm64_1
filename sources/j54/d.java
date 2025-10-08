package j54;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import com.tencent.wechat.aff.status.StatusStorageManager;
import gf5.k90;
import gf5.l90;
import gf5.m90;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.o;
import nt0.kc;
import p64.f1;
import ph5.p0;
import wk5.n0;

/* loaded from: classes10.dex */
public final class d implements a {

    /* renamed from: a */
    public final a f277349a;

    /* renamed from: b */
    public final ArrayList f277350b = new ArrayList();

    public d(a aVar) {
        this.f277349a = aVar;
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "init: ", null);
    }

    public static /* synthetic */ void y(d dVar, int i16, String str, String str2, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            str2 = f1.a();
        }
        dVar.x(i16, str, str2);
    }

    @Override // h54.a
    public void a(h54.b observer) {
        o.g(observer, "observer");
        ArrayList arrayList = this.f277350b;
        arrayList.add(observer);
        StringBuilder sb6 = new StringBuilder("[observe] stack = ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        sb6.append(", this = ");
        sb6.append(this);
        sb6.append(", observers size = ");
        sb6.append(arrayList.size());
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), null);
    }

    @Override // j54.a
    public b64.f c(String str) {
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "getLatestStatusByUserName: failed", null);
            return null;
        }
        LinkedList linkedList = StatusStorageManager.getInstance().selectStatusInfoWithUsername(str, 0, -1, kc.c() - Downloads.MAX_RETYR_AFTER).f242262g;
        o.f(linkedList, "getInfo(...)");
        ArrayList arrayList = (ArrayList) z(linkedList, u44.c.f369894a.a());
        arrayList.size();
        if (true ^ arrayList.isEmpty()) {
            return r44.f.e(r44.f.f341984a, (k90) arrayList.get(0), null, 2, null);
        }
        return null;
    }

    @Override // j54.a
    public boolean d(String userName, int i16) {
        o.g(userName, "userName");
        String str = "MicroMsg.TextStatus.StatusInfoAffStorage";
        if ((userName.length() == 0) || i16 <= 0) {
            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "deleteByCreateTime: failed, " + userName + ", " + i16, null);
            return false;
        }
        a aVar = this.f277349a;
        Boolean boolValueOf = aVar != null ? Boolean.valueOf(aVar.d(userName, i16)) : null;
        m90 m90VarSelectStatusInfoWithUsername = StatusStorageManager.getInstance().selectStatusInfoWithUsername(userName, 0, -1, 0L);
        LinkedList linkedList = m90VarSelectStatusInfoWithUsername.f242262g;
        Iterator it = linkedList.iterator();
        String strE = "";
        while (it.hasNext()) {
            k90 k90Var = (k90) it.next();
            long j16 = k90Var.f241575g;
            k90Var.e();
            long j17 = k90Var.f241575g;
            h54.o oVar = h54.o.f259209a;
            String str2 = str;
            if (j17 < i16 * 1000) {
                m90 m90VarDeleteStatusInfoWithId = StatusStorageManager.getInstance().deleteStatusInfoWithId(k90Var.e(), -1);
                if ((m90VarDeleteStatusInfoWithId != null ? m90VarDeleteStatusInfoWithId.f242259d : false) && (strE = k90Var.e()) == null) {
                    strE = "";
                }
                m2.j(str2, "[deleteByCreateTime] statusId = " + k90Var.e() + ", affResult = " + Boolean.valueOf(m90VarSelectStatusInfoWithUsername.f242259d), null);
                str = str2;
            } else {
                str = str2;
            }
        }
        m2.o(str, "[deleteByCreateTime] userName = " + userName + ", createTimeLimit = " + i16 + ", uncheck size = " + linkedList.size() + ", oldResult = " + boolValueOf + ", affResult = " + Boolean.valueOf(m90VarSelectStatusInfoWithUsername.f242259d), new Object[0]);
        boolean z16 = m90VarSelectStatusInfoWithUsername.f242259d;
        if (!n0.K(strE)) {
            y(this, 5, strE, null, 4, null);
        }
        return z16;
    }

    @Override // j54.a
    public int e() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0037  */
    @Override // j54.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean f(b64.f r8) {
        /*
            r7 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r8, r0)
            r44.f r0 = r44.f.f341984a
            gf5.k90 r0 = r0.h(r8)
            b64.f r1 = r7.w(r8)
            if (r1 == 0) goto L16
            long r2 = r1.systemRowid
            r8.systemRowid = r2
        L16:
            j54.a r2 = r7.f277349a
            r3 = 0
            r4 = 0
            if (r1 != 0) goto L28
            if (r2 == 0) goto L37
            r5 = 2
            boolean r8 = j54.a.q(r2, r8, r3, r5, r4)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L38
        L28:
            long r5 = r1.systemRowid
            r8.systemRowid = r5
            if (r2 == 0) goto L37
            boolean r8 = r2.f(r8)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L38
        L37:
            r8 = r4
        L38:
            com.tencent.wechat.aff.status.StatusStorageManager r2 = com.tencent.wechat.aff.status.StatusStorageManager.getInstance()
            gf5.m90 r2 = r2.insertOrReplaceInfo(r0)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "[replace] iconId = "
            r5.<init>(r6)
            java.lang.String r6 = r0.getIconId()
            r5.append(r6)
            java.lang.String r6 = ", statusId = "
            r5.append(r6)
            java.lang.String r6 = r0.e()
            r5.append(r6)
            java.lang.String r6 = ", topicId = "
            r5.append(r6)
            java.lang.String r6 = r0.getTopicId()
            r5.append(r6)
            java.lang.String r6 = ", oldItem exist = "
            r5.append(r6)
            if (r1 == 0) goto L6f
            r1 = 1
            goto L70
        L6f:
            r1 = r3
        L70:
            r5.append(r1)
            java.lang.String r1 = ", oldResult = "
            r5.append(r1)
            r5.append(r8)
            java.lang.String r8 = ", affResult = "
            r5.append(r8)
            if (r2 == 0) goto L88
            boolean r8 = r2.f242259d
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r8)
        L88:
            r5.append(r4)
            java.lang.String r8 = r5.toString()
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r3 = "MicroMsg.TextStatus.StatusInfoAffStorage"
            com.tencent.mm.sdk.platformtools.m2.o(r3, r8, r1)
            boolean r8 = r2.f242259d
            if (r8 == 0) goto Lab
            r2 = 4
            java.lang.String r3 = r0.e()
            java.lang.String r0 = "getStatusId(...)"
            kotlin.jvm.internal.o.f(r3, r0)
            r4 = 0
            r5 = 4
            r6 = 0
            r1 = r7
            y(r1, r2, r3, r4, r5, r6)
        Lab:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j54.d.f(b64.f):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f5 A[PHI: r9
  0x00f5: PHI (r9v9 boolean) = (r9v6 boolean), (r9v12 boolean) binds: [B:82:0x00f3, B:74:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j54.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List g(java.lang.String r20, java.lang.String r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j54.d.g(java.lang.String, java.lang.String, boolean):java.util.List");
    }

    @Override // j54.a
    public List h(String str, ArrayList arrayList) {
        LinkedList linkedList = StatusStorageManager.getInstance().selectStatusInfoWithUsername("", 0, -1, -1L).f242262g;
        o.f(linkedList, "getInfo(...)");
        List listZ = z(linkedList, false);
        StringBuilder sb6 = new StringBuilder("[getByIconId] iconId=");
        sb6.append(str);
        sb6.append(", uncheck statusInfos size = ");
        ArrayList arrayList2 = (ArrayList) listZ;
        sb6.append(arrayList2.size());
        sb6.append(", excludeUserNames=");
        sb6.append(arrayList);
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), null);
        if (!(!listZ.isEmpty())) {
            return p0.f327427d;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            k90 k90Var = (k90) it.next();
            if (!(arrayList != null && arrayList.contains(k90Var.f())) && k90Var.getIconId().equals(str)) {
                arrayList3.add(r44.f.e(r44.f.f341984a, k90Var, null, 2, null));
            }
        }
        return arrayList3;
    }

    @Override // j54.a
    public b64.f j(String str, int i16) {
        Object next;
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "getLatestStatusByUserName: failed", null);
            return null;
        }
        LinkedList linkedList = StatusStorageManager.getInstance().selectStatusInfoWithUsername(str, 0, -1, kc.c() - Downloads.MAX_RETYR_AFTER).f242262g;
        o.f(linkedList, "getInfo(...)");
        Iterator it = ((ArrayList) z(linkedList, u44.c.f369894a.a())).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            long j16 = ((k90) next).f241575g;
            h54.o oVar = h54.o.f259209a;
            if (j16 == ((long) i16) * 1000) {
                break;
            }
        }
        k90 k90Var = (k90) next;
        if (k90Var == null) {
            return null;
        }
        return r44.f.e(r44.f.f341984a, k90Var, null, 2, null);
    }

    @Override // j54.a
    public void k(String str, String str2) {
        boolean z16 = false;
        if (!(str2 == null || str2.length() == 0)) {
            if (!(str == null || str.length() == 0)) {
                a aVar = this.f277349a;
                if (aVar != null) {
                    aVar.k(str, str2);
                }
                m90 m90VarSelectStatusInfoWithId = StatusStorageManager.getInstance().selectStatusInfoWithId(str2);
                LinkedList<k90> linkedList = m90VarSelectStatusInfoWithId != null ? m90VarSelectStatusInfoWithId.f242262g : null;
                if (linkedList == null || linkedList.isEmpty()) {
                    m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "markRead: skip", null);
                } else {
                    for (k90 k90Var : linkedList) {
                        if (!k90Var.f241579n) {
                            k90Var.f241579n = true;
                            k90Var.f241585t[8] = true;
                            m90 m90VarInsertOrReplaceInfo = StatusStorageManager.getInstance().insertOrReplaceInfo(k90Var);
                            StringBuilder sb6 = new StringBuilder("[markRead] updateResult = ");
                            sb6.append(m90VarInsertOrReplaceInfo != null ? Boolean.valueOf(m90VarInsertOrReplaceInfo.f242259d) : null);
                            sb6.append(", ");
                            sb6.append(k90Var.e());
                            sb6.append(", ");
                            sb6.append(k90Var.f241580o);
                            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), null);
                            z16 = true;
                        }
                    }
                }
                StringBuilder sb7 = new StringBuilder("markReadByStatusId: ");
                sb7.append(z16);
                sb7.append(", size=");
                sb7.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
                sb7.append(", ");
                sb7.append(str);
                sb7.append(", ");
                sb7.append(str2);
                m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb7.toString(), null);
                if (z16) {
                    y(this, 3, str2, null, 4, null);
                    return;
                }
                return;
            }
        }
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "markReadByStatusId: failed, " + str + ", " + str2, null);
    }

    @Override // j54.a
    public boolean l(String userName) {
        o.g(userName, "userName");
        if (userName.length() == 0) {
            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "deleteByUserName: failed", null);
            return false;
        }
        a aVar = this.f277349a;
        Boolean boolValueOf = aVar != null ? Boolean.valueOf(aVar.l(userName)) : null;
        m90 m90VarDeleteStatusInfoWithUsername = StatusStorageManager.getInstance().deleteStatusInfoWithUsername(userName, 0);
        StringBuilder sb6 = new StringBuilder("[deleteByUserName] userName = ");
        sb6.append(userName);
        sb6.append(", oldResult = ");
        sb6.append(boolValueOf);
        sb6.append(", affResult = ");
        sb6.append(m90VarDeleteStatusInfoWithUsername != null ? Boolean.valueOf(m90VarDeleteStatusInfoWithUsername.f242259d) : null);
        sb6.append(' ');
        m2.o("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), new Object[0]);
        boolean z16 = m90VarDeleteStatusInfoWithUsername.f242259d;
        y(this, 5, "", null, 4, null);
        return z16;
    }

    @Override // j54.a
    public int m(String str) {
        l90 l90Var = new l90();
        int i16 = 0;
        l90Var.f241932e = 0;
        boolean[] zArr = l90Var.f241936i;
        zArr[2] = true;
        l90Var.f241934g = System.currentTimeMillis() - Downloads.MAX_RETYR_AFTER;
        zArr[4] = true;
        l90Var.f241933f = Integer.MAX_VALUE;
        zArr[3] = true;
        m90 m90VarSelectStatusInfo = StatusStorageManager.getInstance().selectStatusInfo(l90Var);
        LinkedList linkedList = m90VarSelectStatusInfo.f242262g;
        o.f(linkedList, "getInfo(...)");
        List listZ = z(linkedList, false);
        StringBuilder sb6 = new StringBuilder("[getStatusTotalNum] origin size=");
        sb6.append(m90VarSelectStatusInfo.f242262g.size());
        sb6.append(", statusInfos size = ");
        ArrayList arrayList = (ArrayList) listZ;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), null);
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((k90) it.next()).f().equals(str)) {
                    i16++;
                }
            }
        }
        return i16;
    }

    @Override // j54.a
    public List n(String str) {
        boolean z16 = str == null || str.length() == 0;
        p0 p0Var = p0.f327427d;
        if (z16) {
            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "getAllStatusByUserName: failed", null);
            return p0Var;
        }
        boolean zA = u44.c.f369894a.a();
        LinkedList linkedList = StatusStorageManager.getInstance().selectStatusInfoWithUsername(str, 0, zA ? -1 : 1, kc.c() - Downloads.MAX_RETYR_AFTER).f242262g;
        if (linkedList.size() <= 0) {
            return p0Var;
        }
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "[getAllStatusByUserName] " + str + ", size = " + linkedList.size(), null);
        ArrayList arrayList = new ArrayList();
        r44.f fVar = r44.f.f341984a;
        if (!zA) {
            k90 k90Var = (k90) ph5.n0.V(linkedList);
            o.d(k90Var);
            arrayList.add(r44.f.e(fVar, k90Var, null, 2, null));
            return arrayList;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            k90 k90Var2 = (k90) it.next();
            o.d(k90Var2);
            arrayList.add(r44.f.e(fVar, k90Var2, null, 2, null));
        }
        return arrayList;
    }

    @Override // j54.a
    public int o(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        return StatusStorageManager.getInstance().selectStatusInfoWithUsername(str, 0, u44.c.f369894a.a() ? -1 : 1, kc.c() - Downloads.MAX_RETYR_AFTER).f242262g.size();
    }

    @Override // j54.a
    public boolean p(b64.f item, boolean z16) {
        Boolean bool;
        String str;
        boolean z17;
        String str2;
        boolean zI;
        o.g(item, "item");
        k90 k90VarH = r44.f.f341984a.h(item);
        a aVar = this.f277349a;
        if (aVar != null) {
            b64.f fVarW = w(item);
            if (fVarW == null) {
                zI = a.q(aVar, item, false, 2, null);
            } else {
                item.systemRowid = fVarW.systemRowid;
                zI = a.i(aVar, item, false, 2, null);
            }
            StringBuilder sb6 = new StringBuilder("update: oldItem exist= ");
            sb6.append(fVarW != null);
            sb6.append(", oldResult = ");
            sb6.append(zI);
            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), null);
        }
        if (!o.b(k90VarH.f(), f1.a()) || x8.K0(k90VarH.e())) {
            bool = null;
        } else {
            String strF = k90VarH.f();
            o.f(strF, "getUserName(...)");
            long j16 = k90VarH.f241575g;
            if ((strF.length() == 0) || j16 <= 0) {
                str = ", ";
                m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "deleteTempStatusInfo: failed, " + strF + str + j16, null);
                z17 = false;
            } else {
                str = ", ";
                long j17 = j16;
                Iterator it = StatusStorageManager.getInstance().selectStatusInfoWithUsername(strF, 0, -1, j17).f242262g.iterator();
                z17 = false;
                while (it.hasNext()) {
                    k90 k90Var = (k90) it.next();
                    k90Var.f();
                    k90Var.e();
                    k90Var.getIconId();
                    String str3 = strF;
                    long j18 = j17;
                    if (k90Var.f241575g == j18) {
                        str2 = str3;
                        if (o.b(k90Var.f(), str2)) {
                            z17 = StatusStorageManager.getInstance().deleteTempStatusInfo(str2, j18, -1).f242259d;
                            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "[deleteTempStatusInfo] " + z17 + ", statusId = " + k90Var.e() + str + j18 + ',', null);
                            j17 = j18;
                            strF = str2;
                        }
                    } else {
                        str2 = str3;
                    }
                    j17 = j18;
                    strF = str2;
                }
            }
            bool = null;
            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "[update]: deleteTemp success=" + z17 + ", statusId=, iconId=" + k90VarH.getIconId() + str + item.field_CreateTime, null);
        }
        m90 m90VarInsertOrReplaceInfo = StatusStorageManager.getInstance().insertOrReplaceInfo(k90VarH);
        if (z16) {
            String strF2 = k90VarH.f();
            o.f(strF2, "getUserName(...)");
            d(strF2, item.field_CreateTime);
        }
        StringBuilder sb7 = new StringBuilder("[update] user = ");
        sb7.append(k90VarH.f());
        sb7.append(", statusId = ");
        sb7.append(k90VarH.e());
        sb7.append(", needDeleteExistData=");
        sb7.append(z16);
        sb7.append(", affResult = ");
        sb7.append(m90VarInsertOrReplaceInfo != null ? Boolean.valueOf(m90VarInsertOrReplaceInfo.f242259d) : bool);
        m2.o("MicroMsg.TextStatus.StatusInfoAffStorage", sb7.toString(), new Object[0]);
        boolean z18 = m90VarInsertOrReplaceInfo.f242259d;
        if (z18) {
            String strE = k90VarH.e();
            o.f(strE, "getStatusId(...)");
            y(this, 3, strE, null, 4, null);
        }
        return z18;
    }

    @Override // j54.a
    public b64.f r(String statusId) {
        o.g(statusId, "statusId");
        LinkedList linkedList = StatusStorageManager.getInstance().selectStatusInfoWithId(statusId).f242262g;
        o.f(linkedList, "getInfo(...)");
        List listZ = z(linkedList, u44.c.f369894a.a());
        StringBuilder sb6 = new StringBuilder("[getByStatusId] ");
        sb6.append(statusId);
        sb6.append(", size = ");
        ArrayList arrayList = (ArrayList) listZ;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), null);
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return r44.f.e(r44.f.f341984a, (k90) arrayList.get(0), null, 2, null);
    }

    @Override // j54.a
    public boolean s(String userName, String statusId) {
        o.g(userName, "userName");
        o.g(statusId, "statusId");
        if (userName.length() == 0) {
            m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "deleteByStatusId: failed, ".concat(statusId), null);
            return false;
        }
        a aVar = this.f277349a;
        Boolean boolValueOf = aVar != null ? Boolean.valueOf(aVar.s(userName, statusId)) : null;
        m90 m90VarDeleteStatusInfoWithId = StatusStorageManager.getInstance().deleteStatusInfoWithId(statusId, 0);
        StringBuilder sb6 = new StringBuilder("[deleteByStatusId] statusId = ");
        sb6.append(statusId);
        sb6.append(", oldResult = ");
        sb6.append(boolValueOf);
        sb6.append(", affResult = ");
        sb6.append(m90VarDeleteStatusInfoWithId != null ? Boolean.valueOf(m90VarDeleteStatusInfoWithId.f242259d) : null);
        m2.o("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), new Object[0]);
        boolean z16 = m90VarDeleteStatusInfoWithId.f242259d;
        y(this, 5, statusId, null, 4, null);
        return z16;
    }

    @Override // j54.a
    public boolean t() {
        long jC = kc.c() - Downloads.MAX_RETYR_AFTER;
        l90 l90Var = new l90();
        l90Var.f241932e = 0;
        boolean[] zArr = l90Var.f241936i;
        zArr[2] = true;
        l90Var.f241933f = Integer.MAX_VALUE;
        zArr[3] = true;
        l90Var.f241934g = jC;
        zArr[4] = true;
        m90 m90VarSelectStatusInfo = StatusStorageManager.getInstance().selectStatusInfo(l90Var);
        LinkedList linkedList = m90VarSelectStatusInfo.f242262g;
        o.f(linkedList, "getInfo(...)");
        List listZ = z(linkedList, false);
        StringBuilder sb6 = new StringBuilder("[hasOtherFriendsStatusUnRead] origin size=");
        sb6.append(m90VarSelectStatusInfo.f242262g.size());
        sb6.append(", uncheck statusInfos size = ");
        ArrayList arrayList = (ArrayList) listZ;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k90 k90Var = (k90) it.next();
            if (!k90Var.f().equals(f1.a()) && !k90Var.f241579n) {
                return true;
            }
        }
        return false;
    }

    @Override // j54.a
    public boolean u(b64.f item, boolean z16) {
        LinkedList linkedList;
        o.g(item, "item");
        k90 k90VarH = r44.f.f341984a.h(item);
        String str = item.field_UserName;
        boolean zEquals = Objects.equals(str, f1.a());
        if (zEquals && z16) {
            StatusStorageManager.getInstance().deleteStatusInfoWithUsername(f1.a(), k90VarH.f241580o);
        }
        k90 k90Var = null;
        a aVar = this.f277349a;
        Boolean boolValueOf = aVar != null ? Boolean.valueOf(a.q(aVar, item, false, 2, null)) : null;
        m90 m90VarInsertOrReplaceInfo = StatusStorageManager.getInstance().insertOrReplaceInfo(k90VarH);
        if (z16) {
            String strF = k90VarH.f();
            o.f(strF, "getUserName(...)");
            d(strF, item.field_CreateTime);
        }
        StringBuilder sb6 = new StringBuilder("[insert] username = ");
        sb6.append(k90VarH.f());
        sb6.append(", iconId = ");
        sb6.append(k90VarH.getIconId());
        sb6.append(", statusId = ");
        sb6.append(k90VarH.e());
        sb6.append(", topicId = ");
        sb6.append(k90VarH.getTopicId());
        sb6.append(", createTimeMs = ");
        sb6.append(k90VarH.f241575g);
        sb6.append(", needDeleteExistData=");
        sb6.append(z16);
        sb6.append(", oldResult = ");
        sb6.append(boolValueOf);
        sb6.append(", affResult = ");
        sb6.append(m90VarInsertOrReplaceInfo != null ? Boolean.valueOf(m90VarInsertOrReplaceInfo.f242259d) : null);
        m2.o("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), new Object[0]);
        boolean z17 = m90VarInsertOrReplaceInfo.f242259d;
        if (z17) {
            if (zEquals && o.b(k90VarH.e(), "")) {
                m90 m90VarSelectStatusInfoWithUsername = StatusStorageManager.getInstance().selectStatusInfoWithUsername(str, 0, 1, -1L);
                if (m90VarSelectStatusInfoWithUsername != null && (linkedList = m90VarSelectStatusInfoWithUsername.f242262g) != null) {
                    k90Var = (k90) ph5.n0.Y(linkedList, 0);
                }
                if (k90Var != null) {
                    String strE = k90Var.e();
                    o.f(strE, "getStatusId(...)");
                    y(this, 2, strE, null, 4, null);
                }
            } else {
                String strE2 = k90VarH.e();
                o.f(strE2, "getStatusId(...)");
                y(this, 2, strE2, null, 4, null);
            }
        }
        return z17;
    }

    @Override // j54.a
    public List v(String str, ArrayList arrayList) {
        LinkedList linkedList = StatusStorageManager.getInstance().selectStatusInfoWithUsername("", 0, -1, -1L).f242262g;
        o.f(linkedList, "getInfo(...)");
        List listZ = z(linkedList, false);
        StringBuilder sb6 = new StringBuilder("[getByClusterId] clusterId = ");
        sb6.append(str);
        sb6.append(", size = ");
        ArrayList arrayList2 = (ArrayList) listZ;
        sb6.append(arrayList2.size());
        m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", sb6.toString(), null);
        if (!(!listZ.isEmpty())) {
            return p0.f327427d;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            k90 k90Var = (k90) it.next();
            if (!(arrayList != null && arrayList.contains(k90Var.f())) && o.b(b64.c.d(k90Var), str)) {
                arrayList3.add(r44.f.e(r44.f.f341984a, k90Var, null, 2, null));
            }
        }
        return arrayList3;
    }

    public final b64.f w(b64.f newStatusItem) {
        o.g(newStatusItem, "newStatusItem");
        b64.f fVarR = null;
        a aVar = this.f277349a;
        if (aVar == null) {
            return null;
        }
        if (!newStatusItem.O0()) {
            String field_StatusID = newStatusItem.field_StatusID;
            o.f(field_StatusID, "field_StatusID");
            fVarR = aVar.r(field_StatusID);
        }
        return (fVarR == null && o.b(newStatusItem.field_UserName, f1.a())) ? aVar.j(newStatusItem.field_UserName, newStatusItem.field_CreateTime) : fVarR;
    }

    public final void x(int i16, String statusId, String targetKey) {
        o.g(statusId, "statusId");
        o.g(targetKey, "targetKey");
        ArrayList arrayList = this.f277350b;
        if (arrayList.size() == 0) {
            return;
        }
        m2.o("MicroMsg.TextStatus.StatusInfoAffStorage", "notifyObserves observers size = " + arrayList.size() + ", eventId=" + i16 + ", targetKey=" + targetKey + ", statusId=" + statusId, new Object[0]);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((h54.b) it.next()).H3(targetKey, i16, statusId);
        }
    }

    public final List z(List list, boolean z16) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k90 k90Var = (k90) it.next();
            if (!x8.K0(k90Var.e())) {
                if (!(k90Var.f241575g + ((long) Downloads.MAX_RETYR_AFTER) < kc.c())) {
                    if (z16) {
                        arrayList.add(k90Var);
                    } else {
                        String strF = k90Var.f();
                        k90 k90Var2 = (k90) map.get(strF);
                        if (k90Var2 == null) {
                            o.d(strF);
                            map.put(strF, k90Var);
                        } else if (k90Var.f241575g >= k90Var2.f241575g) {
                            o.d(strF);
                            map.put(strF, k90Var);
                        }
                    }
                }
            }
        }
        if (z16) {
            return arrayList;
        }
        Iterator it5 = map.values().iterator();
        while (it5.hasNext()) {
            arrayList.add((k90) it5.next());
        }
        return arrayList;
    }
}
