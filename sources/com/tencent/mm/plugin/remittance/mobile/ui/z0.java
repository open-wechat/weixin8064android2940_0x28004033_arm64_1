package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class z0 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f147442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147443e;

    public z0(MobileRemittanceUI mobileRemittanceUI, View.OnClickListener onClickListener) {
        this.f147443e = mobileRemittanceUI;
        this.f147442d = onClickListener;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66 && this.f147443e.f147322x.isShown()) {
            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "click enter", null);
            this.f147442d.onClick(null);
        }
        return true;
    }
}
