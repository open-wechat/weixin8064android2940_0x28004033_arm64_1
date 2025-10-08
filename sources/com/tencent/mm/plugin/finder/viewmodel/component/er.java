package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class er implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gl.dd f126257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hr f126258b;

    public er(gl.dd ddVar, hr hrVar) {
        this.f126257a = ddVar;
        this.f126258b = hrVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r9) throws org.json.JSONException {
        /*
            r8 = this;
            com.tencent.mm.modelbase.f r9 = (com.tencent.mm.modelbase.f) r9
            r0 = 0
            gl.dd r1 = r8.f126257a
            if (r9 != 0) goto L2c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "result == null id "
            r9.<init>(r2)
            long r2 = r1.field_id
            r9.append(r2)
            java.lang.String r2 = " content "
            r9.append(r2)
            java.lang.String r1 = r1.field_content
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.x8.G1(r1)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            java.lang.String r1 = "SimpleUIComponent"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r0)
            goto Ldb
        L2c:
            int r2 = r9.f66520a
            com.tencent.mm.plugin.finder.viewmodel.component.hr r3 = r8.f126258b
            if (r2 != 0) goto L36
            int r4 = r9.f66521b
            if (r4 == 0) goto L3e
        L36:
            int r4 = r9.f66521b
            boolean r2 = j42.o.b(r2, r4)
            if (r2 == 0) goto Ld6
        L3e:
            com.tencent.mm.protobuf.f r9 = r9.f66523d
            wq4.wz0 r9 = (wq4.wz0) r9
            r2 = 2
            com.tencent.mm.protobuf.f r9 = r9.getCustom(r2)
            com.tencent.mm.protocal.protobuf.FinderObject r9 = (com.tencent.mm.protocal.protobuf.FinderObject) r9
            if (r9 == 0) goto Ldb
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract r4 = com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract.f115902a
            int r5 = r3.f126583d
            int r6 = r3.f126585f
            r4.v(r2, r5, r6)
            java.lang.String r5 = "feed_object_id"
            long r6 = r9.getId()
            r2.putExtra(r5, r6)
            java.lang.String r5 = "feed_object_nonceid"
            java.lang.String r6 = r9.getObjectNonceId()
            r2.putExtra(r5, r6)
            long r5 = r1.field_id
            java.lang.String r7 = "mention_id"
            r2.putExtra(r7, r5)
            java.lang.String r5 = "mention_create_time"
            int r6 = r1.field_createTime
            r2.putExtra(r5, r6)
            java.lang.String r5 = "from_scene"
            int r6 = r3.f126583d
            r2.putExtra(r5, r6)
            com.tencent.mm.protocal.protobuf.FinderContact r5 = r9.getContact()
            if (r5 == 0) goto L8c
            java.lang.String r5 = r5.getUsername()
            if (r5 != 0) goto L8e
        L8c:
            java.lang.String r5 = ""
        L8e:
            java.lang.String r7 = "feed_username"
            r2.putExtra(r7, r5)
            r5 = 1
            if (r6 != r5) goto Lb4
            com.tencent.mm.protocal.protobuf.FinderContact r9 = r9.getContact()
            if (r9 == 0) goto La1
            java.lang.String r9 = r9.getUsername()
            goto La2
        La1:
            r9 = r0
        La2:
            java.lang.String r6 = r3.f126588i
            if (r6 == 0) goto Lad
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.D0(r9, r6)
            if (r9 == 0) goto Lb4
            goto Lb5
        Lad:
            java.lang.String r9 = "username"
            kotlin.jvm.internal.o.o(r9)
            throw r0
        Lb4:
            r5 = 0
        Lb5:
            java.lang.String r9 = "feed_is_self"
            r2.putExtra(r9, r5)
            r4.s(r2, r1)
            com.tencent.mm.plugin.finder.viewmodel.component.fz r9 = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1
            android.app.Activity r0 = r3.getContext()
            r9.c(r0, r2)
            java.lang.Class<com.tencent.mm.plugin.finder.assist.j0> r9 = com.tencent.mm.plugin.finder.assist.j0.class
            bv4.m r9 = bv4.n0.c(r9)
            com.tencent.mm.plugin.finder.assist.j0 r9 = (com.tencent.mm.plugin.finder.assist.j0) r9
            androidx.appcompat.app.AppCompatActivity r0 = r3.getActivity()
            r9.Jd(r0, r2)
            goto Ldb
        Ld6:
            int r9 = r9.f66521b
            com.tencent.mm.plugin.finder.viewmodel.component.hr.B3(r3, r9)
        Ldb:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.er.call(java.lang.Object):java.lang.Object");
    }
}
