package vp1;

import android.text.Spanned;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import rg0.j1;
import wq4.zk0;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: g */
    public static volatile d f385311g;

    /* renamed from: a */
    public ArrayList f385312a = null;

    /* renamed from: b */
    public up1.a f385313b = null;

    /* renamed from: c */
    public zk0 f385314c = null;

    /* renamed from: d */
    public int f385315d = 0;

    /* renamed from: e */
    public int f385316e = 0;

    /* renamed from: f */
    public int f385317f = 0;

    public static d q() {
        if (f385311g == null) {
            synchronized (d.class) {
                if (f385311g == null) {
                    f385311g = new d();
                }
            }
        }
        return f385311g;
    }

    public final String A(String str, int i16) {
        return String.format("<div><object data-type=\"%d\" id=\"%s\" name=\"%s\" class=\"item item-\"></object></div>", Integer.valueOf(i16), str, str);
    }

    public int B() {
        ArrayList arrayList = this.f385312a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final void C(qp1.a aVar, boolean z16) {
        if (aVar == null) {
            return;
        }
        if (aVar.b() != 1) {
            if (z16) {
                this.f385317f++;
                return;
            } else {
                this.f385317f--;
                return;
            }
        }
        int iD = t1.d(((qp1.l) aVar).f338724s);
        if (z16) {
            this.f385316e += iD;
        } else {
            this.f385316e -= iD;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(int r3, qp1.a r4, boolean r5) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 1
            if (r4 == 0) goto L1a
            java.util.ArrayList r1 = r2.f385312a     // Catch: java.lang.Throwable -> L48
            if (r1 == 0) goto L1a
            if (r3 < 0) goto L1a
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L48
            if (r3 > r1) goto L1a
            java.util.ArrayList r1 = r2.f385312a     // Catch: java.lang.Throwable -> L48
            r1.add(r3, r4)     // Catch: java.lang.Throwable -> L48
            r2.C(r4, r0)     // Catch: java.lang.Throwable -> L48
            r4 = r0
            goto L1b
        L1a:
            r4 = 0
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L47
            if (r5 == 0) goto L47
            up1.a r5 = r2.f385313b
            if (r5 == 0) goto L47
            r5.Z4(r3)
            if (r3 <= 0) goto L39
            up1.a r5 = r2.f385313b
            int r3 = r3 - r0
            java.util.ArrayList r0 = r2.f385312a
            int r0 = r0.size()
            int r0 = r0 - r3
            com.tencent.mm.plugin.component.editor.EditorUI r5 = (com.tencent.mm.plugin.component.editor.EditorUI) r5
            r5.W6(r3, r0)
            goto L47
        L39:
            up1.a r5 = r2.f385313b
            java.util.ArrayList r0 = r2.f385312a
            int r0 = r0.size()
            int r0 = r0 - r3
            com.tencent.mm.plugin.component.editor.EditorUI r5 = (com.tencent.mm.plugin.component.editor.EditorUI) r5
            r5.W6(r3, r0)
        L47:
            return r4
        L48:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L48
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vp1.d.a(int, qp1.a, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(qp1.a r3, boolean r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 1
            if (r3 == 0) goto L10
            java.util.ArrayList r1 = r2.f385312a     // Catch: java.lang.Throwable -> L25
            if (r1 == 0) goto L10
            r1.add(r3)     // Catch: java.lang.Throwable -> L25
            r2.C(r3, r0)     // Catch: java.lang.Throwable -> L25
            r3 = r0
            goto L11
        L10:
            r3 = 0
        L11:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L24
            if (r4 == 0) goto L24
            up1.a r4 = r2.f385313b
            if (r4 == 0) goto L24
            java.util.ArrayList r1 = r2.f385312a
            int r1 = r1.size()
            int r1 = r1 - r0
            r4.Z4(r1)
        L24:
            return r3
        L25:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L25
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vp1.d.b(qp1.a, boolean):boolean");
    }

    public final boolean c(int i16, qp1.a aVar, boolean z16) {
        boolean z17;
        up1.a aVar2;
        ArrayList arrayList;
        if (aVar == null || (arrayList = this.f385312a) == null || i16 < 0 || i16 > arrayList.size()) {
            z17 = false;
        } else {
            this.f385312a.add(i16, aVar);
            C(aVar, true);
            z17 = true;
        }
        if (z17 && z16 && (aVar2 = this.f385313b) != null) {
            aVar2.Z4(i16);
            if (i16 > 0) {
                int i17 = i16 - 1;
                ((EditorUI) this.f385313b).W6(i17, this.f385312a.size() - i17);
            } else {
                ((EditorUI) this.f385313b).W6(i16, this.f385312a.size() - i16);
            }
        }
        return z17;
    }

    public void d(int i16, int i17, boolean z16) {
        up1.a aVar;
        up1.a aVar2;
        m2.j("MicroMsg.EditorDataManager", "checkMergeTextDataItem startPos: %d endPos: %d needNotify: %b", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
        synchronized (this) {
            ArrayList arrayList = this.f385312a;
            if (arrayList == null) {
                return;
            }
            if (i16 <= 0) {
                i16 = 0;
            }
            if (i17 >= arrayList.size()) {
                i17 = this.f385312a.size() - 1;
            }
            int i18 = -1;
            while (i17 > i16) {
                qp1.a aVar3 = (qp1.a) this.f385312a.get(i17);
                int i19 = i17 - 1;
                qp1.a aVar4 = (qp1.a) this.f385312a.get(i19);
                if (aVar3 != null && aVar3.b() == 1 && aVar4 != null && aVar4.b() == 1) {
                    qp1.l lVar = (qp1.l) aVar3;
                    qp1.l lVar2 = (qp1.l) aVar4;
                    if (!x8.K0(lVar.f338724s)) {
                        Spanned spannedA = tp1.a.a(lVar.f338724s);
                        Spanned spannedA2 = tp1.a.a(lVar2.f338724s);
                        lVar2.f338724s += "<br/>" + lVar.f338724s;
                        if (lVar.f338698b) {
                            lVar2.f338698b = true;
                            lVar2.f338703g = false;
                            int i26 = lVar.f338699c;
                            if (i26 == -1 || i26 >= spannedA.length()) {
                                lVar2.f338699c = -1;
                            } else {
                                lVar2.f338699c = spannedA2.length() + 1 + lVar.f338699c;
                            }
                        } else if (lVar2.f338698b && lVar2.f338699c == -1) {
                            lVar2.f338699c = spannedA2.length();
                        }
                    } else if (lVar.f338698b) {
                        lVar2.f338698b = true;
                        lVar2.f338703g = false;
                        lVar2.f338699c = -1;
                    }
                    m2.j("MicroMsg.EditorDataManager", "checkMergeTextDataItem remove position: %d", Integer.valueOf(i17));
                    x(i17, false);
                    if (z16 && (aVar2 = this.f385313b) != null) {
                        aVar2.y1(i17);
                    }
                    i18 = i19;
                }
                i17--;
            }
            if (i18 != -1 && z16 && (aVar = this.f385313b) != null) {
                ((EditorUI) aVar).W6(i18, this.f385312a.size() - i18);
            }
            v();
        }
    }

    public boolean e(ArrayList arrayList) {
        int i16;
        ArrayList arrayList2 = this.f385312a;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            i16 = 0;
            while (it.hasNext()) {
                qp1.a aVar = (qp1.a) it.next();
                if ((aVar instanceof qp1.m) || (aVar instanceof qp1.j) || (aVar instanceof qp1.b)) {
                    i16 = (int) (i16 + ((qp1.d) aVar).f338712o);
                }
            }
        } else {
            i16 = 0;
        }
        if (arrayList != null) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                qp1.a aVar2 = (qp1.a) it5.next();
                if ((aVar2 instanceof qp1.m) || (aVar2 instanceof qp1.j) || (aVar2 instanceof qp1.b)) {
                    i16 = (int) (i16 + ((qp1.d) aVar2).f338712o);
                }
            }
        }
        m2.j("MicroMsg.EditorDataManager", "checkReachMaxAttachLimit: %dM", Integer.valueOf((i16 / 1024) / 1024));
        return i16 > 104857600;
    }

    public boolean f(int i16, int i17) {
        boolean z16 = i16 >= 0;
        boolean z17 = i17 >= 0;
        if (!z16 || this.f385316e + i16 <= 16384) {
            return z17 && this.f385317f + i17 > 30;
        }
        return true;
    }

    public boolean g(ArrayList arrayList) {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            qp1.a aVar = (qp1.a) it.next();
            if (aVar.b() != 1) {
                i16++;
            } else {
                sb6.append(((qp1.l) aVar).f338724s);
            }
        }
        return f(t1.d(sb6.toString()), i16);
    }

    public void h(boolean z16) {
        up1.a aVar;
        boolean z17 = true;
        Object[] objArr = new Object[1];
        ArrayList arrayList = this.f385312a;
        objArr[0] = Integer.valueOf(arrayList != null ? arrayList.size() : 0);
        m2.j("MicroMsg.EditorDataManager", "clear mDataList, size:%d", objArr);
        synchronized (this) {
            ArrayList arrayList2 = this.f385312a;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                z17 = false;
            }
        }
        this.f385317f = 0;
        this.f385316e = 0;
        if (z17 && z16 && (aVar = this.f385313b) != null) {
            ((EditorUI) aVar).V6();
        }
    }

    public void i() {
        synchronized (this) {
            ArrayList arrayList = this.f385312a;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    qp1.a aVar = (qp1.a) it.next();
                    aVar.f338698b = false;
                    aVar.f338703g = false;
                }
            }
        }
    }

    public final void j() {
        ArrayList arrayList = this.f385312a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qp1.a aVar = (qp1.a) it.next();
                aVar.f338698b = false;
                aVar.f338703g = false;
            }
        }
    }

    public String k() {
        String string;
        ArrayList arrayList;
        synchronized (this) {
            if (this.f385315d == 0 && (arrayList = this.f385312a) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    qp1.d dVar = (qp1.d) ((qp1.a) it.next());
                    if (dVar.f338709l.startsWith("WeNote_")) {
                        int iO = x8.O(dVar.f338709l.substring(7), -1);
                        int i16 = this.f385315d;
                        if (iO <= i16) {
                            iO = i16;
                        }
                        this.f385315d = iO;
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("WeNote_");
            int i17 = this.f385315d + 1;
            this.f385315d = i17;
            sb6.append(i17);
            string = sb6.toString();
        }
        return string;
    }

    public qp1.a l(int i16) {
        ArrayList arrayList = this.f385312a;
        if (arrayList == null || i16 < 0 || i16 >= arrayList.size()) {
            return null;
        }
        return (qp1.a) this.f385312a.get(i16);
    }

    public ArrayList m() {
        if (this.f385312a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f385312a.iterator();
            while (it.hasNext()) {
                arrayList.add(t1.a((qp1.a) it.next()));
            }
        }
        return arrayList;
    }

    public int n() {
        synchronized (this) {
            if (this.f385312a == null) {
                return -1;
            }
            for (int i16 = 0; i16 < this.f385312a.size(); i16++) {
                qp1.a aVar = (qp1.a) this.f385312a.get(i16);
                if (aVar != null && aVar.b() != -3 && aVar.b() != -2) {
                    return i16;
                }
            }
            return -1;
        }
    }

    public String o() {
        StringBuilder sb6 = new StringBuilder();
        synchronized (this) {
            ArrayList arrayList = this.f385312a;
            if (arrayList != null && arrayList.size() > 0) {
                for (int i16 = 0; i16 < this.f385312a.size(); i16++) {
                    qp1.a aVar = (qp1.a) this.f385312a.get(i16);
                    switch (aVar.b()) {
                        case -1:
                            sb6.append("<hr/>");
                            break;
                        case 1:
                            qp1.l lVar = (qp1.l) aVar;
                            if (x8.K0(lVar.f338724s)) {
                                sb6.append("<br/>");
                                break;
                            } else {
                                if (!lVar.f338724s.startsWith("<wx-p>")) {
                                    sb6.append("<wx-p>");
                                }
                                sb6.append(lVar.f338724s);
                                if (lVar.f338724s.endsWith("</wx-p>")) {
                                    break;
                                } else {
                                    sb6.append("</wx-p>");
                                    break;
                                }
                            }
                        case 2:
                            sb6.append(A(((qp1.j) aVar).f338709l, 2));
                            break;
                        case 3:
                            sb6.append(A(((qp1.e) aVar).f338709l, 3));
                            break;
                        case 4:
                            sb6.append(A(((qp1.n) aVar).f338709l, 4));
                            break;
                        case 5:
                            sb6.append(A(((qp1.b) aVar).f338709l, 5));
                            break;
                        case 6:
                            sb6.append(A(((qp1.m) aVar).f338709l, 6));
                            break;
                    }
                }
                return new StringBuilder(sb6.toString().replaceAll("\n", "<br/>")).toString();
            }
            return "";
        }
    }

    public int p() {
        synchronized (this) {
            ArrayList arrayList = this.f385312a;
            if (arrayList == null) {
                return -1;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                qp1.a aVar = (qp1.a) this.f385312a.get(size);
                if (aVar != null && aVar.b() != -3 && aVar.b() != -2) {
                    return size;
                }
            }
            return -1;
        }
    }

    public int r(qp1.a aVar, WXRTEditText wXRTEditText, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) {
        if (aVar == null) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        return s(arrayList, wXRTEditText, z16, z17, z18, z19, z26);
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x0140 A[Catch: all -> 0x0236, TryCatch #0 {, blocks: (B:178:0x0059, B:179:0x0065, B:181:0x006b, B:183:0x0076, B:185:0x007a, B:188:0x0085, B:236:0x017b, B:189:0x0088, B:191:0x0092, B:193:0x0094, B:195:0x009d, B:197:0x00a3, B:199:0x00d0, B:201:0x00d8, B:202:0x00e1, B:204:0x00eb, B:206:0x00fa, B:207:0x0102, B:220:0x0135, B:221:0x013a, B:223:0x0140, B:225:0x014f, B:208:0x010f, B:210:0x0115, B:212:0x011d, B:213:0x0125, B:214:0x0128, B:216:0x012d, B:218:0x0131, B:226:0x0152, B:228:0x0158, B:229:0x015a, B:230:0x0160, B:232:0x0166, B:234:0x0175), top: B:278:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int s(java.util.ArrayList r6, com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vp1.d.s(java.util.ArrayList, com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText, boolean, boolean, boolean, boolean, boolean):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x00fb A[Catch: all -> 0x01ca, TryCatch #0 {, blocks: (B:150:0x0046, B:152:0x004b, B:154:0x0051, B:156:0x005c, B:158:0x0062, B:161:0x006a, B:163:0x008b, B:165:0x0093, B:166:0x009c, B:168:0x00a6, B:170:0x00b5, B:171:0x00bd, B:184:0x00f0, B:185:0x00f5, B:187:0x00fb, B:189:0x010a, B:206:0x0157, B:172:0x00ca, B:174:0x00d0, B:176:0x00d8, B:177:0x00e0, B:178:0x00e3, B:180:0x00e8, B:182:0x00ec, B:191:0x010f, B:195:0x011e, B:196:0x0134, B:194:0x011a, B:199:0x0138, B:200:0x013a, B:201:0x013f, B:203:0x0145, B:205:0x0154), top: B:239:0x0046 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int t(java.util.ArrayList r5, int r6, int r7, int r8, int r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vp1.d.t(java.util.ArrayList, int, int, int, int, boolean, boolean):int");
    }

    public final void u(qp1.a aVar) {
        ArrayList arrayList;
        if (aVar == null) {
            return;
        }
        qp1.d dVar = (qp1.d) aVar;
        if (dVar.b() > 1 && x8.K0(dVar.f338709l)) {
            if (this.f385315d == 0 && (arrayList = this.f385312a) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    qp1.d dVar2 = (qp1.d) ((qp1.a) it.next());
                    if (dVar2.f338709l.startsWith("WeNote_")) {
                        int iO = x8.O(dVar2.f338709l.substring(7), -1);
                        int i16 = this.f385315d;
                        if (iO <= i16) {
                            iO = i16;
                        }
                        this.f385315d = iO;
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder("WeNote_");
            int i17 = this.f385315d + 1;
            this.f385315d = i17;
            sb6.append(i17);
            dVar.f338709l = sb6.toString();
        }
        if (x8.K0(aVar.f338697a)) {
            aVar.f338697a = pp1.b.a(aVar.toString(), 18);
        }
    }

    public void v() {
        j1.e().j(new c(this));
    }

    public boolean w(int i16, boolean z16) {
        boolean z17;
        up1.a aVar;
        synchronized (this) {
            ArrayList arrayList = this.f385312a;
            z17 = false;
            if (arrayList != null && i16 >= 0 && i16 < arrayList.size()) {
                C((qp1.a) this.f385312a.get(i16), false);
                ((qp1.a) this.f385312a.remove(i16)).c();
                z17 = true;
            }
        }
        if (z17 && z16 && (aVar = this.f385313b) != null) {
            aVar.y1(i16);
            if (i16 > 0) {
                int i17 = i16 - 1;
                ((EditorUI) this.f385313b).W6(i17, this.f385312a.size() - i17);
            } else {
                ((EditorUI) this.f385313b).W6(i16, this.f385312a.size() - i16);
            }
        }
        return z17;
    }

    public final boolean x(int i16, boolean z16) {
        up1.a aVar;
        ArrayList arrayList = this.f385312a;
        boolean z17 = false;
        if (arrayList != null && i16 >= 0 && i16 < arrayList.size()) {
            C((qp1.a) this.f385312a.get(i16), false);
            ((qp1.a) this.f385312a.remove(i16)).c();
            z17 = true;
        }
        if (z17 && z16 && (aVar = this.f385313b) != null) {
            aVar.y1(i16);
            if (i16 > 0) {
                int i17 = i16 - 1;
                ((EditorUI) this.f385313b).W6(i17, this.f385312a.size() - i17);
            } else {
                ((EditorUI) this.f385313b).W6(i16, this.f385312a.size() - i16);
            }
        }
        return z17;
    }

    public void y(int i16, boolean z16) {
        synchronized (this) {
            ArrayList arrayList = this.f385312a;
            if (arrayList != null && i16 >= 0 && i16 < arrayList.size()) {
                for (int i17 = 0; i17 < this.f385312a.size(); i17++) {
                    if (i17 == i16) {
                        ((qp1.a) this.f385312a.get(i17)).f338698b = true;
                        ((qp1.a) this.f385312a.get(i17)).f338703g = z16;
                    } else {
                        ((qp1.a) this.f385312a.get(i17)).f338698b = false;
                        ((qp1.a) this.f385312a.get(i17)).f338703g = false;
                    }
                }
            }
        }
    }

    public void z(int i16, boolean z16, boolean z17) {
        up1.a aVar;
        up1.a aVar2;
        synchronized (this) {
            ArrayList arrayList = this.f385312a;
            if (arrayList == null) {
                return;
            }
            if (i16 >= 0 && i16 < arrayList.size()) {
                qp1.a aVar3 = (qp1.a) this.f385312a.get(i16);
                if (aVar3 != null && aVar3.f338704h != z16) {
                    aVar3.f338704h = z16;
                    if (z17 && (aVar2 = this.f385313b) != null) {
                        aVar2.f3(i16, 0L);
                    }
                }
            } else if (i16 == -1) {
                for (int i17 = 0; i17 < this.f385312a.size(); i17++) {
                    qp1.a aVar4 = (qp1.a) this.f385312a.get(i17);
                    if (aVar4 != null && aVar4.f338704h != z16) {
                        aVar4.f338704h = z16;
                        if (z17 && (aVar = this.f385313b) != null) {
                            aVar.f3(i17, 0L);
                        }
                    }
                }
            }
        }
    }
}
