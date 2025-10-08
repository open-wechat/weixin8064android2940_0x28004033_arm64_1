package com.tencent.mm.plugin.product.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.v3;

/* loaded from: classes13.dex */
public class t implements v3 {

    /* renamed from: a */
    public volatile int f144545a;

    /* renamed from: b */
    public final /* synthetic */ Intent f144546b;

    /* renamed from: c */
    public final /* synthetic */ nf3.t f144547c;

    /* renamed from: d */
    public final /* synthetic */ w f144548d;

    public t(w wVar, Intent intent, nf3.t tVar) {
        this.f144548d = wVar;
        this.f144546b = intent;
        this.f144547c = tVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0069  */
    @Override // com.tencent.mm.sdk.platformtools.v3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() throws org.json.JSONException {
        /*
            r11 = this;
            com.tencent.mm.plugin.product.ui.w r0 = r11.f144548d
            android.content.Intent r1 = r11.f144546b
            nf3.t r2 = r11.f144547c
            r0.getClass()
            java.lang.String r3 = "key_product_scene"
            r4 = 3
            int r3 = r1.getIntExtra(r3, r4)
            com.tencent.mm.plugin.product.ui.w.f144559m = r3
            java.lang.String r3 = "key_product_info"
            java.lang.String r3 = r1.getStringExtra(r3)
            java.lang.String r5 = "key_product_id"
            java.lang.String r5 = r1.getStringExtra(r5)
            java.lang.String r6 = "key_source_url"
            java.lang.String r1 = r1.getStringExtra(r6)
            nf3.j r0 = r0.f144563g
            r0.getClass()
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r6 != 0) goto L31
            r0.f310902e = r1
        L31:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "Scene : "
            r1.<init>(r6)
            int r6 = com.tencent.mm.plugin.product.ui.w.f144559m
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r6 = "MicroMsg.MallProductUI"
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r7)
            int r1 = com.tencent.mm.plugin.product.ui.w.f144559m
            r6 = 1
            r8 = -1
            r9 = 0
            if (r1 == r6) goto L69
            r10 = 2
            if (r1 == r10) goto L69
            if (r1 == r4) goto L57
            r4 = 4
            if (r1 == r4) goto L69
            goto L7f
        L57:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r1 != 0) goto L7f
            nf3.t r1 = nf3.t.b(r2, r3)
            r0.u(r1, r7)
            java.lang.String r0 = r1.f310945a
            r5 = r0
            r2 = r1
            goto L7b
        L69:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r1 != 0) goto L7f
            nf3.t r2 = nf3.t.c(r2, r3)
            if (r2 == 0) goto L7d
            r0.u(r2, r7)
            java.lang.String r0 = r2.f310945a
            r5 = r0
        L7b:
            r0 = r9
            goto L80
        L7d:
            r0 = r8
            goto L80
        L7f:
            r0 = -2
        L80:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r1 != 0) goto L98
            rg0.j1.i()
            rg0.y r1 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r1 = r1.f345592b
            nf3.o r3 = new nf3.o
            r3.<init>(r2, r5, r9)
            r1.g(r3)
            r8 = r0
        L98:
            r11.f144545a = r8
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.product.ui.t.a():boolean");
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        v vVar;
        int i16 = this.f144545a;
        if (i16 != -1) {
            if (i16 != 0 || (vVar = this.f144548d.f144564h) == null) {
                return true;
            }
            vVar.a(0, 0, "");
            return true;
        }
        w wVar = this.f144548d;
        v vVar2 = wVar.f144564h;
        if (vVar2 == null) {
            return true;
        }
        vVar2.a(0, -1, wVar.f144560d.getString(R.string.gro));
        return true;
    }

    public String toString() {
        return super.toString() + "|initData";
    }
}
