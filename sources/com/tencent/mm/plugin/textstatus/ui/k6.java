package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class k6 implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.flow.k f164106d;

    public k6(kotlinx.coroutines.flow.k kVar) {
        this.f164106d = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.tencent.mm.plugin.textstatus.ui.j6
            if (r0 == 0) goto L13
            r0 = r6
            com.tencent.mm.plugin.textstatus.ui.j6 r0 = (com.tencent.mm.plugin.textstatus.ui.j6) r0
            int r1 = r0.f164081e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f164081e = r1
            goto L18
        L13:
            com.tencent.mm.plugin.textstatus.ui.j6 r0 = new com.tencent.mm.plugin.textstatus.ui.j6
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f164080d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f164081e
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            android.text.Editable r6 = (android.text.Editable) r6
            int r6 = r6.length()
            if (r6 <= 0) goto L3d
            r6 = r3
            goto L3e
        L3d:
            r6 = 0
        L3e:
            if (r6 == 0) goto L4b
            r0.f164081e = r3
            kotlinx.coroutines.flow.k r6 = r4.f164106d
            java.lang.Object r5 = r6.emit(r5, r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.k6.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
