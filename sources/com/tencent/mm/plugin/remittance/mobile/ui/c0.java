package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class c0 implements y45.v {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitNumberInputUI f147347d;

    public c0(MobileRemitNumberInputUI mobileRemitNumberInputUI) {
        this.f147347d = mobileRemitNumberInputUI;
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        MobileRemitNumberInputUI mobileRemitNumberInputUI = this.f147347d;
        mobileRemitNumberInputUI.f147280u = i16;
        if (!z16) {
            mobileRemitNumberInputUI.f147280u = 0;
        }
        mobileRemitNumberInputUI.M6(z16);
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "onInputPanelChange() isKeyboardShow:%s keyboardHeight:%s", Boolean.valueOf(z16), Integer.valueOf(i16));
    }
}
