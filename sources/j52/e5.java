package j52;

/* loaded from: classes.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f276984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f276985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f276986f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f276987g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m5 f276988h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(int i16, int i17, di5.l lVar, com.tencent.mm.modelbase.n1 n1Var, m5 m5Var) {
        super(0);
        this.f276984d = i16;
        this.f276985e = i17;
        this.f276986f = lVar;
        this.f276987g = n1Var;
        this.f276988h = m5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r7 = this;
            int r0 = r7.f276984d
            di5.l r1 = r7.f276986f
            if (r0 != 0) goto L87
            int r0 = r7.f276985e
            if (r0 != 0) goto L87
            if (r1 == 0) goto L11
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.invoke(r0)
        L11:
            com.tencent.mm.modelbase.n1 r0 = r7.f276987g
            boolean r1 = r0 instanceof rb2.s2
            r2 = 0
            if (r1 == 0) goto L1b
            rb2.s2 r0 = (rb2.s2) r0
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 == 0) goto L2b
            com.tencent.mm.modelbase.o r0 = r0.f344050g
            com.tencent.mm.modelbase.n r0 = r0.f66621b
            com.tencent.mm.protobuf.f r0 = r0.f66604a
            boolean r1 = r0 instanceof wq4.gn1
            if (r1 == 0) goto L2b
            wq4.gn1 r0 = (wq4.gn1) r0
            goto L2c
        L2b:
            r0 = r2
        L2c:
            boolean r1 = r0 instanceof wq4.gn1
            if (r1 == 0) goto L31
            goto L32
        L31:
            r0 = r2
        L32:
            if (r0 == 0) goto L8e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "resp = "
            r1.<init>(r3)
            org.json.JSONObject r3 = ah0.b0.g(r0)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "FinderLiveSelfLotteryHistoryResultUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            j52.m5 r1 = r7.f276988h
            r1.f277118i = r0
            r3 = 1
            java.util.LinkedList r0 = r0.getList(r3)
            java.util.ArrayList r4 = r1.f277116g
            if (r0 == 0) goto L74
            java.util.Iterator r0 = r0.iterator()
        L5c:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L74
            java.lang.Object r5 = r0.next()
            wq4.x05 r5 = (wq4.x05) r5
            sf2.x2 r6 = new sf2.x2
            kotlin.jvm.internal.o.d(r5)
            r6.<init>(r5)
            r4.add(r6)
            goto L5c
        L74:
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = r1.f277115f
            if (r0 == 0) goto L81
            int r1 = r4.size()
            int r1 = r1 - r3
            r0.notifyItemInserted(r1)
            goto L8e
        L81:
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.o.o(r0)
            throw r2
        L87:
            if (r1 == 0) goto L8e
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.invoke(r0)
        L8e:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.e5.invoke():java.lang.Object");
    }
}
