package op1;

import android.R;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ qp1.l f321324d;

    /* renamed from: e */
    public final /* synthetic */ s f321325e;

    public r(s sVar, qp1.l lVar) {
        this.f321325e = sVar;
        this.f321324d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f321325e;
        WXRTEditText wXRTEditText = sVar.f321326e;
        qp1.l lVar = this.f321324d;
        wXRTEditText.setRichTextEditing(lVar.f338724s);
        sVar.f321326e.v();
        WXRTEditText wXRTEditText2 = sVar.f321326e;
        synchronized (wXRTEditText2) {
            wXRTEditText2.f91181v = true;
        }
        WXRTEditText wXRTEditText3 = sVar.f321326e;
        synchronized (wXRTEditText3) {
            wXRTEditText3.f91181v = false;
        }
        sVar.f321326e.A();
        if (lVar.f338698b) {
            int i16 = lVar.f338699c;
            if (i16 == -1 || i16 >= sVar.f321326e.getText().toString().length()) {
                WXRTEditText wXRTEditText4 = sVar.f321326e;
                wXRTEditText4.setSelection(wXRTEditText4.getText().toString().length());
            } else {
                sVar.f321326e.setSelection(lVar.f338699c);
            }
            sVar.f321326e.requestFocus();
            x3.i(new q(this), 500L);
        } else if (sVar.f321326e.hasFocus()) {
            sVar.f321326e.clearFocus();
        }
        if (lVar.f338705i) {
            lVar.f338705i = false;
            WXRTEditText wXRTEditText5 = sVar.f321326e;
            wXRTEditText5.E = true;
            wXRTEditText5.onTextContextMenuItem(R.id.paste);
        }
    }
}
