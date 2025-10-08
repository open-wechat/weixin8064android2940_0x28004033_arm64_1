package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.k4;
import wq4.l4;
import wq4.m4;
import wq4.ro4;

/* loaded from: classes7.dex */
public final class p extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public int f322937d;

    /* renamed from: e, reason: collision with root package name */
    public final String f322938e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322939f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322940g;

    public p(mx0.j0 openIMKefuOpContactRequest, k4 addContactContext) {
        kotlin.jvm.internal.o.g(openIMKefuOpContactRequest, "openIMKefuOpContactRequest");
        kotlin.jvm.internal.o.g(addContactContext, "addContactContext");
        this.f322938e = "";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new l4();
        lVar.f66575b = new m4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addopenimkefucontact";
        lVar.f66577d = 6849;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322940g = oVarA;
        String str = openIMKefuOpContactRequest.f307456a;
        String str2 = str != null ? str : "";
        this.f322938e = str2;
        l4 l4Var = (l4) oVarA.f66620a.f66594a;
        if (l4Var != null) {
            l4Var.f403730d = str2;
        }
        if (l4Var != null) {
            l4Var.f403731e = addContactContext;
        }
        byte[] bArr = openIMKefuOpContactRequest.f307460e;
        if (bArr != null) {
            if ((!(bArr.length == 0)) && l4Var != null) {
                l4Var.f403732f = com.tencent.mm.protobuf.g.b(bArr);
            }
        }
        if (l4Var != null) {
            l4Var.f403733g = openIMKefuOpContactRequest.f307461f;
        }
        StringBuilder sb6 = new StringBuilder("addOpenImKefuContact username: ");
        sb6.append(str2);
        sb6.append(", url: ");
        sb6.append(addContactContext.f402867d);
        sb6.append(", ticket: ");
        sb6.append(addContactContext.f402869f);
        sb6.append(", scene: ");
        ro4 ro4Var = addContactContext.f402870g;
        sb6.append(ro4Var != null ? Integer.valueOf(ro4Var.f409203d) : null);
        sb6.append(", entityId: ");
        ro4 ro4Var2 = addContactContext.f402870g;
        sb6.append(ro4Var2 != null ? ro4Var2.f409204e : null);
        sb6.append(" spamContext:");
        sb6.append(bArr);
        sb6.append(", finder_context:");
        sb6.append(l4Var != null ? l4Var.f403733g : null);
        m2.j("MicroMsg.NetSceneAddOpenIMKefuContact", sb6.toString(), null);
        StringBuilder sb7 = new StringBuilder("[addKefuContact] finderContext:");
        sb7.append(l4Var != null ? l4Var.f403733g : null);
        m2.j("kenneth_PromoteReport", sb7.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322939f = u0Var;
        return dispatch(sVar, this.f322940g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6849;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r5, int r6, int r7, java.lang.String r8, com.tencent.mm.network.v0 r9, byte[] r10) {
        /*
            r4 = this;
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r9 = "addOpenImKefuContact onGYNetEnd errType: "
            r5.<init>(r9)
            r5.append(r6)
            java.lang.String r9 = ", errCode: "
            r5.append(r9)
            r5.append(r7)
            java.lang.String r9 = ", errMsg: "
            r5.append(r9)
            r5.append(r8)
            java.lang.String r9 = ", type: 6849"
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            java.lang.String r9 = "MicroMsg.NetSceneAddOpenIMKefuContact"
            r10 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r9, r5, r10)
            if (r6 != 0) goto L91
            if (r7 == 0) goto L2e
            goto L91
        L2e:
            com.tencent.mm.modelbase.o r5 = r4.f322940g
            if (r5 == 0) goto L37
            com.tencent.mm.modelbase.n r5 = r5.f66621b
            com.tencent.mm.protobuf.f r5 = r5.f66604a
            goto L38
        L37:
            r5 = r10
        L38:
            wq4.m4 r5 = (wq4.m4) r5
            r0 = 0
            if (r5 == 0) goto L6d
            wq4.qo4 r1 = r5.f404640e
            if (r1 == 0) goto L6d
            java.lang.String r1 = r1.f408414d
            if (r1 == 0) goto L6d
            int r2 = r1.length()
            if (r2 <= 0) goto L4d
            r2 = 1
            goto L4e
        L4d:
            r2 = r0
        L4e:
            if (r2 == 0) goto L51
            goto L52
        L51:
            r1 = r10
        L52:
            if (r1 == 0) goto L6d
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_KEFU_ENC_USERNAME_STRING_SYNC
            r2.x(r3, r1)
            java.lang.String r2 = "NetSceneAddOpenIMKefuContact encUserName = "
            java.lang.String r1 = r2.concat(r1)
            com.tencent.mm.sdk.platformtools.m2.j(r9, r1, r10)
            oh5.f0 r1 = oh5.f0.f319900a
            goto L6e
        L6d:
            r1 = r10
        L6e:
            if (r1 != 0) goto L82
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_KEFU_ENC_USERNAME_STRING_SYNC
            r1.x(r2, r10)
            java.lang.String r1 = "NetSceneAddOpenIMKefuContact encUserName is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r1, r10)
        L82:
            if (r5 == 0) goto L86
            int r0 = r5.f404639d
        L86:
            r4.f322937d = r0
            com.tencent.mm.modelbase.u0 r5 = r4.f322939f
            kotlin.jvm.internal.o.d(r5)
            r5.onSceneEnd(r6, r7, r8, r4)
            return
        L91:
            com.tencent.mm.modelbase.u0 r5 = r4.f322939f
            kotlin.jvm.internal.o.d(r5)
            r5.onSceneEnd(r6, r7, r8, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ox0.p.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
