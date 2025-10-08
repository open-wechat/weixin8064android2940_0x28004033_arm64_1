package com.tencent.mm.plugin.remittance.mobile.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147423d;

    public v1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147423d = mobileRemittanceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MobileRemittanceUI mobileRemittanceUI = this.f147423d;
        int measuredWidth = mobileRemittanceUI.f147324y.getMeasuredWidth();
        String string = mobileRemittanceUI.getString(R.string.gx5, mobileRemittanceUI.f147307g);
        String string2 = mobileRemittanceUI.getString(R.string.gxe, mobileRemittanceUI.f147308h);
        if (measuredWidth != 0) {
            float fMeasureText = mobileRemittanceUI.f147326z.getPaint().measureText(string);
            float fMeasureText2 = mobileRemittanceUI.A.getPaint().measureText(string2) + is4.a.b(mobileRemittanceUI, 17);
            float f16 = measuredWidth;
            if (fMeasureText + fMeasureText2 > f16) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mobileRemittanceUI.f147326z.getLayoutParams();
                layoutParams.width = (int) (f16 - fMeasureText2);
                mobileRemittanceUI.f147326z.setLayoutParams(layoutParams);
            }
        }
        mobileRemittanceUI.f147326z.setText(string);
        mobileRemittanceUI.A.setText(string2);
    }
}
