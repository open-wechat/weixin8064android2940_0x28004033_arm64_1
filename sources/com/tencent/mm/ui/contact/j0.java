package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;

/* loaded from: classes7.dex */
public class j0 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ View f194028d;

    /* renamed from: e */
    public final /* synthetic */ k0 f194029e;

    public j0(k0 k0Var, View view) {
        this.f194029e = k0Var;
        this.f194028d = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            BizContactEntranceView bizContactEntranceView = this.f194029e.f194048d;
            int i16 = BizContactEntranceView.f193390n;
            bizContactEntranceView.getClass();
            Intent intent = new Intent();
            intent.putExtra("intent_service_type", bizContactEntranceView.f193397m);
            oq4.l.j(this.f194028d.getContext(), "brandservice", ".ui.BrandServiceIndexUI", intent, null);
        }
        return null;
    }
}
