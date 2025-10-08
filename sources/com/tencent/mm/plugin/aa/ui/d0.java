package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class d0 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AAQueryListUI f68406a;

    public d0(AAQueryListUI aAQueryListUI) {
        this.f68406a = aAQueryListUI;
    }

    @Override // e65.e
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListUI", "getNexPage failed: %s", obj);
        AAQueryListUI aAQueryListUI = this.f68406a;
        Dialog dialog = aAQueryListUI.f68266n;
        if (dialog != null) {
            dialog.dismiss();
            aAQueryListUI.f68266n = null;
        }
        aAQueryListUI.f68267o = false;
        if (aAQueryListUI.f68264i.getFooterViewsCount() > 0) {
            aAQueryListUI.f68264i.removeFooterView(aAQueryListUI.f68269q);
        }
        if (obj instanceof String) {
            co.a.makeText(aAQueryListUI, obj.toString(), 1).show();
        } else {
            co.a.makeText(aAQueryListUI, R.string.frv, 1).show();
        }
    }
}
