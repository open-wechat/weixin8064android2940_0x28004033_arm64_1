package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f28785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f28786e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f28787f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f28788g;

    public s(t tVar, t8 t8Var, String str, int i16) {
        this.f28788g = tVar;
        this.f28785d = t8Var;
        this.f28786e = str;
        this.f28787f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5VarL0;
        t8 t8Var = this.f28785d;
        if (!t8Var.isRunning() || (p5VarL0 = t8Var.l0()) == null) {
            return;
        }
        pd.d dVarN = pd.d.N(p5VarL0.F);
        t tVar = this.f28788g;
        int i16 = this.f28787f;
        if (dVarN == null) {
            t8Var.a(i16, tVar.o("fail"));
            return;
        }
        WAGamePanelInputEditText attachedEditText = dVarN.getAttachedEditText();
        int maxLength = attachedEditText.getMaxLength();
        String strSubstring = this.f28786e;
        if (x8.K0(strSubstring)) {
            attachedEditText.setText("");
        } else {
            if (maxLength > 0) {
                if (strSubstring.length() > maxLength) {
                    strSubstring = strSubstring.substring(0, maxLength);
                }
                attachedEditText.setText(strSubstring);
            } else {
                attachedEditText.setText(strSubstring);
            }
            attachedEditText.setSelection(attachedEditText.getText().length());
        }
        t8Var.a(i16, tVar.o("ok"));
    }
}
