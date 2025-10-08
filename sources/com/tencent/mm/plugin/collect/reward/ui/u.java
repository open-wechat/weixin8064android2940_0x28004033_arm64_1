package com.tencent.mm.plugin.collect.reward.ui;

import android.text.TextWatcher;

/* loaded from: classes7.dex */
public class u implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public int f90917d = 0;

    public u(QrRewardMainUI qrRewardMainUI) {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r4) {
        /*
            r3 = this;
            r4.toString()
            r4.length()
            java.lang.String r0 = r4.toString()
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 == 0) goto L14
            r0 = 0
            r3.f90917d = r0
            goto L4f
        L14:
            int r1 = r3.f90917d
            if (r1 != 0) goto L4f
            java.lang.Class<qt1.r> r1 = qt1.r.class
            bv4.m r2 = bv4.n0.c(r1)
            qt1.r r2 = (qt1.r) r2
            nt1.b r2 = (nt1.b) r2
            r2.getClass()
            com.tencent.mm.smiley.w1 r2 = com.tencent.mm.smiley.w1.ga()
            boolean r2 = r2.da(r0)
            if (r2 != 0) goto L49
            bv4.m r1 = bv4.n0.c(r1)
            qt1.r r1 = (qt1.r) r1
            nt1.b r1 = (nt1.b) r1
            r1.getClass()
            com.tencent.mm.smiley.w1 r1 = com.tencent.mm.smiley.w1.ga()
            boolean r0 = r1.fa(r0)
            if (r0 == 0) goto L45
            goto L49
        L45:
            r0 = 1
            r3.f90917d = r0
            goto L4f
        L49:
            int r0 = r4.length()
            r3.f90917d = r0
        L4f:
            int r0 = r3.f90917d
            int r1 = r4.length()
            r4.delete(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.collect.reward.ui.u.afterTextChanged(android.text.Editable):void");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
