package com.tencent.mm.plugin.remittance.mobile.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitResultUI f147399d;

    public q0(MobileRemitResultUI mobileRemitResultUI) {
        this.f147399d = mobileRemitResultUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MobileRemitResultUI mobileRemitResultUI = this.f147399d;
        int measuredWidth = mobileRemitResultUI.f147286h.getMeasuredWidth();
        String string = mobileRemitResultUI.getString(R.string.gxa, mobileRemitResultUI.f147301z);
        String string2 = mobileRemitResultUI.getString(R.string.gxb, mobileRemitResultUI.A);
        if (measuredWidth != 0) {
            float fMeasureText = mobileRemitResultUI.f147287i.getPaint().measureText(string);
            float fMeasureText2 = mobileRemitResultUI.f147288m.getPaint().measureText(string2);
            float f16 = measuredWidth;
            if (fMeasureText + fMeasureText2 > f16) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mobileRemitResultUI.f147287i.getLayoutParams();
                layoutParams.width = (int) (f16 - fMeasureText2);
                mobileRemitResultUI.f147287i.setLayoutParams(layoutParams);
            }
        }
        mobileRemitResultUI.f147287i.setText(string);
        mobileRemitResultUI.f147288m.setText(string2);
    }
}
