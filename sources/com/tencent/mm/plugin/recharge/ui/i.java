package com.tencent.mm.plugin.recharge.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ih3.a f145972d;

    /* renamed from: e */
    public final /* synthetic */ j f145973e;

    public i(j jVar, ih3.a aVar) {
        this.f145973e = jVar;
        this.f145972d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f145973e;
        MallEditText mallEditText = jVar.f145975a.f145982i;
        ih3.a aVar = this.f145972d;
        mallEditText.f145881u = aVar;
        if (x8.K0(aVar.f270050b)) {
            jVar.f145975a.f145982i.f145869f.setText("");
            jVar.f145975a.f145982i.f145869f.setVisibility(8);
        } else {
            MallEditText mallEditText2 = jVar.f145975a.f145982i;
            mallEditText2.f145869f.setText(mallEditText2.f145881u.f270050b);
            jVar.f145975a.f145982i.f145869f.setVisibility(0);
        }
        jVar.f145975a.f145982i.f145870g.dismissDropDown();
    }
}
