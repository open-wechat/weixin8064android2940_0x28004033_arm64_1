package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class uk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ wk f138893d;

    public uk(wk wkVar) {
        this.f138893d = wkVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zC = com.tencent.mm.ui.oj.C();
        wk wkVar = this.f138893d;
        if (zC) {
            wkVar.f138995d.f138073s.setBackgroundResource(R.drawable.amo);
        } else {
            wkVar.f138995d.f138073s.setBackgroundResource(R.drawable.amm);
        }
        wkVar.f138995d.f138073s.setEnabled(true);
        wkVar.f138995d.itemView.setSelected(true);
    }
}
