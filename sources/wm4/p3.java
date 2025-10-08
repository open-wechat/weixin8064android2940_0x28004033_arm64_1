package wm4;

import android.content.IntentFilter;
import com.tencent.mm.plugin.xlabeffect.WeVisUpdateReceiver;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import wq4.bv6;
import wq4.cv6;

/* loaded from: classes6.dex */
public final class p3 {

    /* renamed from: a */
    public static final p3 f393888a;

    /* renamed from: b */
    public static final LinkedList f393889b;

    /* renamed from: c */
    public static final bv6 f393890c;

    /* renamed from: d */
    public static bv6 f393891d;

    /* renamed from: e */
    public static final LinkedList f393892e;

    /* renamed from: f */
    public static final LinkedHashSet f393893f;

    static {
        p3 p3Var = new p3();
        f393888a = p3Var;
        f393889b = new LinkedList();
        f393890c = new bv6();
        f393891d = new bv6();
        f393892e = new LinkedList();
        f393893f = new LinkedHashSet();
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            return;
        }
        p3Var.c();
        int i16 = WeVisUpdateReceiver.f178379a;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            throw new RuntimeException("WeVisUpdateReceiver can only register from non main process!");
        }
        if (eo.h.a(33)) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(new WeVisUpdateReceiver(), new IntentFilter("com.tencent.mm.WeVisUpdate"));
        } else {
            com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(new WeVisUpdateReceiver(), new IntentFilter("com.tencent.mm.WeVisUpdate"), 4);
        }
    }

    public final void a(int i16, int i17, String path) {
        boolean z16;
        Object next;
        kotlin.jvm.internal.o.g(path, "path");
        StringBuilder sb6 = new StringBuilder();
        a3 a3Var = a3.f393682a;
        sb6.append(a3.f393686e);
        sb6.append('/');
        sb6.append(i16);
        sb6.append('.');
        sb6.append(i17);
        String string = sb6.toString();
        LinkedList NewConfigList = f393891d.f395944d;
        kotlin.jvm.internal.o.f(NewConfigList, "NewConfigList");
        Iterator it = NewConfigList.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            cv6 cv6Var = (cv6) next;
            if (cv6Var.f396829d == i16 && cv6Var.f396830e == i17) {
                break;
            }
        }
        cv6 cv6Var2 = (cv6) next;
        if (cv6Var2 == null || !kotlin.jvm.internal.o.b(((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ma(i16, i17), cv6Var2.f396831f)) {
            return;
        }
        String str = cv6Var2.f396832g;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        w6.f(string);
        w6.h(string);
        w6.v(string);
        w6.c(path, string + '/' + cv6Var2.f396832g);
        l4.f393854a.b(5, i16, i17);
    }

    public final com.tencent.mm.sdk.platformtools.r4 b() {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("WeVision_ModelInfo");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", "initOtherProcess: ", null);
        byte[] bArrJ = b().j("local_info");
        bv6 bv6Var = f393890c;
        if (bArrJ != null) {
            try {
                bv6Var.parseFrom(bArrJ);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        g();
    }

    public final void d(long j16) {
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = b().getLong("cgi_time", 0L);
        StringBuilder sb6 = new StringBuilder("loadRemoteInfoAfterLast: last:");
        sb6.append(j17);
        sb6.append(" diff:");
        long j18 = jCurrentTimeMillis - j17;
        sb6.append(j18);
        sb6.append(", ");
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", sb6.toString(), null);
        ((rd5.t0) rd5.t0.f344539d).A("WeVisModelMgr_cgi");
        if (j18 >= j16) {
            ((rd5.t0) rd5.t0.f344539d).h(n3.f393867d, "WeVisModelMgr_cgi");
        } else {
            ((rd5.t0) rd5.t0.f344539d).k(o3.f393876d, (j17 + j16) - jCurrentTimeMillis, "WeVisModelMgr_cgi");
        }
    }

    public final void e() {
        LinkedList linkedList = f393892e;
        linkedList.clear();
        LinkedList NewConfigList = f393891d.f395944d;
        kotlin.jvm.internal.o.f(NewConfigList, "NewConfigList");
        ArrayList arrayList = new ArrayList(ph5.d0.q(NewConfigList, 10));
        Iterator it = NewConfigList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((cv6) it.next()).f396829d));
        }
        linkedList.addAll(ph5.n0.O(arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x001b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0088 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r8 = this;
            r0 = 0
            java.lang.String r1 = "MicroMsg.WeVisModelMgr"
            java.lang.String r2 = "updateLocalModelInfo: "
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            wq4.bv6 r1 = wm4.p3.f393891d
            java.util.LinkedList r1 = r1.f395944d
            java.lang.String r2 = "NewConfigList"
            kotlin.jvm.internal.o.f(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L1b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8c
            java.lang.Object r2 = r1.next()
            wq4.cv6 r2 = (wq4.cv6) r2
            wm4.r3 r3 = wm4.r3.f393915a
            java.util.LinkedHashMap r3 = wm4.r3.f393918d
            int r4 = r2.f396829d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r3 = r3.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L1b
            java.lang.Class<rw.r> r3 = rw.r.class
            bv4.m r3 = bv4.n0.c(r3)
            rw.r r3 = (rw.r) r3
            int r4 = r2.f396829d
            int r5 = r2.f396830e
            qw.a r3 = (qw.a) r3
            java.lang.String r3 = r3.ma(r4, r5)
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L58
            int r6 = r3.length()
            if (r6 != 0) goto L56
            goto L58
        L56:
            r6 = r4
            goto L59
        L58:
            r6 = r5
        L59:
            if (r6 != 0) goto L1b
            java.lang.String r6 = r2.f396831f
            boolean r3 = kotlin.jvm.internal.o.b(r3, r6)
            if (r3 == 0) goto L1b
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L6b
        L69:
            r4 = r5
            goto L86
        L6b:
            java.util.Iterator r3 = r0.iterator()
        L6f:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L69
            java.lang.Object r6 = r3.next()
            wq4.cv6 r6 = (wq4.cv6) r6
            int r6 = r6.f396829d
            int r7 = r2.f396829d
            if (r6 != r7) goto L83
            r6 = r5
            goto L84
        L83:
            r6 = r4
        L84:
            if (r6 == 0) goto L6f
        L86:
            if (r4 == 0) goto L1b
            r0.add(r2)
            goto L1b
        L8c:
            wq4.bv6 r1 = wm4.p3.f393890c
            r1.f395944d = r0
            com.tencent.mm.sdk.platformtools.r4 r0 = r8.b()
            java.lang.String r2 = "local_info"
            byte[] r1 = ah0.v.C(r1)
            r0.D(r2, r1)
            com.tencent.mm.sdk.platformtools.r4 r0 = r8.b()
            int r1 = qa5.i.f334114a
            if (r1 != 0) goto Laa
            r1 = 2014100(0x1ebb94, float:2.822355E-39)
            qa5.i.f334114a = r1
        Laa:
            int r1 = qa5.i.f334114a
            java.lang.String r2 = "sdk_version"
            r0.putInt(r2, r1)
            r8.g()
            int r0 = com.tencent.mm.plugin.xlabeffect.WeVisUpdateReceiver.f178379a
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r0 == 0) goto Ld7
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "com.tencent.mm.WeVisUpdate"
            r0.<init>(r1)
            java.lang.String r1 = "type"
            java.lang.String r2 = "wevis_model"
            r0.putExtra(r1, r2)
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.a3.f181961b
            r0.setPackage(r1)
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1.sendBroadcast(r0)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wm4.p3.f():void");
    }

    public final void g() {
        LinkedList linkedList = f393889b;
        synchronized (linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", "updateLocalModelList: ", null);
            linkedList.clear();
            LinkedList<cv6> NewConfigList = f393890c.f395944d;
            kotlin.jvm.internal.o.f(NewConfigList, "NewConfigList");
            for (cv6 cv6Var : NewConfigList) {
                r3 r3Var = r3.f393915a;
                String str = (String) r3.f393918d.get(Integer.valueOf(cv6Var.f396829d));
                if (str != null && cv6Var.f396831f != null && cv6Var.f396832g != null) {
                    q3 q3Var = new q3();
                    q3Var.f393905a = str;
                    String md52 = cv6Var.f396831f;
                    kotlin.jvm.internal.o.f(md52, "md5");
                    q3Var.f393908d = md52;
                    q3Var.f393906b = cv6Var.f396829d;
                    q3Var.f393907c = cv6Var.f396830e;
                    String filename = cv6Var.f396832g;
                    kotlin.jvm.internal.o.f(filename, "filename");
                    q3Var.f393909e = filename;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", "updateLocalModelList: " + str + ", " + cv6Var.f396829d + '.' + cv6Var.f396830e + ", " + cv6Var.f396831f + ", " + cv6Var.f396832g, null);
                    f393889b.add(q3Var);
                }
            }
        }
    }
}
