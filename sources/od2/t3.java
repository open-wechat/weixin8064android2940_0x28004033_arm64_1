package od2;

import android.text.TextWatcher;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class t3 implements TextWatcher {

    /* renamed from: d */
    public final WeakReference f318576d;

    /* renamed from: e */
    public int f318577e;

    /* renamed from: f */
    public final /* synthetic */ z3 f318578f;

    public t3(z3 z3Var, WeakReference weakReference, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        this.f318578f = z3Var;
        this.f318576d = weakReference;
        this.f318577e = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0033  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r5) {
        /*
            r4 = this;
            od2.z3 r0 = r4.f318578f
            java.util.ArrayList r1 = r0.f318752e
            int r2 = r4.f318577e
            if (r5 == 0) goto L18
            java.lang.String r3 = r5.toString()
            if (r3 == 0) goto L18
            java.lang.CharSequence r3 = wk5.n0.q0(r3)
            java.lang.String r3 = r3.toString()
            if (r3 != 0) goto L1a
        L18:
            java.lang.String r3 = ""
        L1a:
            r1.set(r2, r3)
            r1 = 0
            if (r5 == 0) goto L33
            java.lang.String r5 = r5.toString()
            if (r5 == 0) goto L33
            int r5 = r5.length()
            r2 = 1
            if (r5 != 0) goto L2f
            r5 = r2
            goto L30
        L2f:
            r5 = r1
        L30:
            if (r5 != r2) goto L33
            goto L34
        L33:
            r2 = r1
        L34:
            r5 = 0
            java.lang.ref.WeakReference r3 = r4.f318576d
            if (r2 == 0) goto L4a
            if (r3 == 0) goto L41
            java.lang.Object r5 = r3.get()
            android.widget.ImageView r5 = (android.widget.ImageView) r5
        L41:
            if (r5 != 0) goto L44
            goto L58
        L44:
            r1 = 8
            r5.setVisibility(r1)
            goto L58
        L4a:
            if (r3 == 0) goto L52
            java.lang.Object r5 = r3.get()
            android.widget.ImageView r5 = (android.widget.ImageView) r5
        L52:
            if (r5 != 0) goto L55
            goto L58
        L55:
            r5.setVisibility(r1)
        L58:
            r0.v()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.t3.afterTextChanged(android.text.Editable):void");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
