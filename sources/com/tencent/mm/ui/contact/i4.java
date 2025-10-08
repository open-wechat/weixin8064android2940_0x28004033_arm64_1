package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.qc;

/* loaded from: classes4.dex */
public class i4 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupCardSelectUI f193877d;

    public i4(GroupCardSelectUI groupCardSelectUI) {
        this.f193877d = groupCardSelectUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    @Override // com.tencent.mm.ui.qc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mmOnActivityResult(int r10, int r11, android.content.Intent r12) {
        /*
            r9 = this;
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r10 != r0) goto Ldf
            r10 = -1
            if (r11 != r10) goto Ldf
            java.lang.String r10 = "Select_Contact"
            java.lang.String r0 = r12.getStringExtra(r10)
            java.lang.String r10 = "MicroMsg.GroupCardSelectUI"
            java.lang.String r11 = "CreateNewGroup select contact return"
            r12 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r10, r11, r12)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 == 0) goto L1e
            com.tencent.mm.sdk.platformtools.m2.j(r10, r11, r12)
        L1e:
            com.tencent.mm.ui.contact.GroupCardSelectUI r10 = r9.f193877d
            android.content.Intent r11 = r10.getIntent()
            java.lang.String r12 = "key_bind_param"
            java.io.Serializable r11 = r11.getSerializableExtra(r12)
            r53.w2 r11 = (r53.w2) r11
            java.lang.Class<r53.y2> r12 = r53.y2.class
            bv4.m r12 = bv4.n0.c(r12)
            r53.y2 r12 = (r53.y2) r12
            androidx.appcompat.app.AppCompatActivity r10 = r10.getContext()
            com.tencent.mm.ui.contact.h4 r6 = new com.tencent.mm.ui.contact.h4
            r6.<init>(r9)
            hm.s r12 = (hm.s) r12
            r12.getClass()
            java.lang.String r12 = "context"
            kotlin.jvm.internal.o.g(r10, r12)
            java.lang.String r12 = "param"
            kotlin.jvm.internal.o.g(r11, r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r7 = 1
            r8 = 0
            if (r0 == 0) goto L64
            int r1 = r0.length()
            if (r1 <= 0) goto L5f
            r1 = r7
            goto L60
        L5f:
            r1 = r8
        L60:
            if (r1 != r7) goto L64
            r1 = r7
            goto L65
        L64:
            r1 = r8
        L65:
            if (r1 == 0) goto Lae
            java.lang.String r1 = ","
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            java.util.List r0 = wk5.n0.b0(r0, r1, r2, r3, r4, r5)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L7e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L9a
            java.lang.Object r2 = r0.next()
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.length()
            if (r3 <= 0) goto L93
            r3 = r7
            goto L94
        L93:
            r3 = r8
        L94:
            if (r3 == 0) goto L7e
            r1.add(r2)
            goto L7e
        L9a:
            java.util.Iterator r0 = r1.iterator()
        L9e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lae
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r12.add(r1)
            goto L9e
        Lae:
            kotlin.jvm.internal.h0 r0 = new kotlin.jvm.internal.h0
            r0.<init>()
            hm.d r1 = new hm.d
            r1.<init>(r0, r10)
            ah0.v.V(r1)
            java.lang.Class<s80.e> r1 = s80.e.class
            bv4.m r1 = bv4.n0.c(r1)
            s80.e r1 = (s80.e) r1
            java.lang.String r2 = "@chatroom"
            r80.e r1 = (r80.e) r1
            ms4.f r1 = r1.aa(r2)
            java.lang.String r2 = r11.f342445d
            java.lang.String r11 = r11.f342450i
            java.lang.String r3 = ""
            com.tencent.mm.roomsdk.model.factory.a r11 = r1.q(r3, r12, r2, r11)
            hm.f r12 = new hm.f
            r12.<init>(r0, r6, r10)
            r11.f181771d = r12
            r11.b()
        Ldf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.i4.mmOnActivityResult(int, int, android.content.Intent):void");
    }
}
