package com.tencent.mm.ui.brandservice;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.storage.p3;

/* loaded from: classes7.dex */
public class c implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceNotifyUI f186426d;

    public c(BrandServiceNotifyUI brandServiceNotifyUI) {
        this.f186426d = brandServiceNotifyUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        BrandServiceNotifyUI brandServiceNotifyUI = this.f186426d;
        brandServiceNotifyUI.f186409h = (p3) brandServiceNotifyUI.f186408g.getItem(i16);
        brandServiceNotifyUI.f186414p = brandServiceNotifyUI.f186409h.l1();
        BrandServiceNotifyUI brandServiceNotifyUI2 = this.f186426d;
        brandServiceNotifyUI2.f186410i.g(view, i16, j16, brandServiceNotifyUI2, brandServiceNotifyUI2.f186421w, brandServiceNotifyUI2.f186416r, brandServiceNotifyUI2.f186417s);
        return true;
    }
}
