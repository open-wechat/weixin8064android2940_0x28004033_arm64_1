package o01;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import pb0.a3;

/* loaded from: classes10.dex */
public class f0 {

    /* renamed from: a */
    public q01.a f315816a = new q01.a();

    /* renamed from: b */
    public boolean f315817b = false;

    /* renamed from: c */
    public final HashMap f315818c = new HashMap();

    /* renamed from: d */
    public final List f315819d = new ArrayList();

    public q01.b a(int i16) {
        for (int i17 = 0; i17 < this.f315816a.f332027d.size(); i17++) {
            q01.b bVar = (q01.b) this.f315816a.f332027d.get(i17);
            if (bVar.f332028d == i16) {
                return bVar;
            }
        }
        return null;
    }

    public RcptItem b(List list, String str) {
        if (list == null || list.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            RcptItem rcptItem = (RcptItem) list.get(i16);
            if (rcptItem != null && str.startsWith(rcptItem.f70006d)) {
                return rcptItem;
            }
        }
        return null;
    }

    public RcptItem c(int i16) {
        return (RcptItem) this.f315818c.get(Integer.valueOf(i16));
    }

    public List d(int i16) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f315819d).iterator();
        while (it.hasNext()) {
            RcptItem rcptItem = (RcptItem) it.next();
            if (rcptItem.f70010h == i16) {
                arrayList.add(rcptItem);
            }
        }
        return arrayList;
    }

    public List e(String str) {
        return d(x8.K0(str) ? 0 : str.hashCode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0070 A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #2 {Exception -> 0x006c, blocks: (B:203:0x0068, B:207:0x0070), top: B:299:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0087 A[Catch: Exception -> 0x0083, TRY_LEAVE, TryCatch #14 {Exception -> 0x0083, blocks: (B:213:0x007f, B:217:0x0087), top: B:313:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o01.f0.f():void");
    }

    public void g() {
        try {
            qb0.b0 b0Var = (qb0.b0) n0.c(qb0.b0.class);
            y2 y2Var = y2.USERINFO_WALLET_ADDRESS_INFO_STRING_SYNC;
            ((a3) b0Var).getClass();
            String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().i(y2Var, null);
            if (x8.K0(str)) {
                return;
            }
            this.f315816a = (q01.a) new q01.a().parseFrom(str.getBytes(wk5.c.f393262c));
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletAddrMgr", e16, "", new Object[0]);
        }
    }

    public RcptItem h(String str, String str2, String str3, String str4) {
        RcptItem rcptItemB;
        RcptItem rcptItemB2;
        RcptItem rcptItemB3;
        RcptItem rcptItemB4;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (rcptItemB = b(d(0), str)) != null) {
            String str5 = rcptItemB.f70007e;
            if (!TextUtils.isEmpty(str5) && (rcptItemB2 = b(e(str5), str2)) != null) {
                String str6 = rcptItemB2.f70007e;
                if (!TextUtils.isEmpty(str6)) {
                    return (TextUtils.isEmpty(str3) || (rcptItemB3 = b(e(str6), str3)) == null) ? rcptItemB2 : (TextUtils.isEmpty(str4) || (rcptItemB4 = b(e(rcptItemB3.f70007e), str4)) == null) ? rcptItemB3 : rcptItemB4;
                }
            }
        }
        return null;
    }

    public void i() {
        try {
            byte[] byteArray = this.f315816a.toByteArray();
            System.currentTimeMillis();
            qb0.b0 b0Var = (qb0.b0) n0.c(qb0.b0.class);
            y2 y2Var = y2.USERINFO_WALLET_ADDRESS_INFO_STRING_SYNC;
            String str = new String(byteArray, wk5.c.f393262c);
            ((a3) b0Var).getClass();
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2Var, str);
            System.currentTimeMillis();
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletAddrMgr", e16, "", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j(java.util.LinkedList r8) {
        /*
            r7 = this;
            q01.a r0 = r7.f315816a
            java.util.LinkedList r0 = r0.f332027d
            r0.clear()
            java.util.Iterator r8 = r8.iterator()
        Lb:
            boolean r0 = r8.hasNext()
            r1 = 1
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r8.next()
            wq4.y65 r0 = (wq4.y65) r0
            q01.b r2 = new q01.b
            r2.<init>()
            int r3 = r0.f414954d
            r2.f332028d = r3
            wq4.oh5 r3 = r0.f414963p
            java.lang.String r3 = r3.f406577d
            r2.f332037p = r3
            wq4.oh5 r3 = r0.f414957g
            java.lang.String r3 = r3.f406577d
            r2.f332031g = r3
            wq4.oh5 r4 = r0.f414960m
            java.lang.String r4 = r4.f406577d
            r2.f332034m = r4
            wq4.oh5 r4 = r0.f414958h
            java.lang.String r4 = r4.f406577d
            r2.f332032h = r4
            wq4.oh5 r5 = r0.f414961n
            java.lang.String r5 = r5.f406577d
            r2.f332035n = r5
            wq4.oh5 r5 = r0.f414962o
            java.lang.String r5 = r5.f406577d
            r2.f332036o = r5
            wq4.oh5 r5 = r0.f414956f
            java.lang.String r5 = r5.f406577d
            r2.f332030f = r5
            wq4.oh5 r6 = r0.f414959i
            java.lang.String r6 = r6.f406577d
            r2.f332033i = r6
            wq4.oh5 r6 = r0.f414964q
            java.lang.String r6 = r6.f406577d
            r2.f332038q = r6
            wq4.oh5 r0 = r0.f414965r
            java.lang.String r0 = r0.f406577d
            r2.f332039r = r0
            com.tencent.mm.plugin.address.model.RcptItem r0 = r7.h(r5, r3, r4, r6)
            if (r0 == 0) goto L6c
            int r0 = r0.f70009g
            r3 = 3
            if (r0 != r3) goto L69
            goto L6a
        L69:
            r1 = 0
        L6a:
            if (r1 == 0) goto L8d
        L6c:
            java.lang.String r0 = r2.f332032h
            if (r0 == 0) goto L78
            java.lang.String r1 = r2.f332038q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8d
        L78:
            java.lang.String r0 = "undefined"
            java.lang.String r1 = r2.f332038q
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L8d
            java.lang.String r0 = "null"
            java.lang.String r1 = r2.f332038q
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L91
        L8d:
            java.lang.String r0 = ""
            r2.f332038q = r0
        L91:
            q01.a r0 = r7.f315816a
            java.util.LinkedList r0 = r0.f332027d
            r0.add(r2)
            goto Lb
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o01.f0.j(java.util.LinkedList):boolean");
    }
}
