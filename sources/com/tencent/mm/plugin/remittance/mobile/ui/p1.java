package com.tencent.mm.plugin.remittance.mobile.ui;

import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import wq4.l90;

/* loaded from: classes7.dex */
public class p1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(MobileRemittanceUI mobileRemittanceUI) {
        super(false);
        this.f147396d = mobileRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ViewGroup viewGroup = null;
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "DelayOption View show bottomView", null);
        MobileRemittanceUI mobileRemittanceUI = this.f147396d;
        mobileRemittanceUI.showCircleStWcKb();
        mobileRemittanceUI.T = mobileRemittanceUI.U;
        o3 o3Var = new o3(mobileRemittanceUI.getContext(), 1, 3);
        o3Var.m(mobileRemittanceUI.getContext().getString(R.string.gx6), mobileRemittanceUI.getContext().getString(R.string.gx9));
        View viewInflate = View.inflate(mobileRemittanceUI.getContext(), R.layout.f45323c22, null);
        oj.o0(((TextView) viewInflate.findViewById(R.id.obc)).getPaint(), 0.8f);
        View viewInflate2 = View.inflate(mobileRemittanceUI.getContext(), R.layout.f45322c21, null);
        LinearLayout linearLayout = (LinearLayout) viewInflate2.findViewById(R.id.cgi);
        m1 m1Var = new m1(mobileRemittanceUI, o3Var);
        n1 n1Var = new n1(mobileRemittanceUI, o3Var);
        o3Var.D = m1Var;
        o3Var.E = n1Var;
        ArrayList arrayList = new ArrayList();
        o1 o1Var = new o1(mobileRemittanceUI, arrayList);
        int i16 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) mobileRemittanceUI.f147312o;
            if (i16 >= arrayList2.size()) {
                o3Var.r(viewInflate);
                o3Var.j(viewInflate2);
                o3Var.A();
                mobileRemittanceUI.N6(7);
                return;
            }
            l90 l90Var = (l90) arrayList2.get(i16);
            View viewInflate3 = mobileRemittanceUI.getLayoutInflater().inflate(R.layout.f45324c23, viewGroup);
            TextView textView = (TextView) viewInflate3.findViewById(R.id.jnd);
            textView.setText(l90Var.f403858d);
            ImageView imageView = (ImageView) viewInflate3.findViewById(R.id.jnc);
            imageView.getDrawable().setColorFilter(mobileRemittanceUI.getResources().getColor(R.color.f35342m), PorterDuff.Mode.SRC_ATOP);
            if (mobileRemittanceUI.U == i16) {
                imageView.setVisibility(0);
                textView.setContentDescription(mobileRemittanceUI.getString(R.string.hhu) + l90Var.f403858d);
            } else {
                imageView.setVisibility(8);
            }
            imageView.setTag(Integer.valueOf(i16));
            viewInflate3.setTag(imageView);
            viewInflate3.setOnClickListener(o1Var);
            linearLayout.addView(viewInflate3);
            arrayList.add(viewInflate3);
            i16++;
            viewGroup = null;
        }
    }
}
