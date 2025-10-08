package uj1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import wq4.li6;
import wq4.mi6;

/* loaded from: classes9.dex */
public final class t {

    /* renamed from: a */
    public final r f373425a;

    /* renamed from: b */
    public final ConcurrentLinkedQueue f373426b;

    /* renamed from: c */
    public final AtomicBoolean f373427c;

    public t(r onGetContact) {
        kotlin.jvm.internal.o.g(onGetContact, "onGetContact");
        this.f373425a = onGetContact;
        this.f373426b = new ConcurrentLinkedQueue();
        this.f373427c = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.String r17, java.lang.Boolean r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L11
            int r4 = r17.length()
            if (r4 != 0) goto Lf
            goto L11
        Lf:
            r4 = r3
            goto L12
        L11:
            r4 = r2
        L12:
            if (r4 == 0) goto L15
            return r3
        L15:
            com.tencent.wechat.iam.biz.u r4 = com.tencent.wechat.iam.biz.u.f203017b
            java.lang.String r5 = r4.c()
            java.lang.String r6 = "getPersonalCenterBizSync(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            java.lang.String r5 = zj1.l.a(r5)
            boolean r5 = kotlin.jvm.internal.o.b(r1, r5)
            r7 = 0
            java.lang.String r8 = "BizFans.BizFansContactLooper"
            if (r5 == 0) goto L34
            java.lang.String r1 = "self biz contact do not need update."
            com.tencent.mm.sdk.platformtools.m2.j(r8, r1, r7)
            return r3
        L34:
            java.util.concurrent.ConcurrentLinkedQueue r5 = r0.f373426b
            boolean r9 = r5.contains(r1)
            if (r9 == 0) goto L3d
            return r3
        L3d:
            java.lang.String r9 = "talker"
            kotlin.jvm.internal.o.g(r1, r9)
            xj1.c r9 = rj1.z0.da()
            xj1.a r9 = r9.x0(r1)
            if (r9 == 0) goto L69
            int r10 = nt0.kc.e()
            long r10 = (long) r10
            long r12 = r9.field_createTime
            long r10 = r10 - r12
            long r12 = r9.field_cacheLifetime
            r14 = 10
            int r9 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r9 >= 0) goto L5e
            r12 = r14
        L5e:
            int r9 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r9 <= 0) goto L64
            r9 = r2
            goto L65
        L64:
            r9 = r3
        L65:
            if (r9 != 0) goto L69
            r9 = r3
            goto L6a
        L69:
            r9 = r2
        L6a:
            if (r9 != 0) goto L73
            java.lang.String r1 = "talker contact do not need update."
            com.tencent.mm.sdk.platformtools.m2.j(r8, r1, r7)
            return r3
        L73:
            java.lang.String r3 = "@bizfansmsg"
            java.lang.String r1 = wk5.n0.W(r1, r3)
            r5.add(r1)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5 = r18
            boolean r1 = kotlin.jvm.internal.o.b(r5, r1)
            if (r1 == 0) goto L94
            java.lang.String r1 = r4.c()
            kotlin.jvm.internal.o.f(r1, r6)
            java.lang.String r1 = wk5.n0.W(r1, r3)
            r0.b(r1)
        L94:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uj1.t.a(java.lang.String, java.lang.Boolean):boolean");
    }

    public final void b(String str) {
        AtomicBoolean atomicBoolean = this.f373427c;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f373426b;
        if (concurrentLinkedQueue.isEmpty()) {
            m2.j("BizFans.BizFansContactLooper", "queue empty", null);
            atomicBoolean.set(false);
            this.f373425a.c();
            return;
        }
        int size = concurrentLinkedQueue.size();
        if (20 <= size) {
            size = 20;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < size; i16++) {
            String str2 = (String) concurrentLinkedQueue.poll();
            if (str2 != null) {
                linkedList.add(str2);
            }
        }
        li6 li6Var = new li6();
        li6Var.f404089d = str;
        li6Var.f404090e = linkedList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 28069;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mp/userattr";
        lVar.f66574a = li6Var;
        lVar.f66575b = new mi6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        m2.j("BizFans.BizFansContactLooper", "need get profile contact list: " + linkedList, null);
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new s(linkedList, this, str));
    }
}
