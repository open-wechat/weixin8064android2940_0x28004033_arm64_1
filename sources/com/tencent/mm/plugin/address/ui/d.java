package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;
import android.widget.Button;
import com.tencent.mm.R;
import nt0.n8;

/* loaded from: classes13.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddInvoiceUI f70159d;

    public d(AddInvoiceUI addInvoiceUI) {
        this.f70159d = addInvoiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ry2.b bVar;
        String str;
        AddInvoiceUI addInvoiceUI = this.f70159d;
        if (addInvoiceUI.f70011e == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14199, 3);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14199, 4);
        }
        Button button = addInvoiceUI.f70013g;
        if (button != null && button.isActivated() && addInvoiceUI.f70017n.getText().length() == 0) {
            addInvoiceUI.N6();
            return false;
        }
        Button button2 = addInvoiceUI.f70012f;
        if (button2 != null && button2.isActivated() && addInvoiceUI.f70018o.getText().length() == 0) {
            addInvoiceUI.N6();
            return false;
        }
        if (addInvoiceUI.f70011e != 0 && addInvoiceUI.f70018o.getText().length() == 0 && addInvoiceUI.f70017n.getText().length() == 0) {
            addInvoiceUI.N6();
            return false;
        }
        if (addInvoiceUI.f70019p.getText().length() > 100) {
            tw4.e1.F(addInvoiceUI, addInvoiceUI.getString(R.string.g2m), addInvoiceUI.getString(R.string.f46545yv), false, null);
            return false;
        }
        if (!addInvoiceUI.K6()) {
            Button button3 = addInvoiceUI.f70013g;
            if ((button3 != null && button3.isActivated()) || ((bVar = addInvoiceUI.f70024u) != null && (str = bVar.f350664e) != null && str.equals("0"))) {
                if (!addInvoiceUI.f70021r.b()) {
                    tw4.e1.F(addInvoiceUI, addInvoiceUI.getString(R.string.g2v), addInvoiceUI.getString(R.string.f46545yv), false, null);
                }
                if (!addInvoiceUI.f70023t.b()) {
                    tw4.e1.F(addInvoiceUI, addInvoiceUI.getString(R.string.g2j), addInvoiceUI.getString(R.string.f46545yv), false, null);
                }
            }
            return true;
        }
        if (addInvoiceUI.f70013g.isActivated()) {
            addInvoiceUI.f70025v.f350664e = "0";
        } else if (addInvoiceUI.f70012f.isActivated()) {
            addInvoiceUI.f70025v.f350664e = "1";
        }
        ry2.b bVar2 = addInvoiceUI.f70024u;
        if (bVar2 != null) {
            addInvoiceUI.f70025v.f350664e = bVar2.f350664e;
        }
        addInvoiceUI.f70025v.f350665f = addInvoiceUI.f70017n.getText();
        addInvoiceUI.f70025v.f350666g = addInvoiceUI.f70018o.getText();
        addInvoiceUI.f70025v.f350667h = addInvoiceUI.f70019p.getText();
        ry2.b bVar3 = addInvoiceUI.f70025v;
        bVar3.f350663d = addInvoiceUI.f70011e;
        bVar3.f350671o = addInvoiceUI.f70021r.getText();
        addInvoiceUI.f70025v.f350669m = addInvoiceUI.f70022s.getText();
        addInvoiceUI.f70025v.f350668i = addInvoiceUI.f70023t.getText();
        addInvoiceUI.f70025v.f350674r = addInvoiceUI.f70020q.getText();
        n8.e().g(new o01.r(addInvoiceUI.f70025v));
        n8.e().a(x31.d.CTRL_INDEX, addInvoiceUI);
        if (addInvoiceUI.f70011e != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddInvoiceUI", "modify save invoice " + addInvoiceUI.f70025v.toString(), null);
            addInvoiceUI.f70026w = tw4.e1.P(addInvoiceUI, "", "", true, true, null);
        } else {
            addInvoiceUI.f70026w = tw4.e1.P(addInvoiceUI, "", "", true, true, null);
        }
        return true;
    }
}
