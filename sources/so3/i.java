package so3;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ int f357732d;

    /* renamed from: e */
    public final /* synthetic */ String f357733e;

    /* renamed from: f */
    public final /* synthetic */ Class f357734f;

    /* renamed from: g */
    public final /* synthetic */ qo3.q f357735g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i16, String str, r rVar, Class cls, qo3.q qVar) {
        super(0);
        this.f357732d = i16;
        this.f357733e = str;
        this.f357734f = cls;
        this.f357735g = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008a  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r12 = this;
            java.lang.Class<to3.a> r0 = to3.a.class
            byte[] r1 = ug0.k.f372755i
            monitor-enter(r1)
            rg0.m r2 = rg0.j1.b()     // Catch: java.lang.Throwable -> L9c
            r2.c()     // Catch: java.lang.Throwable -> L9c
            java.lang.Class<ug0.k> r2 = ug0.k.class
            boolean r2 = r2.isAssignableFrom(r0)     // Catch: java.lang.Throwable -> L9c
            if (r2 == 0) goto L94
            androidx.lifecycle.j1 r2 = new androidx.lifecycle.j1     // Catch: java.lang.Throwable -> L9c
            rg0.m r3 = rg0.j1.b()     // Catch: java.lang.Throwable -> L9c
            rg0.b r3 = r3.f345549g     // Catch: java.lang.Throwable -> L9c
            ug0.h r4 = new ug0.h     // Catch: java.lang.Throwable -> L9c
            r4.<init>()     // Catch: java.lang.Throwable -> L9c
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L9c
            androidx.lifecycle.c1 r0 = r2.a(r0)     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r1)
            to3.a r0 = (to3.a) r0
            java.lang.Class<to3.d> r1 = to3.d.class
            com.tencent.mm.sdk.storage.mvvm.MvvmStorage r0 = r0.C3(r1)
            r1 = r0
            to3.d r1 = (to3.d) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r2 = r12.f357732d
            r0.append(r2)
            r2 = 95
            r0.append(r2)
            java.lang.String r2 = r12.f357733e
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            to3.b r0 = r1.L3(r0)
            r7 = 0
            r8 = 3
            r9 = 0
            if (r0 == 0) goto L8a
            java.lang.Class r2 = r12.f357734f
            qo3.q r10 = r12.f357735g
            if (r2 == 0) goto L63
            java.lang.Object r2 = r2.newInstance()
            com.tencent.mm.protobuf.f r2 = (com.tencent.mm.protobuf.f) r2
            r11 = r2
            goto L64
        L63:
            r11 = r9
        L64:
            if (r11 == 0) goto L6b
            byte[] r2 = r0.field_data     // Catch: java.lang.Exception -> L6b
            r11.parseFrom(r2)     // Catch: java.lang.Exception -> L6b
        L6b:
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r2 = r0
            int r1 = com.tencent.mm.sdk.storage.mvvm.MvvmStorage.F3(r1, r2, r3, r4, r5, r6)
            if (r1 <= 0) goto L7f
            if (r10 == 0) goto L87
            r1 = 1
            r10.a(r8, r1, r0, r11)
            oh5.f0 r0 = oh5.f0.f319900a
            goto L88
        L7f:
            if (r10 == 0) goto L87
            r10.a(r8, r7, r0, r11)
            oh5.f0 r0 = oh5.f0.f319900a
            goto L88
        L87:
            r0 = r9
        L88:
            if (r0 != 0) goto L91
        L8a:
            qo3.q r0 = r12.f357735g
            if (r0 == 0) goto L91
            r0.a(r8, r7, r9, r9)
        L91:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        L94:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L9c
            java.lang.String r2 = "getLiveDB modelClass must extends BaseMvvmDB"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L9c
            throw r0     // Catch: java.lang.Throwable -> L9c
        L9c:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: so3.i.invoke():java.lang.Object");
    }
}
