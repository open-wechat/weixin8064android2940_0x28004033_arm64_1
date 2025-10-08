package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import wq4.e82;
import wq4.f82;
import wq4.hs6;
import wq4.kd;
import wq4.nh5;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class j2 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final FinderItem f235519t;

    /* renamed from: u, reason: collision with root package name */
    public final e82 f235520u;

    /* renamed from: v, reason: collision with root package name */
    public final FinderObject f235521v;

    /* renamed from: w, reason: collision with root package name */
    public final long f235522w;

    /* renamed from: x, reason: collision with root package name */
    public final String f235523x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.tencent.mm.protocal.protobuf.FinderObjectDesc] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public j2(FinderItem finderItem, byte[] bArr, int i16) {
        byte[] byteArray;
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        this.f235519t = finderItem;
        FinderObject feedObject = finderItem.getFeedObject();
        this.f235521v = feedObject;
        this.f235522w = finderItem.getLocalId();
        String clientId = finderItem.getClientId();
        this.f235523x = clientId;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermemberqaoprqa";
        lVar.f66577d = 7945;
        e82 e82Var = new e82();
        this.f235520u = e82Var;
        e82Var.f398019q = clientId;
        FinderObjectDesc objectDesc = feedObject.getObjectDesc();
        if (objectDesc != null && (byteArray = objectDesc.toByteArray()) != null) {
            FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
            try {
                finderObjectDesc.parseFrom(byteArray);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                finderObjectDesc = null;
            }
            if (finderObjectDesc != null) {
                e82 e82Var2 = this.f235520u;
                im2.e0.f270956a.b("Cgi.FinderMemberQAOprQA", finderObjectDesc, this.f235521v, this.f235519t);
                e82Var2.f398010e = finderObjectDesc;
            }
        }
        if (com.tencent.mm.storage.d3.L3(this.f235519t.field_username)) {
            e82 e82Var3 = this.f235520u;
            e82Var3.f398021s = 2;
            e82Var3.f398011f = this.f235519t.field_username;
        } else {
            e82 e82Var4 = this.f235520u;
            e82Var4.f398021s = 1;
            e82Var4.f398011f = this.f235519t.field_postinfo.getString(20);
        }
        this.f235520u.f398013h = this.f235521v.getRefObjectId();
        this.f235520u.f398012g = this.f235519t.field_postinfo.getString(19);
        this.f235520u.f398009d = i4.f235504a.a(7945);
        e82 e82Var5 = this.f235520u;
        e82Var5.f398018p = i16;
        e82Var5.f398022t |= 2;
        e82Var5.f398020r = System.currentTimeMillis();
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        xc3.r rVar = xc3.r.INSTANCE;
        nh5Var.d(rVar.Ug("ce_feed_publish"));
        hs6Var.f401006e = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(rVar.l());
        hs6Var.f401007f = nh5Var2;
        rq0 rq0Var = this.f235520u.f398009d;
        if (rq0Var != null) {
            rq0Var.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
        }
        yo3.l.INSTANCE.b(540999699);
        lVar.f66574a = this.f235520u;
        f82 f82Var = new f82();
        f82Var.setBaseResponse(new kd());
        kd baseResponse = f82Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = f82Var;
        StringBuilder sb6 = new StringBuilder("postRequest detail: clientId ");
        sb6.append(this.f235523x);
        sb6.append("  draftId:");
        FinderObjectDesc finderObjectDesc2 = this.f235520u.f398010e;
        sb6.append(finderObjectDesc2 != null ? Long.valueOf(finderObjectDesc2.getDraftObjectId()) : null);
        sb6.append(", mediaFeature:");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        sb6.append(" content: ");
        ?? r122 = this.f235520u.f398010e;
        sb6.append(ah0.b0.g(r122 != null ? r122 : ""));
        sb6.append(" refId: ");
        sb6.append(this.f235520u.f398013h);
        sb6.append(" localId:");
        sb6.append(this.f235519t.getLocalId());
        sb6.append(" originalFlag:");
        sb6.append(this.f235521v.getOriginalFlag());
        sb6.append(" opr_type: ");
        sb6.append(this.f235520u.f398018p);
        sb6.append(" memberProviderUsername: ");
        sb6.append(this.f235520u.f398012g);
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.FinderMemberQAOprQA", sb6.toString(), null);
        k(lVar.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    @Override // qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r19, int r20, java.lang.String r21, com.tencent.mm.protobuf.f r22, com.tencent.mm.modelbase.n1 r23) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r22
            wq4.f82 r3 = (wq4.f82) r3
            java.lang.String r4 = "resp"
            kotlin.jvm.internal.o.g(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "errType %d, errCode %d, errMsg %s, localId %s localId:"
            r4.<init>(r5)
            com.tencent.mm.plugin.finder.storage.FinderItem r5 = r0.f235519t
            long r6 = r5.getLocalId()
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r19)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r20)
            long r8 = r0.f235522w
            java.lang.Long r10 = java.lang.Long.valueOf(r8)
            r11 = r21
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7, r11, r10}
            java.lang.String r7 = "Cgi.FinderMemberQAOprQA"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r4, r6)
            r4 = 0
            if (r1 != 0) goto L4c
            if (r2 != 0) goto L4c
            com.tencent.mm.protocal.protobuf.FinderObject r1 = r3.f398862d
            im2.e0 r2 = im2.e0.f270956a
            java.lang.String r3 = ""
            r2.o(r5, r1, r3, r4)
            goto Lb4
        L4c:
            ql3.f r10 = ql3.f.INSTANCE
            r11 = 1279(0x4ff, double:6.32E-321)
            r13 = 6
            r15 = 1
            r17 = 0
            r10.idkeyStat(r11, r13, r15, r17)
            fk2.h4 r3 = fk2.h4.f230354a
            boolean r6 = r5.isLongVideo()
            r3.f(r6)
            r6 = 1
            r7 = 4
            if (r1 != r7) goto L7c
            r10 = -5002(0xffffffffffffec76, float:NaN)
            if (r2 == r10) goto L7a
            r10 = -5001(0xffffffffffffec77, float:NaN)
            if (r2 == r10) goto L7a
            r10 = -4065(0xfffffffffffff01f, float:NaN)
            if (r2 == r10) goto L7a
            r10 = -4059(0xfffffffffffff025, float:NaN)
            if (r2 == r10) goto L7a
            switch(r2) {
                case -4007: goto L7a;
                case -4006: goto L7a;
                case -4005: goto L7a;
                default: goto L79;
            }
        L79:
            goto L7c
        L7a:
            r10 = r4
            goto L7d
        L7c:
            r10 = r6
        L7d:
            r11 = -4013(0xfffffffffffff053, float:NaN)
            if (r2 != r11) goto L82
            r4 = r6
        L82:
            if (r1 == r7) goto L88
            if (r10 == 0) goto L88
            if (r4 == 0) goto Lb4
        L88:
            dl2.s r1 = dl2.t.f214868a
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r1.f(r8)
            if (r6 == 0) goto Lad
            if (r10 == 0) goto L9c
            if (r4 == 0) goto L98
            r6.setPostFailedAndNoAuth()
            goto La6
        L98:
            r6.setPostFailed()
            goto La6
        L9c:
            boolean r4 = r5.isLongVideo()
            r3.g(r4)
            r6.setPostFailedAndNotRetry(r2)
        La6:
            int r2 = r6.field_localFlag
            r5.field_localFlag = r2
            r1.l(r6)
        Lad:
            boolean r1 = r5.isLongVideo()
            r3.e(r1)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.j2.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}
