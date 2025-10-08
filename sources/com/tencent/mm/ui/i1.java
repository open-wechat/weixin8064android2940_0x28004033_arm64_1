package com.tencent.mm.ui;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class i1 implements View.OnKeyListener {
    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        int selectionStart;
        String strSubstring;
        int iLastIndexOf;
        int selectionStart2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/AtSomeOneHelper$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (keyEvent.getKeyCode() == 67) {
            if (keyEvent.getAction() == 0) {
                EditText editText = k1.f195847a;
                if (((editText != null && (selectionStart2 = editText.getSelectionStart()) > 0) ? k1.f195847a.getText().toString().charAt(selectionStart2 - 1) : 'x') == '\u2005') {
                    k1.f195851e = true;
                } else {
                    k1.f195851e = false;
                }
            }
            if (keyEvent.getAction() == 1 && k1.f195851e) {
                k1.f195851e = false;
                EditText editText2 = k1.f195847a;
                if (editText2 != null && (iLastIndexOf = (strSubstring = k1.f195847a.getText().toString().substring(0, (selectionStart = editText2.getSelectionStart()))).lastIndexOf(64)) < strSubstring.length() && iLastIndexOf >= 0) {
                    k1.f195847a.setText(strSubstring.substring(0, iLastIndexOf) + k1.f195847a.getText().toString().substring(selectionStart));
                    k1.f195847a.setSelection(iLastIndexOf);
                    int i17 = 0;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strSubstring)) {
                        int i18 = -1;
                        while (true) {
                            int iIndexOf = strSubstring.indexOf(8197, i18);
                            if (iIndexOf == -1) {
                                break;
                            }
                            i18 = iIndexOf + 1;
                            i17++;
                        }
                        i17++;
                    }
                    String strSubstring2 = strSubstring.substring(iLastIndexOf + 1, selectionStart);
                    LinkedHashMap linkedHashMap = k1.f195850d;
                    if (linkedHashMap != null && linkedHashMap.size() >= i17) {
                        Iterator it = linkedHashMap.entrySet().iterator();
                        int i19 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            if (i19 != i17 - 1) {
                                i19++;
                            } else if (((String) entry.getKey()).equals(strSubstring2)) {
                                it.remove();
                            }
                        }
                    }
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/AtSomeOneHelper$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
