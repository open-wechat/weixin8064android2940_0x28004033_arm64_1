package com.tencent.mm.storage;

import android.database.Cursor;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class l3 extends ht4.l0 {

    /* renamed from: h */
    public static final String[] f183595h = {ht4.l0.getCreateSQLs(h3.E, "ContactLabel")};

    /* renamed from: d */
    public final ht4.i0 f183596d;

    /* renamed from: e */
    public HashMap f183597e;

    /* renamed from: f */
    public HashMap f183598f;

    /* renamed from: g */
    public final HashMap f183599g;

    public l3(ht4.i0 i0Var) {
        super(i0Var, h3.E, "ContactLabel", null);
        this.f183597e = null;
        this.f183598f = null;
        this.f183599g = new HashMap();
        this.f183596d = i0Var;
        i0Var.i("ContactLabel", "CREATE INDEX IF NOT EXISTS  contact_label_createtime_index ON ContactLabel ( createTime )");
    }

    public static String e1(String str, h3 h3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "genNotifyString() called with: action = [" + str + "], item = [" + h3Var + "]", null);
        if (h3Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h3Var);
        return g1(str, arrayList);
    }

    public static String g1(String str, List list) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "genNotifyString() called with: action = [" + str + "], ids = [" + list + "]", null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" ");
        if (list == null || list.size() <= 0) {
            return null;
        }
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            h3 h3Var = (h3) list.get(i16);
            if (h3Var != null) {
                sb6.append(h3Var.field_labelID);
                if (i16 < size - 1) {
                    sb6.append(" ");
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "cpan[genNotifyString] event:%s", sb6.toString());
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00e0 A[PHI: r14
  0x00e0: PHI (r14v7 android.database.Cursor) = (r14v6 android.database.Cursor), (r14v8 android.database.Cursor) binds: [B:125:0x00f8, B:118:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0135 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean D2(java.util.List r18) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.l3.D2(java.util.List):boolean");
    }

    public void G0() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f183597e = null;
        this.f183598f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0078 A[PHI: r3
  0x0078: PHI (r3v3 android.database.Cursor) = (r3v2 android.database.Cursor), (r3v5 android.database.Cursor) binds: [B:51:0x0076, B:44:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.storage.h3 G1(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getLabelByID() called with: labelID = ["
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.Label.ContactLabelStorage"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.String r6 = "labelID =?"
            java.lang.String[] r7 = new java.lang.String[]{r13}
            r13 = 1
            r0 = 0
            ht4.i0 r3 = r12.f183596d     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r4 = "ContactLabel"
            r5 = 6
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "labelID"
            r5[r0] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "createTime"
            r5[r13] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "isTemporary"
            r9 = 2
            r5[r9] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "labelName"
            r9 = 3
            r5[r9] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "labelPYFull"
            r9 = 4
            r5[r9] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "labelPYShort"
            r9 = 5
            r5[r9] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 2
            android.database.Cursor r3 = r3.k(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            if (r3 == 0) goto L62
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7c
            if (r4 == 0) goto L62
            com.tencent.mm.storage.h3 r4 = new com.tencent.mm.storage.h3     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7c
            r4.<init>()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7c
            r4.convertFrom(r3)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7c
            r3.close()
            return r4
        L60:
            r4 = move-exception
            goto L69
        L62:
            if (r3 == 0) goto L7b
            goto L78
        L65:
            r13 = move-exception
            goto L7e
        L67:
            r4 = move-exception
            r3 = r2
        L69:
            java.lang.String r5 = "cpan[getLabelByID] exception %s"
            java.lang.Object[] r13 = new java.lang.Object[r13]     // Catch: java.lang.Throwable -> L7c
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7c
            r13[r0] = r4     // Catch: java.lang.Throwable -> L7c
            com.tencent.mm.sdk.platformtools.m2.s(r1, r5, r13)     // Catch: java.lang.Throwable -> L7c
            if (r3 == 0) goto L7b
        L78:
            r3.close()
        L7b:
            return r2
        L7c:
            r13 = move-exception
            r2 = r3
        L7e:
            if (r2 == 0) goto L83
            r2.close()
        L83:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.l3.G1(java.lang.String):com.tencent.mm.storage.h3");
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: H2 */
    public boolean update(h3 h3Var, String... strArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "update() called with: item = [" + h3Var + "], keys = [" + strArr + "]", null);
        return J2(true, h3Var, strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0078 A[PHI: r3
  0x0078: PHI (r3v3 android.database.Cursor) = (r3v2 android.database.Cursor), (r3v5 android.database.Cursor) binds: [B:51:0x0076, B:44:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.storage.h3 J1(java.lang.String r13) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getLabelByStr() called with: label = ["
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.Label.ContactLabelStorage"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.String r6 = "labelName =?"
            java.lang.String[] r7 = new java.lang.String[]{r13}
            r13 = 1
            r0 = 0
            ht4.i0 r3 = r12.f183596d     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r4 = "ContactLabel"
            r5 = 6
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "labelID"
            r5[r0] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "createTime"
            r5[r13] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "isTemporary"
            r9 = 2
            r5[r9] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "labelName"
            r9 = 3
            r5[r9] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "labelPYFull"
            r9 = 4
            r5[r9] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.lang.String r8 = "labelPYShort"
            r9 = 5
            r5[r9] = r8     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 2
            android.database.Cursor r3 = r3.k(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            if (r3 == 0) goto L62
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7c
            if (r4 == 0) goto L62
            com.tencent.mm.storage.h3 r4 = new com.tencent.mm.storage.h3     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7c
            r4.<init>()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7c
            r4.convertFrom(r3)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7c
            r3.close()
            return r4
        L60:
            r4 = move-exception
            goto L69
        L62:
            if (r3 == 0) goto L7b
            goto L78
        L65:
            r13 = move-exception
            goto L7e
        L67:
            r4 = move-exception
            r3 = r2
        L69:
            java.lang.String r5 = "cpan[getLabelIdByStr] exception %s"
            java.lang.Object[] r13 = new java.lang.Object[r13]     // Catch: java.lang.Throwable -> L7c
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7c
            r13[r0] = r4     // Catch: java.lang.Throwable -> L7c
            com.tencent.mm.sdk.platformtools.m2.s(r1, r5, r13)     // Catch: java.lang.Throwable -> L7c
            if (r3 == 0) goto L7b
        L78:
            r3.close()
        L7b:
            return r2
        L7c:
            r13 = move-exception
            r2 = r3
        L7e:
            if (r2 == 0) goto L83
            r2.close()
        L83:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.l3.J1(java.lang.String):com.tencent.mm.storage.h3");
    }

    public boolean J2(boolean z16, h3 h3Var, String... strArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "update() called with: notify = [" + z16 + "], item = [" + h3Var + "], keys = [" + strArr + "]", null);
        HashMap map = this.f183599g;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(h3Var.field_labelID);
        sb6.append("");
        map.remove(sb6.toString());
        boolean zUpdate = super.update(h3Var, strArr);
        if (zUpdate && z16) {
            doNotify(e1("update", h3Var));
        }
        G0();
        return zUpdate;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x007f: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:54:0x007f */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0065 A[PHI: r4
  0x0065: PHI (r4v3 android.database.Cursor) = (r4v2 android.database.Cursor), (r4v5 android.database.Cursor) binds: [B:50:0x007a, B:43:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String K1(java.lang.String r14) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r0 = "labelID"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getLabelIdByStr() called with: label = ["
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.Label.ContactLabelStorage"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            java.lang.String r7 = "labelName =?"
            java.lang.String[] r8 = new java.lang.String[]{r14}
            r14 = 0
            r1 = 1
            ht4.i0 r4 = r13.f183596d     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.lang.String r5 = "ContactLabel"
            java.lang.String[] r6 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r6[r14] = r0     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 2
            android.database.Cursor r4 = r4.k(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            if (r4 == 0) goto L63
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            if (r5 == 0) goto L63
            int r0 = r4.getColumnIndex(r0)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.String r5 = "cpan[getLabelIdByStr] label id is %s"
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            r7.<init>()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            r7.append(r0)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.String r8 = ""
            r7.append(r8)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            r6[r14] = r7     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r6)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            r4.close()
            return r0
        L61:
            r0 = move-exception
            goto L6d
        L63:
            if (r4 == 0) goto L7d
        L65:
            r4.close()
            goto L7d
        L69:
            r14 = move-exception
            goto L80
        L6b:
            r0 = move-exception
            r4 = r3
        L6d:
            java.lang.String r5 = "cpan[getLabelIdByStr] exception %s"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L7e
            r1[r14] = r0     // Catch: java.lang.Throwable -> L7e
            com.tencent.mm.sdk.platformtools.m2.s(r2, r5, r1)     // Catch: java.lang.Throwable -> L7e
            if (r4 == 0) goto L7d
            goto L65
        L7d:
            return r3
        L7e:
            r14 = move-exception
            r3 = r4
        L80:
            if (r3 == 0) goto L85
            r3.close()
        L85:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.l3.K1(java.lang.String):java.lang.String");
    }

    public String M1(ArrayList arrayList) throws Throwable {
        ArrayList arrayList2 = null;
        if (arrayList != null && arrayList.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "getLabelIDList() called with: labelStr = [" + arrayList + "]", null);
            lt4.d0 d0VarH = gl.d2.f248857n.h(gl.d2.f248858o);
            d0VarH.f300465d = gl.d2.f248859p.l(arrayList).d(gl.d2.f248861r.i(0));
            List listL = d0VarH.a().l(this.f183596d);
            if (!((ArrayList) listL).isEmpty()) {
                arrayList2 = new ArrayList(listL);
            }
        }
        return kz2.n.d(arrayList2);
    }

    public boolean N2(List list) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "updateLabelListSort() called with: list = [" + list.size() + "]", null);
        W2(list, true);
        return false;
    }

    @Override // ht4.l0
    /* renamed from: O0 */
    public boolean delete(h3 h3Var, String... strArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "delete() called with: item = [" + h3Var + "], keys = [" + strArr + "]", null);
        return R0(true, h3Var, strArr);
    }

    public boolean R0(boolean z16, h3 h3Var, String... strArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "delete() called with: notify = [" + z16 + "], item = [" + h3Var + "], keys = [" + strArr + "]", null);
        boolean zDelete = super.delete(h3Var, strArr);
        if (zDelete && z16) {
            doNotify(e1("delete", h3Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "cpan[publishUpdateSearchIndexEvent]", null);
            UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
            updateSearchIndexAtOnceEvent.f52264g.f212357a = 3000L;
            updateSearchIndexAtOnceEvent.e();
        }
        G0();
        return zDelete;
    }

    public boolean S0(List list) {
        long jB;
        xu4.a0 a0Var;
        if (list == null || list.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelStorage", "cpan[deleteList] list is null.", null);
            return false;
        }
        list.size();
        ht4.i0 i0Var = this.f183596d;
        if (i0Var instanceof xu4.a0) {
            a0Var = (xu4.a0) i0Var;
            jB = a0Var.b(Thread.currentThread().getId());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "begin deleteList in a transaction, ticket = %d", Long.valueOf(jB));
        } else {
            jB = -1;
            a0Var = null;
        }
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            R0(false, (h3) list.get(i16), "labelID");
        }
        if (a0Var != null) {
            a0Var.h(jB);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "end insertOrUpdateList transaction", null);
        }
        doNotify(g1("delete", list));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "cpan[publishUpdateSearchIndexEvent]", null);
        UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
        updateSearchIndexAtOnceEvent.f52264g.f212357a = 3000L;
        updateSearchIndexAtOnceEvent.e();
        return true;
    }

    public boolean W2(List list, boolean z16) {
        long jB;
        xu4.a0 a0Var;
        if (list == null || list.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "cpan[updateLabelListSort] list is null.", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "updateLabelListSort() called with: list = [" + list.size() + "], needNotify = [" + z16 + "]", null);
        ArrayList arrayList = new ArrayList();
        ht4.i0 i0Var = this.f183596d;
        if (i0Var instanceof xu4.a0) {
            a0Var = (xu4.a0) i0Var;
            jB = a0Var.b(Thread.currentThread().getId());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "begin insertOrUpdateList in a transaction, ticket = %d", Long.valueOf(jB));
        } else {
            jB = -1;
            a0Var = null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            if (h3Var != null) {
                J2(false, h3Var, "labelID");
                arrayList.add(h3Var);
            }
        }
        if (a0Var != null) {
            a0Var.h(jB);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "end insertOrUpdateList transaction", null);
        }
        if (arrayList.size() > 0 && z16) {
            doNotify(g1("update", arrayList));
        }
        G0();
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x007f: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:54:0x007f */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0065 A[PHI: r4
  0x0065: PHI (r4v3 android.database.Cursor) = (r4v2 android.database.Cursor), (r4v5 android.database.Cursor) binds: [B:50:0x007a, B:43:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String X1(java.lang.String r14) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r0 = "labelName"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getLabelStrById() called with: id = ["
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.Label.ContactLabelStorage"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            java.lang.String r7 = "labelID =?"
            java.lang.String[] r8 = new java.lang.String[]{r14}
            r14 = 0
            r1 = 1
            ht4.i0 r4 = r13.f183596d     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.lang.String r5 = "ContactLabel"
            java.lang.String[] r6 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r6[r14] = r0     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 2
            android.database.Cursor r4 = r4.k(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            if (r4 == 0) goto L63
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            if (r5 == 0) goto L63
            int r0 = r4.getColumnIndex(r0)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.String r5 = "cpan[getLabelStrById] label string is %s"
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            r7.<init>()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            r7.append(r0)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.String r8 = ""
            r7.append(r8)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            r6[r14] = r7     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r6)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7e
            r4.close()
            return r0
        L61:
            r0 = move-exception
            goto L6d
        L63:
            if (r4 == 0) goto L7d
        L65:
            r4.close()
            goto L7d
        L69:
            r14 = move-exception
            goto L80
        L6b:
            r0 = move-exception
            r4 = r3
        L6d:
            java.lang.String r5 = "cpan[getLabelStrById] exception %s"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L7e
            r1[r14] = r0     // Catch: java.lang.Throwable -> L7e
            com.tencent.mm.sdk.platformtools.m2.s(r2, r5, r1)     // Catch: java.lang.Throwable -> L7e
            if (r4 == 0) goto L7d
            goto L65
        L7d:
            return r3
        L7e:
            r14 = move-exception
            r3 = r4
        L80:
            if (r3 == 0) goto L85
            r3.close()
        L85:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.l3.X1(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList c2(java.lang.String[] r11) throws java.lang.Throwable {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto Laa
            int r1 = r11.length
            if (r1 > 0) goto L8
            goto Laa
        L8:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getLabelStrList() called with: labelIds = ["
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.Label.ContactLabelStorage"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            int r1 = r11.length
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "select * from ContactLabel where labelID in ( "
            r3.<init>(r4)
            r4 = 0
            r5 = r4
        L2a:
            if (r5 >= r1) goto L4e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "'"
            r6.<init>(r7)
            r8 = r11[r5]
            r6.append(r8)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r3.append(r6)
            int r6 = r1 + (-1)
            if (r5 >= r6) goto L4b
            java.lang.String r6 = ","
            r3.append(r6)
        L4b:
            int r5 = r5 + 1
            goto L2a
        L4e:
            java.lang.String r11 = " )"
            r3.append(r11)
            java.lang.String r11 = r3.toString()
            ht4.i0 r1 = r10.f183596d     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L90
            r3 = 2
            android.database.Cursor r11 = r1.a(r11, r0, r3)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L90
            java.lang.String r1 = "labelName"
            int r1 = r11.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            boolean r3 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            if (r3 == 0) goto L83
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r3.<init>()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
        L6f:
            java.lang.String r5 = r11.getString(r1)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r3.add(r5)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            boolean r5 = r11.moveToNext()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            if (r5 != 0) goto L6f
            r3.size()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r11.close()
            return r3
        L83:
            r11.close()
            goto La3
        L87:
            r0 = move-exception
            goto La4
        L89:
            r1 = move-exception
            goto L92
        L8b:
            r11 = move-exception
            r9 = r0
            r0 = r11
            r11 = r9
            goto La4
        L90:
            r1 = move-exception
            r11 = r0
        L92:
            java.lang.String r3 = "cpan[getLabelStrList] exception:%s"
            r5 = 1
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L87
            r5[r4] = r1     // Catch: java.lang.Throwable -> L87
            com.tencent.mm.sdk.platformtools.m2.s(r2, r3, r5)     // Catch: java.lang.Throwable -> L87
            if (r11 == 0) goto La3
            goto L83
        La3:
            return r0
        La4:
            if (r11 == 0) goto La9
            r11.close()
        La9:
            throw r0
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.l3.c2(java.lang.String[]):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x010e A[PHI: r4 r17
  0x010e: PHI (r4v8 android.database.Cursor) = (r4v7 android.database.Cursor), (r4v10 android.database.Cursor) binds: [B:104:0x010c, B:97:0x00f3] A[DONT_GENERATE, DONT_INLINE]
  0x010e: PHI (r17v2 java.lang.String) = (r17v1 java.lang.String), (r17v7 java.lang.String) binds: [B:104:0x010c, B:97:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d1(java.util.List r19) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.l3.d1(java.util.List):boolean");
    }

    public boolean e(String str) {
        int iDelete;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "delete() called with: labelId = [" + str + "]", null);
        this.f183599g.remove(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "cpan[delete] labelID:%s", str + "");
        try {
            iDelete = this.f183596d.delete("ContactLabel", "labelID =? ", new String[]{str});
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelStorage", "cpan[delete] exception %s", e16.toString());
            iDelete = -1;
        }
        return iDelete > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList i2(java.lang.String r14) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getSearchLabelKey() called with: query = ["
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.Label.ContactLabelStorage"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.String r6 = "labelName like ?"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "%"
            r0.<init>(r3)
            r0.append(r14)
            r0.append(r3)
            java.lang.String r14 = r0.toString()
            java.lang.String[] r7 = new java.lang.String[]{r14}
            r14 = 1
            r0 = 0
            ht4.i0 r3 = r13.f183596d     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            java.lang.String r4 = "ContactLabel"
            r5 = 6
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            java.lang.String r8 = "labelID"
            r5[r0] = r8     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            java.lang.String r8 = "createTime"
            r5[r14] = r8     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            java.lang.String r8 = "isTemporary"
            r9 = 2
            r5[r9] = r8     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            java.lang.String r8 = "labelName"
            r9 = 3
            r5[r9] = r8     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            java.lang.String r8 = "labelPYFull"
            r9 = 4
            r5[r9] = r8     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            java.lang.String r8 = "labelPYShort"
            r9 = 5
            r5[r9] = r8     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 2
            android.database.Cursor r3 = r3.k(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L8b
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> La3
            if (r4 == 0) goto L80
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> La3
            r4.<init>()     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> La3
        L68:
            com.tencent.mm.storage.h3 r2 = new com.tencent.mm.storage.h3     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> La3
            r2.<init>()     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> La3
            r2.convertFrom(r3)     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> La3
            r4.add(r2)     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> La3
            boolean r2 = r3.moveToNext()     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> La3
            if (r2 != 0) goto L68
            r4.size()     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> La3
            r2 = r4
            goto L80
        L7e:
            r2 = move-exception
            goto L8f
        L80:
            r3.close()
            goto La2
        L84:
            r4 = move-exception
            r12 = r4
            r4 = r2
            r2 = r12
            goto L8f
        L89:
            r14 = move-exception
            goto La5
        L8b:
            r3 = move-exception
            r4 = r2
            r2 = r3
            r3 = r4
        L8f:
            java.lang.String r5 = "cpan[getLabelIdByStr] exception %s"
            java.lang.Object[] r14 = new java.lang.Object[r14]     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> La3
            r14[r0] = r2     // Catch: java.lang.Throwable -> La3
            com.tencent.mm.sdk.platformtools.m2.s(r1, r5, r14)     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto La1
            r3.close()
        La1:
            r2 = r4
        La2:
            return r2
        La3:
            r14 = move-exception
            r2 = r3
        La5:
            if (r2 == 0) goto Laa
            r2.close()
        Laa:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.l3.i2(java.lang.String):java.util.ArrayList");
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        h3 h3Var = (h3) f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "insert() called with: item = [" + h3Var + "]", null);
        return v2(true, h3Var);
    }

    public ArrayList m1() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorA = this.f183596d.a("select * from ContactLabel where isTemporary = 0  order by createTime ASC ", null, 2);
        if (cursorA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            h3 h3Var = new h3();
            h3Var.convertFrom(cursorA);
            arrayList.add(h3Var);
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "getAllContactLable time:%s count:%s stack:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(arrayList.size()), new com.tencent.mm.sdk.platformtools.c4());
        return arrayList;
    }

    public ArrayList o2(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "getUserNameListById() called with: id = [" + str + "]", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iO = com.tencent.mm.sdk.platformtools.x8.O(str, -1);
        if (iO == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Label.ContactLabelStorage", "getUserNameListById  failed id:%s", str);
            return null;
        }
        HashMap map = this.f183599g;
        if (map.containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "getUserNameListById: containsKey size:%s", Integer.valueOf(((ArrayList) map.get(str)).size()));
            return (ArrayList) map.get(str);
        }
        x0();
        ArrayList arrayList = (ArrayList) this.f183598f.get(Integer.valueOf(iO));
        Object[] objArr = new Object[4];
        objArr[0] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        objArr[1] = str;
        objArr[2] = Integer.valueOf(arrayList != null ? arrayList.size() : -1);
        objArr[3] = new com.tencent.mm.sdk.platformtools.c4();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "getUserNameListById time:%s id:%s count:%s stack:%s", objArr);
        return arrayList;
    }

    public ArrayList r1() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorA = this.f183596d.a("select * from ContactLabel order by createTime ASC ", null, 2);
        if (cursorA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            h3 h3Var = new h3();
            h3Var.convertFrom(cursorA);
            arrayList.add(h3Var);
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "getAllContactLable time:%s count:%s stack:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(arrayList.size()), new com.tencent.mm.sdk.platformtools.c4());
        return arrayList;
    }

    @Override // ht4.l0
    public boolean replace(ht4.f0 f0Var) {
        h3 h3Var = (h3) f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "replace() called with: item = [" + h3Var + "]", null);
        this.f183599g.remove(h3Var.field_labelID + "");
        boolean zReplace = super.replace(h3Var);
        if (zReplace) {
            doNotify(e1("replace", h3Var));
        }
        G0();
        return zReplace;
    }

    public ArrayList v1() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorK = this.f183596d.k("ContactLabel", new String[]{"labelName"}, null, null, null, null, "createTime ASC ", 2);
        if (cursorK == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorK.moveToNext()) {
            arrayList.add(cursorK.getString(0));
        }
        cursorK.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "getAllLabel time:%s count:%s stack:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(arrayList.size()), new com.tencent.mm.sdk.platformtools.c4());
        return arrayList;
    }

    public boolean v2(boolean z16, h3 h3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "insert() called with: notify = [" + z16 + "], item = [" + h3Var + "]", null);
        boolean zInsert = super.insert(h3Var);
        if (zInsert && z16) {
            doNotify(e1("insert", h3Var));
        }
        return zInsert;
    }

    public final void x0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "checkCache() called", null);
        if (this.f183597e == null || this.f183598f == null) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            lt4.i0 i0Var = gl.b2.G1;
            lt4.a aVar = gl.b2.Q1;
            lt4.d0 d0VarG = i0Var.g(ph5.c0.i(gl.b2.I1, aVar));
            lt4.a aVar2 = gl.b2.M1;
            ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
            d0VarG.f300465d = aVar2.g(1, 1).d(new lt4.u0(aVar.z()));
            Iterator it = ((ArrayList) d0VarG.a().k(rg0.j1.u().f345459f, d3.class)).iterator();
            while (it.hasNext()) {
                d3 d3Var = (d3) it.next();
                String strH1 = d3Var.h1();
                String[] strArrSplit = d3Var.K0().split(",");
                if (strArrSplit.length > 0) {
                    int[] iArr = new int[strArrSplit.length];
                    for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                        int iO = com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[i16], -1);
                        iArr[i16] = iO;
                        if (map2.containsKey(Integer.valueOf(iO))) {
                            ((ArrayList) map2.get(Integer.valueOf(iArr[i16]))).add(strH1);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(strH1);
                            map2.put(Integer.valueOf(iArr[i16]), arrayList);
                        }
                    }
                    map.put(strH1, iArr);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "checkRebuildCache time:%s user:%s label:%s stack:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(map.size()), Integer.valueOf(map2.size()), new com.tencent.mm.sdk.platformtools.c4());
            this.f183597e = map;
            this.f183598f = map2;
        }
    }
}
