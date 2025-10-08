package lb1;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes8.dex */
public final class h1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ j1 f297142d;

    public h1(j1 j1Var) {
        this.f297142d = j1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0039  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onTextChanged(java.lang.CharSequence r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            java.lang.String r3 = "s"
            kotlin.jvm.internal.o.g(r2, r3)
            lb1.j1 r2 = r1.f297142d
            android.widget.Button r3 = r2.f297167g
            if (r3 != 0) goto Lc
            goto L3d
        Lc:
            com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView r4 = r2.f297164d
            r5 = 1
            r0 = 0
            if (r4 == 0) goto L20
            android.text.Editable r4 = r4.getText()
            if (r4 == 0) goto L20
            int r4 = r4.length()
            if (r4 != 0) goto L20
            r4 = r5
            goto L21
        L20:
            r4 = r0
        L21:
            if (r4 != 0) goto L39
            com.tencent.mm.ui.base.MMFormInputView r2 = r2.f297165e
            if (r2 == 0) goto L35
            android.text.Editable r2 = r2.getText()
            if (r2 == 0) goto L35
            int r2 = r2.length()
            if (r2 != 0) goto L35
            r2 = r5
            goto L36
        L35:
            r2 = r0
        L36:
            if (r2 != 0) goto L39
            goto L3a
        L39:
            r5 = r0
        L3a:
            r3.setEnabled(r5)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lb1.h1.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }
}
