package com.tencent.mm.plugin.websearch;

/* loaded from: classes13.dex */
public final class l1 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f171562a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f171563b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f171564c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f171565d;

    public l1(m1 m1Var, int i16, float f16, boolean z16) {
        this.f171562a = m1Var;
        this.f171563b = i16;
        this.f171564c = f16;
        this.f171565d = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    @Override // pp4.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRequestPermissionsResult(int r12, java.lang.String[] r13, int[] r14) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onRequestPermissionsResult, requestCode: "
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r1 = ", permissions: "
            r0.append(r1)
            java.lang.String r1 = "toString(...)"
            r2 = 0
            if (r13 == 0) goto L1d
            java.lang.String r13 = java.util.Arrays.toString(r13)
            kotlin.jvm.internal.o.f(r13, r1)
            goto L1e
        L1d:
            r13 = r2
        L1e:
            r0.append(r13)
            java.lang.String r13 = ", grantResults: "
            r0.append(r13)
            if (r14 == 0) goto L30
            java.lang.String r13 = java.util.Arrays.toString(r14)
            kotlin.jvm.internal.o.f(r13, r1)
            goto L31
        L30:
            r13 = r2
        L31:
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            java.lang.String r0 = "MicroMsg.WebSearch.VoiceSearchService"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r13, r2)
            r13 = 80
            if (r12 != r13) goto Lab
            r12 = 0
            if (r14 == 0) goto L4e
            int r13 = r14.length
            r1 = 1
            if (r13 != 0) goto L4a
            r13 = r1
            goto L4b
        L4a:
            r13 = r12
        L4b:
            if (r13 != 0) goto L4e
            goto L4f
        L4e:
            r1 = r12
        L4f:
            if (r1 != 0) goto L52
            goto Lab
        L52:
            r12 = r14[r12]
            if (r12 != 0) goto L62
            com.tencent.mm.plugin.websearch.m1 r12 = r11.f171562a
            int r13 = r11.f171563b
            float r14 = r11.f171564c
            boolean r0 = r11.f171565d
            r12.da(r13, r14, r0)
            goto Lab
        L62:
            java.lang.String r12 = "onRequestPermissionsResult: permission denied"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r2)
            com.tencent.mm.plugin.websearch.m1 r12 = r11.f171562a
            com.tencent.mm.plugin.websearch.f1 r13 = com.tencent.mm.plugin.websearch.f1.f171522f
            java.lang.String r14 = "MICROPHONE PERMISSION DENIED"
            r12.fa(r13, r14)
            android.content.res.Resources r12 = com.tencent.mm.sdk.platformtools.a3.f181964e
            com.tencent.mm.plugin.websearch.m1 r13 = r11.f171562a
            java.lang.ref.WeakReference r13 = r13.f171567e
            if (r13 == 0) goto L7f
            java.lang.Object r13 = r13.get()
            com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView r13 = (com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView) r13
            goto L80
        L7f:
            r13 = r2
        L80:
            if (r13 == 0) goto L86
            android.content.Context r2 = r13.getContext()
        L86:
            r3 = r2
            r13 = 2131773078(0x7f104696, float:1.9177533E38)
            java.lang.String r4 = r12.getString(r13)
            r13 = 2131773094(0x7f1046a6, float:1.9177566E38)
            java.lang.String r5 = r12.getString(r13)
            r13 = 2131770147(0x7f103b23, float:1.9171589E38)
            java.lang.String r6 = r12.getString(r13)
            r13 = 2131757772(0x7f100acc, float:1.914649E38)
            java.lang.String r7 = r12.getString(r13)
            r8 = 0
            com.tencent.mm.plugin.websearch.j1 r9 = com.tencent.mm.plugin.websearch.j1.f171550d
            com.tencent.mm.plugin.websearch.k1 r10 = com.tencent.mm.plugin.websearch.k1.f171555d
            tw4.e1.B(r3, r4, r5, r6, r7, r8, r9, r10)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.websearch.l1.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
