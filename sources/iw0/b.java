package iw0;

import android.text.TextWatcher;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;

/* loaded from: classes3.dex */
public final class b implements TextWatcher {

    /* renamed from: d */
    public String f273139d = "";

    /* renamed from: e */
    public final /* synthetic */ i f273140e;

    public b(i iVar) {
        this.f273140e = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0041  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L8
            java.lang.String r9 = r9.toString()
            if (r9 != 0) goto La
        L8:
            java.lang.String r9 = ""
        La:
            java.lang.String r0 = r8.f273139d
            int r0 = r0.length()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L16
            r0 = r1
            goto L17
        L16:
            r0 = r2
        L17:
            if (r0 == 0) goto L26
            int r0 = r9.length()
            if (r0 <= 0) goto L21
            r0 = r1
            goto L22
        L21:
            r0 = r2
        L22:
            if (r0 == 0) goto L26
            r0 = r1
            goto L27
        L26:
            r0 = r2
        L27:
            java.lang.String r3 = r8.f273139d
            int r3 = r3.length()
            if (r3 <= 0) goto L31
            r3 = r1
            goto L32
        L31:
            r3 = r2
        L32:
            if (r3 == 0) goto L41
            int r3 = r9.length()
            if (r3 != 0) goto L3c
            r3 = r1
            goto L3d
        L3c:
            r3 = r2
        L3d:
            if (r3 == 0) goto L41
            r3 = r1
            goto L42
        L41:
            r3 = r2
        L42:
            iw0.i r4 = r8.f273140e
            com.tencent.mm.pluginsdk.ui.SpeechInputLayout r5 = r4.f273156c
            if (r5 == 0) goto L4b
            boolean r6 = r5.isShowKeyboard
            goto L4c
        L4b:
            r6 = r2
        L4c:
            boolean r7 = r4.f273169p
            if (r7 != 0) goto L57
            if (r0 == 0) goto L57
            if (r5 == 0) goto L57
            r5.d(r2)
        L57:
            if (r3 == 0) goto L67
            r4.f273169p = r2
            jw0.j r0 = jw0.j.f284401a
            java.util.ArrayList r0 = jw0.j.f284402b
            r0.clear()
            java.util.ArrayList r0 = jw0.j.f284403c
            r0.clear()
        L67:
            if (r3 == 0) goto L72
            if (r6 == 0) goto L72
            com.tencent.mm.pluginsdk.ui.SpeechInputLayout r0 = r4.f273156c
            if (r0 == 0) goto L72
            r0.d(r1)
        L72:
            int r9 = r9.length()
            if (r9 != 0) goto L79
            goto L7a
        L79:
            r1 = r2
        L7a:
            if (r1 == 0) goto L85
            if (r6 != 0) goto L85
            com.tencent.mm.pluginsdk.ui.SpeechInputLayout r9 = r4.f273156c
            if (r9 == 0) goto L85
            r9.d(r2)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iw0.b.afterTextChanged(android.text.Editable):void");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        String string;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        this.f273139d = string;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        i iVar = this.f273140e;
        SpeechInputLayout speechInputLayout = iVar.f273156c;
        if ((speechInputLayout != null ? speechInputLayout.getCurV2TStatus() : 0) < 2) {
            iVar.a();
        }
    }
}
