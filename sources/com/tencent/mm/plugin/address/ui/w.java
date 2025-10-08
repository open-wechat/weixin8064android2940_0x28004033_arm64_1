package com.tencent.mm.plugin.address.ui;

import android.text.TextUtils;
import com.tencent.mm.R;
import nt0.n8;

/* loaded from: classes13.dex */
public class w implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f70265b;

    public w(x xVar, int i16) {
        this.f70265b = xVar;
        this.f70264a = i16;
    }

    @Override // tw4.c1
    public void l(int i16) {
        ry2.b bVar;
        synchronized (this.f70265b.f70268d.f70061h) {
            bVar = this.f70264a < this.f70265b.f70268d.f70063m.size() ? (ry2.b) this.f70265b.f70268d.f70063m.get(this.f70264a) : null;
        }
        if (bVar == null) {
            return;
        }
        if (i16 == 0) {
            this.f70265b.f70268d.K6(bVar.f350663d);
            return;
        }
        if (i16 == 1) {
            o01.l lVar = new o01.l(bVar.f350663d);
            this.f70265b.f70268d.f70058e = null;
            n8.e().g(lVar);
            return;
        }
        if (i16 != 2) {
            return;
        }
        InvoiceListUI invoiceListUI = this.f70265b.f70268d;
        invoiceListUI.getClass();
        StringBuilder sb6 = new StringBuilder();
        String str = bVar.f350664e;
        if (str == null || !str.equals("0")) {
            String str2 = bVar.f350664e;
            if (str2 != null && str2.equals("1") && !TextUtils.isEmpty(bVar.f350666g)) {
                sb6.append(invoiceListUI.getString(R.string.f48173g35));
                sb6.append("\uff1a");
                sb6.append(bVar.f350666g);
                sb6.append(" \n");
            }
        } else {
            if (!TextUtils.isEmpty(bVar.f350665f)) {
                sb6.append(invoiceListUI.getString(R.string.f48173g35));
                sb6.append("\uff1a");
                sb6.append(bVar.f350665f);
                sb6.append(" \n");
            }
            if (!TextUtils.isEmpty(bVar.f350667h)) {
                sb6.append(invoiceListUI.getString(R.string.f48168g30));
                sb6.append("\uff1a");
                sb6.append(bVar.f350667h);
                sb6.append(" \n");
            }
            if (!TextUtils.isEmpty(bVar.f350674r)) {
                sb6.append(invoiceListUI.getString(R.string.g2n));
                sb6.append("\uff1a");
                sb6.append(bVar.f350674r);
                sb6.append(" \n");
            }
            if (!TextUtils.isEmpty(bVar.f350671o)) {
                sb6.append(invoiceListUI.getString(R.string.g2w));
                sb6.append("\uff1a");
                sb6.append(bVar.f350671o);
                sb6.append(" \n");
            }
            if (!TextUtils.isEmpty(bVar.f350669m)) {
                sb6.append(invoiceListUI.getString(R.string.g2g));
                sb6.append("\uff1a");
                sb6.append(bVar.f350669m);
                sb6.append(" \n");
            }
            if (!TextUtils.isEmpty(bVar.f350668i)) {
                sb6.append(invoiceListUI.getString(R.string.g2i));
                sb6.append("\uff1a");
                sb6.append(bVar.f350668i);
                sb6.append(" \n");
            }
        }
        try {
            com.tencent.mm.sdk.platformtools.b0.d(invoiceListUI.getContext(), null, sb6.toString(), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.InvoiceListUI", e16, "", new Object[0]);
        }
    }
}
