package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class g implements b {

    /* renamed from: a */
    public final /* synthetic */ o f134355a;

    public g(o oVar) {
        this.f134355a = oVar;
    }

    @Override // com.tencent.mm.plugin.ipcall.ui.b
    public void a(String str) {
        o oVar = this.f134355a;
        oVar.f134486m = oVar.f134476c.getText().toString();
        if (oVar.f134491r) {
            oVar.f134485l += ((Object) str);
            oVar.f134475b.setText(oVar.f134485l);
            if (cz2.c.l(oVar.f134485l.replace("+", "")) || oVar.f134485l.replace("+", "").length() >= 4) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12061, 0, 0, 0, 0, 1, 0);
                oVar.f134491r = false;
                oVar.f134484k = cz2.c.f(oVar.f134485l.replace("+", ""));
                oVar.f134486m = oVar.a(oVar.f134485l.replace("+", ""), oVar.f134486m);
                oVar.e(oVar.f134486m, -1);
                return;
            }
            return;
        }
        String strReplace = oVar.f134475b.getText().toString().replace("+", "");
        if (oVar.f134494u) {
            StringBuffer stringBuffer = new StringBuffer(oVar.f134486m);
            stringBuffer.insert(oVar.f134476c.getSelectionStart(), str);
            oVar.f134486m = stringBuffer.toString();
        } else {
            oVar.f134486m += ((Object) str);
        }
        if (oVar.f134486m.equals("00")) {
            oVar.f134475b.setText("+");
            oVar.f134491r = true;
            oVar.f134485l = "+";
            oVar.f134486m = "";
        }
        if (cz2.c.l(oVar.f134485l.replace("+", "") + oVar.f134486m)) {
            oVar.f134475b.setText("+" + oVar.f134485l.replace("+", "") + oVar.f134486m);
            oVar.f134484k = cz2.c.f(oVar.f134485l.replace("+", ""));
            oVar.f134491r = false;
            oVar.f134485l = oVar.f134485l.replace("+", "") + oVar.f134486m;
            oVar.f134486m = "";
        }
        String str2 = oVar.f134486m;
        oVar.f134486m = oVar.a(strReplace, str2);
        if (!oVar.f134494u) {
            oVar.e(oVar.f134486m, -1);
        } else if (str2.length() < oVar.f134486m.length()) {
            oVar.e(oVar.f134486m, oVar.f134476c.getSelectionEnd() + 2);
        } else if (str2.length() == oVar.f134486m.length()) {
            oVar.e(oVar.f134486m, oVar.f134476c.getSelectionEnd() + 1);
        } else if (str2.length() > oVar.f134486m.length()) {
            oVar.e(oVar.f134486m, (oVar.f134476c.getSelectionEnd() + 1) - (str2.length() - oVar.f134486m.length()));
        }
        oVar.f134490q = System.currentTimeMillis();
        if (oVar.f134486m.length() > 3) {
            if (x8.K0(oVar.f134485l + oVar.f134486m)) {
                return;
            }
            oVar.b();
        }
    }

    @Override // com.tencent.mm.plugin.ipcall.ui.b
    public void b(String str) {
        if (str.equals("0")) {
            o oVar = this.f134355a;
            oVar.f134475b.setText("+");
            oVar.f134491r = true;
            oVar.f134485l = "+";
        }
    }
}
