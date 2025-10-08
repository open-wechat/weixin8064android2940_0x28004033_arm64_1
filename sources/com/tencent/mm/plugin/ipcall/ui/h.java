package com.tencent.mm.plugin.ipcall.ui;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f134366d;

    public h(o oVar) {
        this.f134366d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strSubstring;
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/DialPadController$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f134366d;
        String string = oVar.f134476c.getText().toString();
        if (x8.K0(string)) {
            String string2 = oVar.f134475b.getText().toString();
            if (!x8.K0(string2)) {
                String strSubstring2 = string2.substring(0, string2.length() - 1);
                if (x8.K0(strSubstring2) || strSubstring2.equals("+")) {
                    oVar.f134475b.setText("+");
                    oVar.f134485l = "+";
                    oVar.f134491r = true;
                } else {
                    oVar.f134475b.setText(strSubstring2);
                    oVar.f134485l = strSubstring2;
                }
            }
        } else {
            int selectionStart = oVar.f134476c.getSelectionStart();
            if (!oVar.f134494u || selectionStart - 1 < 0) {
                strSubstring = string.substring(0, string.length() - 1);
            } else {
                Editable text = oVar.f134476c.getText();
                text.delete(i16, selectionStart);
                strSubstring = text.toString();
            }
            if (x8.K0(strSubstring)) {
                oVar.f134486m = "";
                oVar.e("", -1);
            } else {
                String strReplace = oVar.f134475b.getText().toString().replace("+", "");
                if (oVar.f134494u) {
                    oVar.f134486m = oVar.a(strReplace, strSubstring);
                    oVar.e(oVar.f134486m, (selectionStart - 1) + (oVar.f134486m.length() - strSubstring.length()));
                } else {
                    oVar.f134486m = oVar.a(strReplace, strSubstring);
                    oVar.e(oVar.f134486m, -1);
                }
                oVar.b();
            }
            oVar.f134487n = "";
            oVar.f134478e.setText("");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/DialPadController$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
