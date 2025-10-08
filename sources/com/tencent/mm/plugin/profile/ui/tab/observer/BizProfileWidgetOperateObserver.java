package com.tencent.mm.plugin.profile.ui.tab.observer;

import cg3.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.r;
import tw4.e1;
import vj.n;
import vj.o;

/* loaded from: classes13.dex */
public class BizProfileWidgetOperateObserver extends BaseBizProfileOperateObserver {

    /* renamed from: e */
    public boolean f145304e = true;

    /* renamed from: f */
    public final ContactInfoUI f145305f;

    public BizProfileWidgetOperateObserver(ContactInfoUI contactInfoUI) {
        this.f145305f = contactInfoUI;
    }

    @Override // com.tencent.mm.plugin.profile.ui.tab.observer.BaseBizProfileOperateObserver, lg3.a
    public boolean R(r rVar, d3 d3Var, boolean z16, int i16) throws Throwable {
        if (this.f145304e) {
            this.f145304e = false;
            z.a(d3Var.h1());
            o oVarB = bu0.z.b(d3Var.h1());
            this.f145303d = null;
            if (oVarB != null) {
                oVarB.K0(false);
            }
            if (oVarB != null) {
                oVarB.E0();
                n nVarK0 = oVarB.K0(false);
                this.f145303d = nVarK0;
                nVarK0.l();
                if (this.f145303d.k() != null && this.f145303d.k().length() > 0) {
                    this.f145303d.k();
                }
            }
            ContactInfoUI contactInfoUI = this.f145305f;
            String stringExtra = contactInfoUI.getIntent().getStringExtra("Contact_BIZ_PopupInfoMsg");
            if (!x8.K0(stringExtra)) {
                contactInfoUI.getIntent().putExtra("Contact_BIZ_PopupInfoMsg", "");
                e1.x(contactInfoUI, stringExtra, "", contactInfoUI.getString(R.string.x1), null);
            }
        }
        return false;
    }
}
