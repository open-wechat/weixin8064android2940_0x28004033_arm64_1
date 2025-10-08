package com.tencent.mm.plugin.remittance.mobile.ui;

import android.widget.LinearLayout;
import wq4.xm3;

/* loaded from: classes10.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f147404d;

    /* renamed from: e */
    public final /* synthetic */ xm3 f147405e;

    /* renamed from: f */
    public final /* synthetic */ v f147406f;

    public s(v vVar, y yVar, xm3 xm3Var) {
        this.f147406f = vVar;
        this.f147404d = yVar;
        this.f147405e = xm3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y yVar = this.f147404d;
        int measuredWidth = yVar.f147434e.getMeasuredWidth();
        xm3 xm3Var = this.f147405e;
        if (measuredWidth != 0) {
            float fMeasureText = yVar.f147435f.getPaint().measureText(xm3Var.f414471e);
            float fMeasureText2 = yVar.f147436g.getPaint().measureText(xm3Var.f414472f);
            float fB = is4.a.b(this.f147406f.f147416e, 14);
            float f16 = measuredWidth;
            if (fMeasureText + fMeasureText2 + fB > f16) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) yVar.f147435f.getLayoutParams();
                layoutParams.width = (int) ((f16 - fMeasureText2) - fB);
                yVar.f147435f.setLayoutParams(layoutParams);
            }
        }
        yVar.f147435f.setText(xm3Var.f414471e);
        yVar.f147436g.setText(xm3Var.f414472f);
    }
}
