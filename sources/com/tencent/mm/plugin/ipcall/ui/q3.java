package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q3 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallRechargeUI f134514d;

    public q3(IPCallRechargeUI iPCallRechargeUI) {
        this.f134514d = iPCallRechargeUI;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallRechargeUI$4", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallRechargeUI iPCallRechargeUI = this.f134514d;
        ((TextView) view).setHighlightColor(iPCallRechargeUI.getResources().getColor(R.color.a9e));
        Intent intent = new Intent();
        String strSubstring = iPCallRechargeUI.getString(R.string.g4g) + "&usedcc=";
        com.tencent.mm.plugin.ipcall.model.j jVarA = com.tencent.mm.plugin.ipcall.model.j.a();
        if (!jVarA.f134003c) {
            jVarA.b(false);
        }
        ArrayList arrayList2 = jVarA.f134001a;
        if (arrayList2.size() > 0) {
            int size = arrayList2.size();
            if (size > 5) {
                size = 5;
            }
            for (int i16 = 0; i16 < size; i16++) {
                String strG = cz2.c.g(((Integer) arrayList2.get(i16)).toString());
                if (!x8.K0(strG)) {
                    strSubstring = strSubstring + strG + "|";
                }
            }
            if (strSubstring.endsWith("|")) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
        } else {
            strSubstring = strSubstring + cz2.c.g(cz2.f.f());
        }
        intent.putExtra("rawUrl", strSubstring);
        intent.putExtra("showShare", false);
        oq4.l.j(iPCallRechargeUI, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallRechargeUI$4", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f134514d.getResources().getColor(R.color.f36137vo));
        textPaint.setUnderlineText(false);
    }
}
