package lb1;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes8.dex */
public final class g1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ j1 f297138d;

    public g1(j1 j1Var) {
        this.f297138d = j1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0034  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onTextChanged(java.lang.CharSequence r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            lb1.j1 r2 = r1.f297138d
            android.widget.Button r3 = r2.f297167g
            if (r3 != 0) goto L7
            goto L38
        L7:
            com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView r4 = r2.f297164d
            r5 = 1
            r0 = 0
            if (r4 == 0) goto L1b
            android.text.Editable r4 = r4.getText()
            if (r4 == 0) goto L1b
            int r4 = r4.length()
            if (r4 != 0) goto L1b
            r4 = r5
            goto L1c
        L1b:
            r4 = r0
        L1c:
            if (r4 != 0) goto L34
            com.tencent.mm.ui.base.MMFormInputView r2 = r2.f297165e
            if (r2 == 0) goto L30
            android.text.Editable r2 = r2.getText()
            if (r2 == 0) goto L30
            int r2 = r2.length()
            if (r2 != 0) goto L30
            r2 = r5
            goto L31
        L30:
            r2 = r0
        L31:
            if (r2 != 0) goto L34
            goto L35
        L34:
            r5 = r0
        L35:
            r3.setEnabled(r5)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lb1.g1.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }
}
