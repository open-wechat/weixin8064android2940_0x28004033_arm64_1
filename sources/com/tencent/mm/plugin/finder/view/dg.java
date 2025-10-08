package com.tencent.mm.plugin.finder.view;

import android.text.TextWatcher;

/* loaded from: classes2.dex */
public final class dg implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostTextModifyView f124051d;

    public dg(FinderPostTextModifyView finderPostTextModifyView) {
        this.f124051d = finderPostTextModifyView;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r9) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            java.lang.String r0 = java.lang.String.valueOf(r9)
            int r0 = com.tencent.mm.ui.tools.q3.f(r0)
            com.tencent.mm.plugin.finder.view.FinderPostTextModifyView r1 = r8.f124051d
            int r2 = com.tencent.mm.plugin.finder.view.FinderPostTextModifyView.a(r1)
            int r2 = r2 - r0
            float r0 = (float) r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            com.tencent.mm.plugin.finder.view.ko r2 = r1.f123616x
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L54
            java.lang.String r9 = java.lang.String.valueOf(r9)
            sf2.p6 r5 = r1.f123611s
            vi2.u0 r2 = (vi2.u0) r2
            java.lang.String r6 = "textType"
            kotlin.jvm.internal.o.g(r5, r6)
            sf2.p6 r6 = sf2.p6.f355524f
            if (r5 != r6) goto L54
            q52.p r5 = q52.v.f333301a
            androidx.appcompat.app.AppCompatActivity r6 = r2.getActivity()
            java.lang.String r7 = r2.M3()
            java.lang.String r9 = r5.b(r6, r9, r7)
            int r5 = r9.length()
            if (r5 != 0) goto L41
            r5 = r4
            goto L42
        L41:
            r5 = r3
        L42:
            if (r5 == 0) goto L4f
            tw4.d5 r9 = r2.f382412x
            if (r9 == 0) goto L4b
            r9.dismiss()
        L4b:
            r9 = 0
            r2.f382412x = r9
            goto L54
        L4f:
            r2.b4(r9)
            r9 = r3
            goto L55
        L54:
            r9 = r4
        L55:
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 < 0) goto L5d
            if (r9 == 0) goto L5d
            r3 = r4
        L5d:
            com.tencent.mm.ui.widget.button.WeButton r9 = r1.f123602g
            r9.setEnabled(r3)
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 >= 0) goto L67
            r0 = r2
        L67:
            int r9 = (int) r0
            java.lang.String r9 = java.lang.String.valueOf(r9)
            android.widget.TextView r0 = r1.f123606n
            r0.setText(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.dg.afterTextChanged(android.text.Editable):void");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
