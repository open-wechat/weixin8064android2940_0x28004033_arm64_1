package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import wq4.lv5;
import wq4.mv5;
import wq4.uu5;
import wq4.vu5;
import wq4.zx5;

/* loaded from: classes4.dex */
public class i4 {

    /* renamed from: a */
    public jx3.j f154530a;

    /* renamed from: b */
    public final String f154531b;

    /* renamed from: c */
    public String f154532c = "";

    /* renamed from: d */
    public final List f154533d = new Vector();

    /* renamed from: e */
    public final Map f154534e = new HashMap();

    /* renamed from: f */
    public final List f154535f = new Vector();

    /* renamed from: g */
    public final Map f154536g = new HashMap();

    /* renamed from: h */
    public h4 f154537h;

    public i4(String str) {
        boolean z16;
        this.f154531b = str;
        synchronized (this) {
            SnsMethodCalculate.markStartTimeMs("fileToList", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            z16 = false;
            byte[] bArrO = com.tencent.mm.vfs.w6.O(str, 0, -1);
            if (bArrO == null) {
                SnsMethodCalculate.markEndTimeMs("fileToList", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            } else {
                try {
                    this.f154530a = (jx3.j) new jx3.j().parseFrom(bArrO);
                    SnsMethodCalculate.markEndTimeMs("fileToList", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                    z16 = true;
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsAsyncQueueMgr", e16, "", new Object[0]);
                    com.tencent.mm.vfs.w6.h(this.f154531b);
                    SnsMethodCalculate.markEndTimeMs("fileToList", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                }
            }
        }
        if (!z16) {
            this.f154530a = new jx3.j();
        }
        this.f154533d.clear();
        this.f154534e.clear();
    }

    public static void i(long j16, LinkedList linkedList, String str) {
        SnsMethodCalculate.markStartTimeMs("delCommentFromToSend", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        j(j16, linkedList, str, false);
        SnsMethodCalculate.markEndTimeMs("delCommentFromToSend", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }

    public static boolean j(long j16, LinkedList linkedList, String str, boolean z16) {
        jx3.k kVar;
        SnsMethodCalculate.markStartTimeMs("delCommentFromToSend", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                kVar = null;
                break;
            }
            kVar = (jx3.k) it.next();
            if (kVar.f284533e.f412866d == j16 && (z16 || kVar.f284532d.equals(str))) {
                break;
            }
        }
        if (kVar == null) {
            SnsMethodCalculate.markEndTimeMs("delCommentFromToSend", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return false;
        }
        linkedList.remove(kVar);
        SnsMethodCalculate.markEndTimeMs("delCommentFromToSend", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return true;
    }

    public static mv5 l(vu5 vu5Var) {
        SnsMethodCalculate.markStartTimeMs("fromAcitonToCommentInfo", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        uu5 uu5Var = vu5Var.f412868f;
        uu5 uu5Var2 = vu5Var.f412869g;
        mv5 mv5Var = new mv5();
        mv5Var.f405208h = uu5Var.f411973n;
        mv5Var.f405209i = uu5Var.f411972m;
        mv5Var.f405205e = uu5Var.f411968f;
        mv5Var.f405206f = uu5Var.f411971i;
        mv5Var.f405207g = uu5Var.f411970h;
        mv5Var.f405204d = uu5Var.f411966d;
        mv5Var.f405210m = uu5Var.f411975p;
        mv5Var.f405215r = uu5Var.f411978s;
        mv5Var.f405217t = uu5Var.f411980u;
        mv5Var.f405212o = uu5Var2.f411966d;
        mv5Var.f405214q = uu5Var2.f411977r;
        mv5Var.f405211n = uu5Var2.f411974o;
        mv5Var.f405218u = uu5Var.f411982w;
        mv5Var.f405219v = uu5Var.f411983x;
        mv5Var.f405222y = uu5Var.f411985z;
        mv5Var.A = uu5Var.B;
        mv5Var.f405223z = uu5Var.A;
        SnsMethodCalculate.markEndTimeMs("fromAcitonToCommentInfo", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return mv5Var;
    }

    public static boolean o(String str) {
        SnsMethodCalculate.markStartTimeMs("isAdCmd", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("isAdCmd", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return false;
        }
        if (str.startsWith("_AD_TAG_")) {
            SnsMethodCalculate.markEndTimeMs("isAdCmd", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isAdCmd", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return false;
    }

    public final synchronized boolean A(long j16) {
        jx3.m mVar;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("removeLikedCancelImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        Iterator it = this.f154530a.f284530i.iterator();
        while (true) {
            if (!it.hasNext()) {
                mVar = null;
                break;
            }
            mVar = (jx3.m) it.next();
            if (mVar.f284543d == j16) {
                break;
            }
        }
        if (mVar != null) {
            this.f154530a.f284530i.remove(mVar);
            z16 = true;
        } else {
            z16 = false;
        }
        s();
        SnsMethodCalculate.markEndTimeMs("removeLikedCancelImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return z16;
    }

    public synchronized boolean B(int i16) {
        SnsMethodCalculate.markStartTimeMs("removePostId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        ((Vector) this.f154533d).remove(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("removePostId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return true;
    }

    public synchronized boolean C(int i16) {
        SnsMethodCalculate.markStartTimeMs("removeUploadId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        ((Vector) this.f154535f).remove(Integer.valueOf(i16));
        ((HashMap) this.f154536g).remove(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("removeUploadId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return true;
    }

    public void D() {
        SnsMethodCalculate.markStartTimeMs("triggerUpdate", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        h4 h4Var = this.f154537h;
        if (h4Var != null) {
            bz3.j0 j0Var = (bz3.j0) h4Var;
            j0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$4");
            ImproveHeaderUIC.access$getErrorPostHandle(j0Var.f18779a).a();
            SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$4");
        }
        SnsMethodCalculate.markEndTimeMs("triggerUpdate", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }

    public boolean a(String str, vu5 vu5Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("addComment", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        boolean zB = b(str, vu5Var, "", i16);
        SnsMethodCalculate.markEndTimeMs("addComment", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return zB;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0058 A[Catch: all -> 0x00ce, TryCatch #0 {, blocks: (B:44:0x0001, B:71:0x00b7, B:73:0x00bd, B:74:0x00c5, B:58:0x0039, B:70:0x00b6, B:59:0x0048, B:60:0x0050, B:61:0x0058, B:63:0x0060, B:65:0x0086, B:66:0x0096, B:68:0x00a1, B:69:0x00a9), top: B:80:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bd A[Catch: all -> 0x00ce, TryCatch #0 {, blocks: (B:44:0x0001, B:71:0x00b7, B:73:0x00bd, B:74:0x00c5, B:58:0x0039, B:70:0x00b6, B:59:0x0048, B:60:0x0050, B:61:0x0058, B:63:0x0060, B:65:0x0086, B:66:0x0096, B:68:0x00a1, B:69:0x00a9), top: B:80:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean b(java.lang.String r11, wq4.vu5 r12, java.lang.String r13, int r14) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i4.b(java.lang.String, wq4.vu5, java.lang.String, int):boolean");
    }

    public synchronized void c(long j16) {
        SnsMethodCalculate.markStartTimeMs("addDelItem", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        jx3.m mVar = new jx3.m();
        mVar.f284543d = j16;
        mVar.f284544e = (int) x8.i1();
        this.f154530a.f284529h.add(mVar);
        s();
        SnsMethodCalculate.markEndTimeMs("addDelItem", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }

    public synchronized boolean d(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("addDownLoadingId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        if (((HashMap) this.f154534e).containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("addDownLoadingId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return false;
        }
        ((HashMap) this.f154534e).put(str, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("addDownLoadingId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return true;
    }

    public synchronized boolean e(int i16) {
        SnsMethodCalculate.markStartTimeMs("addUploadId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        if (((Vector) this.f154535f).contains(Integer.valueOf(i16))) {
            SnsMethodCalculate.markEndTimeMs("addUploadId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return false;
        }
        ((Vector) this.f154535f).add(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("addUploadId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return true;
    }

    public final void f(String str) {
        SnsMethodCalculate.markStartTimeMs("checkImageCmtToUpload", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        LinkedList linkedList = this.f154530a.f284526e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAsyncQueueMgr", "notifyCommentWhenImageUploaded >> localId: %s queueSize: %d", str, Integer.valueOf(linkedList.size()));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            jx3.k kVar = (jx3.k) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAsyncQueueMgr", "notifyCommentWhenImageUploaded clientId: %s, state: %d", kVar.f284532d, Integer.valueOf(kVar.f284536h));
            if (kVar.f284536h == 1) {
                lv5 lv5Var = (lv5) kVar.f284533e.f412868f.B.getFirst();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAsyncQueueMgr", "notifyCommentWhenImageUploaded uploading >> localId: %s", str);
                if (lv5Var.f404465t.equals(str)) {
                    int iA = l4.Mb().a(lv5Var);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAsyncQueueMgr", "notifyCommentWhenImageUploaded checkState: %d", Integer.valueOf(iA));
                    kVar.f284536h = iA;
                    if (iA == 2) {
                        if (o(kVar.f284532d)) {
                            rg0.j1.i();
                            rg0.j1.n().f345592b.g(new i2(kVar.f284533e, kVar.f284532d, kVar.f284535g, 0));
                        } else {
                            rg0.j1.i();
                            rg0.j1.n().f345592b.g(new n2(kVar.f284533e, kVar.f284532d, kVar.f284537i));
                        }
                    } else if (iA == 3) {
                        int iB = l4.Mb().b(lv5Var);
                        int i16 = iB != 0 ? 2 : 1;
                        if (iB != 0) {
                            iA = iB;
                        }
                        com.tencent.mm.plugin.sns.ui.widget.o2.f161372a.e(kVar.f284533e, iA, i16);
                        l4.Hb().x(kVar.f284533e.f412866d, 2, kVar.f284532d);
                        k(kVar.f284533e.f412866d, 2, (int) x8.i1(), null);
                        SnsMethodCalculate.markEndTimeMs("checkImageCmtToUpload", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
        s();
        SnsMethodCalculate.markEndTimeMs("checkImageCmtToUpload", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("checkQueue", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        synchronized (this) {
            SnsMethodCalculate.markStartTimeMs("checkQueueImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            if (!h(this.f154530a.f284525d)) {
                if (!h(this.f154530a.f284526e)) {
                    if (!h(this.f154530a.f284527f)) {
                        if (!h(this.f154530a.f284528g)) {
                            while (true) {
                                if (!this.f154530a.f284529h.isEmpty()) {
                                    jx3.m mVar = (jx3.m) this.f154530a.f284529h.getFirst();
                                    if (x8.H1(mVar.f284544e) <= 21600) {
                                        long j16 = mVar.f284543d;
                                        rg0.j1.i();
                                        rg0.j1.n().f345592b.g(new q2(j16, 1));
                                        SnsMethodCalculate.markEndTimeMs("checkQueueImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                                        break;
                                    }
                                    this.f154530a.f284529h.removeFirst();
                                } else {
                                    while (true) {
                                        if (!this.f154530a.f284530i.isEmpty()) {
                                            jx3.m mVar2 = (jx3.m) this.f154530a.f284530i.getFirst();
                                            if (x8.H1(mVar2.f284544e) <= 21600) {
                                                long j17 = mVar2.f284543d;
                                                rg0.j1.i();
                                                rg0.j1.n().f345592b.g(new q2(j17, 5));
                                                SnsMethodCalculate.markEndTimeMs("checkQueueImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                                                break;
                                            }
                                            this.f154530a.f284530i.removeFirst();
                                        } else {
                                            SnsMethodCalculate.markEndTimeMs("checkQueueImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            SnsMethodCalculate.markEndTimeMs("checkQueueImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                        }
                    } else {
                        SnsMethodCalculate.markEndTimeMs("checkQueueImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("checkQueueImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("checkQueueImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkQueue", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(java.util.LinkedList r14) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i4.h(java.util.LinkedList):boolean");
    }

    public void k(long j16, int i16, int i17, zx5 zx5Var) {
        SnsMethodCalculate.markStartTimeMs("failedComment", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAsyncQueueMgr", "failedComment snsId:%s, type:%s, failOpTime:%s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 22) {
            SnsMethodCalculate.markEndTimeMs("failedComment", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return;
        }
        jx3.l lVar = new jx3.l();
        lVar.f284538d = j16;
        lVar.f284539e = i17;
        lVar.f284540f = i16;
        if (zx5Var != null) {
            lVar.f284541g = zx5Var.f416460f;
            lVar.f284542h = zx5Var.f416461g;
        }
        this.f154530a.f284531m.add(lVar);
        rg0.j1.u().d().w(589825, Boolean.TRUE);
        D();
        if (!s()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAsyncQueueMgr", "failedComment error listToFile", null);
        }
        SnsMethodCalculate.markEndTimeMs("failedComment", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }

    public boolean m(int i16, PLong pLong) {
        SnsMethodCalculate.markStartTimeMs("getByOpTime", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        Iterator it = this.f154530a.f284531m.iterator();
        while (it.hasNext()) {
            jx3.l lVar = (jx3.l) it.next();
            if (i16 == lVar.f284539e) {
                pLong.value = lVar.f284538d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAsyncQueueMgr", "getByOpTime find %s", Integer.valueOf(i16));
                SnsMethodCalculate.markEndTimeMs("getByOpTime", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getByOpTime", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return false;
    }

    public synchronized int n() {
        int size;
        SnsMethodCalculate.markStartTimeMs("getDownLoadingSize", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        size = ((HashMap) this.f154534e).size();
        SnsMethodCalculate.markEndTimeMs("getDownLoadingSize", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return size;
    }

    public synchronized boolean p(String str) {
        boolean zContainsKey;
        SnsMethodCalculate.markStartTimeMs("isDownloading", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        zContainsKey = ((HashMap) this.f154534e).containsKey(str);
        SnsMethodCalculate.markEndTimeMs("isDownloading", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return zContainsKey;
    }

    public final boolean q(LinkedList linkedList, mv5 mv5Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("isInSnsObj", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        if (x8.K0(mv5Var.f405208h) && mv5Var.f405219v == 0 && mv5Var.f405223z == 0) {
            SnsMethodCalculate.markEndTimeMs("isInSnsObj", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return true;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            mv5 mv5Var2 = (mv5) it.next();
            if (mv5Var.f405208h.equals(mv5Var2.f405208h) && mv5Var.f405219v == mv5Var2.f405219v && mv5Var.f405223z == mv5Var2.f405223z && i16 == mv5Var2.f405209i) {
                SnsMethodCalculate.markEndTimeMs("isInSnsObj", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isInSnsObj", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return false;
    }

    public synchronized boolean r(int i16) {
        boolean zContains;
        SnsMethodCalculate.markStartTimeMs("isPosting", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        zContains = ((Vector) this.f154533d).contains(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("isPosting", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return zContains;
    }

    public final synchronized boolean s() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("listToFile", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        try {
            byte[] byteArray = this.f154530a.toByteArray();
            z16 = com.tencent.mm.vfs.w6.T(this.f154531b, byteArray, 0, byteArray.length) == 0;
            SnsMethodCalculate.markEndTimeMs("listToFile", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsAsyncQueueMgr", e16, "listToFile failed: " + this.f154531b, new Object[0]);
            com.tencent.mm.vfs.w6.h(this.f154531b);
            SnsMethodCalculate.markEndTimeMs("listToFile", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return false;
        }
        return z16;
    }

    public synchronized SnsObject t(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("merge", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        if (x8.K0(this.f154532c)) {
            this.f154532c = nt0.w1.s();
        }
        if (this.f154530a.f284525d.size() == 0 && this.f154530a.f284526e.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("merge", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            return snsObject;
        }
        long j16 = snsObject.Id;
        Iterator it = this.f154530a.f284525d.iterator();
        while (it.hasNext()) {
            jx3.k kVar = (jx3.k) it.next();
            mv5 mv5VarL = l(kVar.f284533e);
            if (kVar.f284533e.f412866d == j16 && !q(snsObject.LikeUserList, mv5VarL, mv5VarL.f405209i)) {
                snsObject.LikeUserList.add(mv5VarL);
                snsObject.LikeCount++;
            }
        }
        Iterator<mv5> it5 = snsObject.LikeUserList.iterator();
        while (it5.hasNext()) {
            mv5 next = it5.next();
            if (next.f405204d.equals(this.f154532c)) {
                Iterator it6 = this.f154530a.f284530i.iterator();
                boolean z16 = false;
                while (it6.hasNext()) {
                    if (((jx3.m) it6.next()).f284543d == j16) {
                        snsObject.LikeUserList.remove(next);
                        snsObject.LikeCount--;
                        z16 = true;
                    }
                }
                if (z16) {
                    break;
                }
            }
        }
        Iterator it7 = this.f154530a.f284526e.iterator();
        while (it7.hasNext()) {
            vu5 vu5Var = ((jx3.k) it7.next()).f284533e;
            if (vu5Var.f412866d == j16) {
                mv5 mv5VarL2 = l(vu5Var);
                if (!q(snsObject.CommentUserList, mv5VarL2, mv5VarL2.f405209i)) {
                    snsObject.CommentUserList.add(mv5VarL2);
                    snsObject.CommentCount++;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("merge", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return snsObject;
    }

    public synchronized boolean u(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("releationUploadScene", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        ((HashMap) this.f154536g).put(Integer.valueOf(i16), Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("releationUploadScene", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return true;
    }

    public void v() {
        SnsMethodCalculate.markStartTimeMs("removeAllErrorComments", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAsyncQueueMgr", "removeAllErrorComments", null);
        this.f154530a.f284531m.clear();
        if (!s()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAsyncQueueMgr", "removeAllErrorComments error listToFile", null);
        }
        SnsMethodCalculate.markEndTimeMs("removeAllErrorComments", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }

    public jx3.l w(int i16) {
        jx3.l lVar;
        String str;
        SnsMethodCalculate.markStartTimeMs("removeByOpTime", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        Iterator it = this.f154530a.f284531m.iterator();
        while (true) {
            if (!it.hasNext()) {
                lVar = null;
                break;
            }
            lVar = (jx3.l) it.next();
            if (i16 == lVar.f284539e) {
                break;
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        if (lVar == null) {
            str = "null";
        } else {
            str = "snsID:" + lVar.f284538d + ", opTime:" + lVar.f284539e + ", type:" + lVar.f284540f;
        }
        objArr[1] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAsyncQueueMgr", "removeByOpTime failOpTime:%s, toDel:%s", objArr);
        if (lVar != null) {
            this.f154530a.f284531m.remove(lVar);
            if (!s()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAsyncQueueMgr", "removeByOpTime error listToFile", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("removeByOpTime", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        return lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0046 A[Catch: all -> 0x0082, TryCatch #0 {, blocks: (B:44:0x001e, B:65:0x006d, B:59:0x003e, B:60:0x0046, B:61:0x004e, B:62:0x0056, B:63:0x005e, B:64:0x0066), top: B:72:0x001e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x(long r4, int r6, java.lang.String r7) {
        /*
            r3 = this;
            java.lang.String r0 = "removeComment"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r0 = com.tencent.mm.plugin.sns.model.s5.f154916d
            java.lang.String r0 = "cleanCacheObj"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.util.Map r2 = com.tencent.mm.plugin.sns.model.s5.f154918f
            if (r2 == 0) goto L1a
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            r2.clear()
        L1a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            monitor-enter(r3)
            java.lang.String r0 = "removeCommentImp"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)     // Catch: java.lang.Throwable -> L82
            r0 = 1
            if (r6 == r0) goto L66
            r0 = 2
            if (r6 == r0) goto L5e
            r0 = 3
            if (r6 == r0) goto L56
            r0 = 5
            if (r6 == r0) goto L4e
            r0 = 16
            if (r6 == r0) goto L46
            r0 = 7
            if (r6 == r0) goto L3e
            r0 = 8
            if (r6 == r0) goto L46
            goto L6d
        L3e:
            jx3.j r6 = r3.f154530a     // Catch: java.lang.Throwable -> L82
            java.util.LinkedList r6 = r6.f284525d     // Catch: java.lang.Throwable -> L82
            i(r4, r6, r7)     // Catch: java.lang.Throwable -> L82
            goto L6d
        L46:
            jx3.j r6 = r3.f154530a     // Catch: java.lang.Throwable -> L82
            java.util.LinkedList r6 = r6.f284526e     // Catch: java.lang.Throwable -> L82
            i(r4, r6, r7)     // Catch: java.lang.Throwable -> L82
            goto L6d
        L4e:
            jx3.j r6 = r3.f154530a     // Catch: java.lang.Throwable -> L82
            java.util.LinkedList r6 = r6.f284528g     // Catch: java.lang.Throwable -> L82
            i(r4, r6, r7)     // Catch: java.lang.Throwable -> L82
            goto L6d
        L56:
            jx3.j r6 = r3.f154530a     // Catch: java.lang.Throwable -> L82
            java.util.LinkedList r6 = r6.f284527f     // Catch: java.lang.Throwable -> L82
            i(r4, r6, r7)     // Catch: java.lang.Throwable -> L82
            goto L6d
        L5e:
            jx3.j r6 = r3.f154530a     // Catch: java.lang.Throwable -> L82
            java.util.LinkedList r6 = r6.f284526e     // Catch: java.lang.Throwable -> L82
            i(r4, r6, r7)     // Catch: java.lang.Throwable -> L82
            goto L6d
        L66:
            jx3.j r6 = r3.f154530a     // Catch: java.lang.Throwable -> L82
            java.util.LinkedList r6 = r6.f284525d     // Catch: java.lang.Throwable -> L82
            i(r4, r6, r7)     // Catch: java.lang.Throwable -> L82
        L6d:
            r3.s()     // Catch: java.lang.Throwable -> L82
            java.lang.String r4 = "removeCommentImp"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)     // Catch: java.lang.Throwable -> L82
            monitor-exit(r3)
            java.lang.String r4 = "removeComment"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            return
        L82:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i4.x(long, int, java.lang.String):void");
    }

    public void y(long j16) {
        jx3.m mVar;
        SnsMethodCalculate.markStartTimeMs("removeDelItem", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        synchronized (this) {
            SnsMethodCalculate.markStartTimeMs("removeDelItemImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            Iterator it = this.f154530a.f284529h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    mVar = null;
                    break;
                } else {
                    mVar = (jx3.m) it.next();
                    if (mVar.f284543d == j16) {
                        break;
                    }
                }
            }
            if (mVar != null) {
                this.f154530a.f284529h.remove(mVar);
            }
            s();
            SnsMethodCalculate.markEndTimeMs("removeDelItemImp", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        }
        SnsMethodCalculate.markEndTimeMs("removeDelItem", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }

    public void z(long j16) {
        SnsMethodCalculate.markStartTimeMs("removeLikedCancel", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        A(j16);
        SnsMethodCalculate.markEndTimeMs("removeLikedCancel", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
    }
}
