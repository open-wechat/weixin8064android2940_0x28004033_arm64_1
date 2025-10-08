package wk2;

/* loaded from: classes3.dex */
public final class n1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ qd2.m0 f392992a;

    /* renamed from: b */
    public final /* synthetic */ b4 f392993b;

    /* renamed from: c */
    public final /* synthetic */ boolean f392994c;

    public n1(qd2.m0 m0Var, b4 b4Var, boolean z16) {
        this.f392992a = m0Var;
        this.f392993b = b4Var;
        this.f392994c = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0067  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r10) {
        /*
            r9 = this;
            com.tencent.mm.modelbase.f r10 = (com.tencent.mm.modelbase.f) r10
            java.lang.String r0 = "safeParser"
            java.lang.String r1 = ""
            com.tencent.mm.protobuf.f r2 = r10.f66523d
            wq4.s52 r2 = (wq4.s52) r2
            r3 = 0
            if (r2 == 0) goto Lca
            r4 = 1
            com.tencent.mm.protobuf.g r2 = r2.getByteString(r4)
            if (r2 == 0) goto Lca
            wq4.ex1 r5 = new wq4.ex1
            r5.<init>()
            byte[] r2 = r2.g()
            r5.parseFrom(r2)     // Catch: java.lang.Exception -> L21
            goto L2a
        L21:
            r2 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.m(r0, r1, r2)
            r5 = r3
        L2a:
            if (r5 == 0) goto Lca
            int r2 = r10.f66520a
            r6 = 0
            if (r2 != 0) goto L33
            r2 = r4
            goto L34
        L33:
            r2 = r6
        L34:
            oh5.f0 r7 = oh5.f0.f319900a
            wk2.b4 r8 = r9.f392993b
            if (r2 == 0) goto Lb8
            int r10 = r10.f66521b
            if (r10 != 0) goto Lb8
            wq4.cu2 r10 = new wq4.cu2
            r10.<init>()
            com.tencent.mm.protobuf.g r2 = r5.getByteString(r4)
            if (r2 == 0) goto L4e
            byte[] r2 = r2.g()
            goto L4f
        L4e:
            r2 = r3
        L4f:
            if (r2 != 0) goto L52
            goto L5e
        L52:
            r10.parseFrom(r2)     // Catch: java.lang.Exception -> L56
            goto L5f
        L56:
            r10 = move-exception
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            com.tencent.mm.sdk.platformtools.m2.m(r0, r1, r10)
        L5e:
            r10 = r3
        L5f:
            qd2.m0 r0 = r9.f392992a
            wq4.cu2 r2 = r0.f335606v
            r4 = 76
            if (r10 == 0) goto L6e
            com.tencent.mm.protobuf.f r10 = r10.getCustom(r4)
            wq4.f15 r10 = (wq4.f15) r10
            goto L6f
        L6e:
            r10 = r3
        L6f:
            r2.set(r4, r10)
            androidx.recyclerview.widget.c2 r10 = r8.S
            if (r10 == 0) goto L7d
            int r2 = r8.getAdapterPosition()
            r10.notifyItemChanged(r2)
        L7d:
            boolean r10 = r9.f392994c
            if (r10 != 0) goto Lab
            androidx.recyclerview.widget.c2 r10 = r8.S
            boolean r2 = r10 instanceof vk2.l1
            if (r2 == 0) goto L8a
            vk2.l1 r10 = (vk2.l1) r10
            goto L8b
        L8a:
            r10 = r3
        L8b:
            if (r10 == 0) goto Lca
            java.util.LinkedList r0 = r0.f335609y
            java.lang.String r2 = "<get-img_urls>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            java.lang.Object r0 = ph5.n0.X(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L9d
            goto L9e
        L9d:
            r1 = r0
        L9e:
            com.tencent.mm.ui.widget.MMRoundCornerImageView r0 = r8.D()
            java.lang.String r2 = "<get-productImg>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            r10.I(r1, r0)
            goto Lc9
        Lab:
            android.content.Context r10 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 2131765617(0x7f102971, float:1.91624E38)
            java.lang.String r0 = r10.getString(r0)
            tw4.u7.m(r10, r0)
            goto Lc9
        Lb8:
            android.view.View r10 = r8.itemView
            android.content.Context r10 = r10.getContext()
            java.lang.String r0 = r5.getString(r6)
            if (r0 != 0) goto Lc5
            goto Lc6
        Lc5:
            r1 = r0
        Lc6:
            tw4.u7.g(r10, r1)
        Lc9:
            r3 = r7
        Lca:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.n1.call(java.lang.Object):java.lang.Object");
    }
}
