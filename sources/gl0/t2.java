package gl0;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class t2 {

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f254223f = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    public final int f254224a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f254225b;

    /* renamed from: c, reason: collision with root package name */
    public final int f254226c;

    /* renamed from: d, reason: collision with root package name */
    public long f254227d;

    /* renamed from: e, reason: collision with root package name */
    public String f254228e;

    public t2(int i16) {
        this.f254224a = i16;
        boolean zA = true;
        if (i16 == 1 || i16 == 2) {
            zA = a3.a(a3.f254075d.a());
        } else if (i16 != 8) {
            zA = false;
        }
        this.f254225b = zA;
        this.f254226c = f254223f.incrementAndGet();
        this.f254228e = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            r5 = this;
            java.lang.String r0 = r5.f254228e
            int r0 = r0.length()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto Lc
            r0 = r1
            goto Ld
        Lc:
            r0 = r2
        Ld:
            r3 = 0
            java.lang.String r4 = "MicroMsg.proc.Recycler"
            if (r0 != 0) goto L2f
            gl0.w1 r0 = gl0.a3.f254075d
            gl0.a3 r0 = r0.a()
            boolean r0 = r0.p()
            if (r0 != 0) goto L1f
            goto L28
        L1f:
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.f181967h
            if (r0 != 0) goto L2a
            java.lang.String r0 = "abort: not-standby"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r0, r3)
        L28:
            r0 = r1
            goto L2b
        L2a:
            r0 = r2
        L2b:
            if (r0 == 0) goto L2e
            goto L2f
        L2e:
            return r2
        L2f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "abort: interrupted, from="
            r0.<init>(r2)
            int r2 = r5.f254224a
            r0.append(r2)
            java.lang.String r2 = ", id="
            r0.append(r2)
            int r2 = r5.f254226c
            r0.append(r2)
            java.lang.String r2 = ", interrupted="
            r0.append(r2)
            java.lang.String r2 = r5.f254228e
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r4, r0, r3)
            boolean r0 = r5.f254225b
            if (r0 == 0) goto L66
            gl0.w1 r0 = gl0.a3.f254075d
            gl0.a3 r0 = r0.a()
            java.lang.String r2 = "\u53d6\u6d88\u56de\u6536"
            r0.q(r2)
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gl0.t2.a():boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x038c, code lost:
    
        r6 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x038c A[EDGE_INSN: B:278:0x038c->B:95:0x038c BREAK  A[LOOP:2: B:257:0x0382->B:120:0x0414], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 2224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gl0.t2.b():void");
    }

    public final void c() {
        w1 w1Var = a3.f254075d;
        if ((w1Var.a().f254080a == null || kotlin.jvm.internal.o.b(w1Var.a().f254080a, this)) ? false : true) {
            return;
        }
        boolean z16 = this.f254224a != 40;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#retryOnAbort: resetLoop=" + z16, null);
        a3 a3VarA = w1Var.a();
        a3VarA.getClass();
        if (j2.f254112b.a()) {
            ((rd5.t0) rd5.t0.f344539d).g(new x2(a3VarA, z16));
        }
    }

    public String toString() {
        return "RecycleTask(from=" + this.f254224a + ", id=" + this.f254226c + ", interrupted='" + this.f254228e + "')";
    }
}
