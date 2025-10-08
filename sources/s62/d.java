package s62;

import com.tencent.mm.sdk.platformtools.m2;
import qb2.fd;
import qb2.id;
import zd2.b2;

/* loaded from: classes3.dex */
public final class d extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352188c = "LiveAppMsgLikeUpdateInterceptor";
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        r10 = (zd2.a5) r12.f342852a.a(zd2.a5.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        monitor-enter(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0084, code lost:
    
        r11 = r10.f443575m.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        if (r11.hasNext() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        r3 = r11.next();
        kotlin.jvm.internal.o.d(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009f, code lost:
    
        if (h(r3, r8, r0, r1) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        monitor-exit(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a4, code lost:
    
        monitor-exit(r10);
     */
    @Override // r62.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.util.LinkedList r13) {
        /*
            r12 = this;
            java.lang.String r0 = "msgList"
            kotlin.jvm.internal.o.g(r13, r0)
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Throwable -> Lad
        L9:
            boolean r0 = r13.hasNext()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r13.next()     // Catch: java.lang.Throwable -> Lad
            wq4.xa1 r0 = (wq4.xa1) r0     // Catch: java.lang.Throwable -> Lad
            wq4.uc1 r1 = new wq4.uc1     // Catch: java.lang.Throwable -> Lad
            r1.<init>()     // Catch: java.lang.Throwable -> Lad
            r2 = 4
            com.tencent.mm.protobuf.g r0 = r0.getByteString(r2)     // Catch: java.lang.Throwable -> Lad
            r2 = 0
            if (r0 == 0) goto L27
            byte[] r0 = r0.g()     // Catch: java.lang.Throwable -> Lad
            goto L28
        L27:
            r0 = r2
        L28:
            if (r0 != 0) goto L2c
        L2a:
            r1 = r2
            goto L3d
        L2c:
            r1.parseFrom(r0)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> Lad
            goto L3d
        L30:
            r0 = move-exception
            java.lang.String r1 = "safeParser"
            java.lang.String r3 = ""
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> Lad
            com.tencent.mm.sdk.platformtools.m2.m(r1, r3, r0)     // Catch: java.lang.Throwable -> Lad
            goto L2a
        L3d:
            if (r1 == 0) goto L9
            long r8 = r1.f411478d     // Catch: java.lang.Throwable -> Lad
            int r0 = r1.f411481g     // Catch: java.lang.Throwable -> Lad
            boolean r1 = r1.f411483i     // Catch: java.lang.Throwable -> Lad
            tb2.e r2 = r12.f342852a     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<zd2.t4> r3 = zd2.t4.class
            androidx.lifecycle.c1 r2 = r2.a(r3)     // Catch: java.lang.Throwable -> Lad
            zd2.t4 r2 = (zd2.t4) r2     // Catch: java.lang.Throwable -> Lad
            java.util.List r10 = r2.f444085f     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = "<get-msgList>(...)"
            kotlin.jvm.internal.o.f(r10, r2)     // Catch: java.lang.Throwable -> Lad
            monitor-enter(r10)     // Catch: java.lang.Throwable -> Lad
            java.util.Iterator r11 = r10.iterator()     // Catch: java.lang.Throwable -> Laa
        L5b:
            boolean r2 = r11.hasNext()     // Catch: java.lang.Throwable -> Laa
            if (r2 == 0) goto L77
            java.lang.Object r2 = r11.next()     // Catch: java.lang.Throwable -> Laa
            r3 = r2
            qb2.fd r3 = (qb2.fd) r3     // Catch: java.lang.Throwable -> Laa
            kotlin.jvm.internal.o.d(r3)     // Catch: java.lang.Throwable -> Laa
            r2 = r12
            r4 = r8
            r6 = r0
            r7 = r1
            boolean r2 = r2.h(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> Laa
            if (r2 == 0) goto L5b
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lad
            goto L9
        L77:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lad
            tb2.e r2 = r12.f342852a     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<zd2.a5> r3 = zd2.a5.class
            androidx.lifecycle.c1 r2 = r2.a(r3)     // Catch: java.lang.Throwable -> Lad
            r10 = r2
            zd2.a5 r10 = (zd2.a5) r10     // Catch: java.lang.Throwable -> Lad
            monitor-enter(r10)     // Catch: java.lang.Throwable -> Lad
            zd2.u4 r2 = r10.f443575m     // Catch: java.lang.Throwable -> La7
            java.util.Iterator r11 = r2.iterator()     // Catch: java.lang.Throwable -> La7
        L8a:
            boolean r2 = r11.hasNext()     // Catch: java.lang.Throwable -> La7
            if (r2 == 0) goto La4
            java.lang.Object r3 = r11.next()     // Catch: java.lang.Throwable -> La7
            kotlin.jvm.internal.o.d(r3)     // Catch: java.lang.Throwable -> La7
            r2 = r12
            r4 = r8
            r6 = r0
            r7 = r1
            boolean r2 = r2.h(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> La7
            if (r2 == 0) goto L8a
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lad
            goto L9
        La4:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lad
            goto L9
        La7:
            r13 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lad
            throw r13     // Catch: java.lang.Throwable -> Lad
        Laa:
            r13 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lad
            throw r13     // Catch: java.lang.Throwable -> Lad
        Lad:
            r13 = move-exception
            np2.b r0 = np2.b.f313277b
            java.lang.String r1 = "LiveMsgSliceMsgList"
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 124(0x7c, float:1.74E-43)
            r9 = 0
            ah0.z.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r0 = r12.f352188c
            java.lang.String r1 = "dealWithMsgList exception"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r13, r1, r2)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.d.d(java.util.LinkedList):void");
    }

    @Override // r62.s
    public boolean e() {
        return false;
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20062};
    }

    public final boolean h(Object obj, long j16, int i16, boolean z16) {
        if (!(obj instanceof fd) || !(obj instanceof id)) {
            return false;
        }
        fd fdVar = (fd) obj;
        if (fdVar.l() != j16) {
            return false;
        }
        id idVar = (id) obj;
        boolean zF = idVar.f();
        String str = this.f352188c;
        if (!zF || idVar.n() == z16) {
            idVar.u(i16);
            idVar.c(z16);
            idVar.b(true);
            ((b2) this.f342852a.a(b2.class)).V3("appMsg", obj);
            m2.j(str, "updateMsg, updateSeq:" + j16 + ", likeCount:" + i16 + ", selfLike:" + z16 + ", msg:" + ((fd) obj).j(), null);
        } else {
            m2.j(str, "updateMsg, ignore because it.selfOp:" + idVar.f() + ", it.selfLike:" + idVar.n() + ", selfLike:" + z16 + ", msg:" + fdVar.j(), null);
        }
        return true;
    }
}
