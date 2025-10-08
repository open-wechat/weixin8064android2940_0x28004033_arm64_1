package com.tencent.mm.plugin.finder.live.plugin;

import android.text.TextWatcher;

/* loaded from: classes3.dex */
public final class xo implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f109041d;

    public xo(nr nrVar) {
        this.f109041d = nrVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r8) throws android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            r7 = this;
            java.lang.String r8 = "Finder.LiveInputPlugin"
            java.lang.String r0 = "[afterTextChanged]"
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r8, r0, r1)
            com.tencent.mm.plugin.finder.live.plugin.nr r0 = r7.f109041d
            int r2 = r0.f107621t
            com.tencent.mm.ui.widget.MMEditText r3 = r0.f107632y
            a45.f r4 = a45.f.b(r3)
            r5 = 1
            r4.f1004f = r5
            r4.f1003e = r2
            com.tencent.mm.ui.tools.o3 r6 = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2
            r4.f1005g = r6
            r4.f999a = r5
            com.tencent.mm.plugin.finder.live.plugin.tp r6 = new com.tencent.mm.plugin.finder.live.plugin.tp
            r6.<init>(r0, r2)
            r4.d(r6)
            com.tencent.mm.plugin.finder.live.plugin.wo r2 = new com.tencent.mm.plugin.finder.live.plugin.wo
            r2.<init>(r0)
            r3.post(r2)
            com.tencent.mm.plugin.finder.live.plugin.ks r2 = r0.U
            if (r2 == 0) goto L34
            r2.b()
        L34:
            android.text.Editable r2 = r3.getText()
            r4 = 0
            if (r2 == 0) goto L43
            int r2 = r2.length()
            if (r2 <= 0) goto L43
            r2 = r5
            goto L44
        L43:
            r2 = r4
        L44:
            if (r2 == 0) goto L56
            android.text.Editable r2 = r3.getText()
            if (r2 == 0) goto L52
            boolean r2 = wk5.n0.K(r2)
            r2 = r2 ^ r5
            goto L53
        L52:
            r2 = r4
        L53:
            if (r2 == 0) goto L56
            goto L57
        L56:
            r5 = r4
        L57:
            boolean r2 = r0.V
            if (r5 != r2) goto L5c
            return
        L5c:
            r0.V = r5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "[afterTextChanged] text = "
            r0.<init>(r2)
            android.text.Editable r2 = r3.getText()
            if (r2 != 0) goto L6d
            java.lang.String r2 = ""
        L6d:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.xo.afterTextChanged(android.text.Editable):void");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0179  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onTextChanged(java.lang.CharSequence r21, int r22, int r23, int r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.xo.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }
}
