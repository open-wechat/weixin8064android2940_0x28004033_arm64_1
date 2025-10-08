package com.tencent.mm.ui.brandservice;

import com.tencent.mm.ui.q9;

/* loaded from: classes7.dex */
public class k implements q9 {

    /* renamed from: a */
    public final /* synthetic */ BrandServiceNotifyUI f186435a;

    public k(BrandServiceNotifyUI brandServiceNotifyUI) {
        this.f186435a = brandServiceNotifyUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        BrandServiceNotifyUI brandServiceNotifyUI = this.f186435a;
        if (brandServiceNotifyUI.f186408g.getCount() <= 0) {
            brandServiceNotifyUI.f186406e.setVisibility(0);
            brandServiceNotifyUI.f186407f.setVisibility(8);
        } else {
            brandServiceNotifyUI.f186406e.setVisibility(8);
            brandServiceNotifyUI.f186407f.setVisibility(0);
        }
    }
}
