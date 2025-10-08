package bu3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv3.u0;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes4.dex */
public class g extends au3.a {
    public g(AdClickActionInfo adClickActionInfo) {
        this.f9308a = adClickActionInfo;
    }

    @Override // au3.a
    public boolean c(View view, int i16, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick");
        if (adClickActionInfo == null || snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick");
            return false;
        }
        u0.a((SnsAdClick) dVar.a("snsAdClick", null), 42);
        Context context = view.getContext();
        f fVar = new f(context, snsInfo);
        SnsMethodCalculate.markStartTimeMs("show", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        fVar.f18107p = adClickActionInfo;
        if (fVar.f18100f == null) {
            SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.cqu, (ViewGroup) null);
            fVar.f18101g = viewInflate;
            View viewFindViewById = viewInflate.findViewById(R.id.bys);
            TextView textView = (TextView) fVar.f18101g.findViewById(R.id.nr4);
            fVar.f18102h = (ImageView) fVar.f18101g.findViewById(R.id.ph4);
            fVar.f18103i = (TextView) fVar.f18101g.findViewById(R.id.ph5);
            fVar.f18104m = (TextView) fVar.f18101g.findViewById(R.id.nri);
            fVar.f18105n = (TextView) fVar.f18101g.findViewById(R.id.nr8);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new b(fVar));
            }
            if (textView != null) {
                textView.setText(R.string.j6o);
                textView.setOnClickListener(new c(fVar));
            }
            SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
            i1 i1Var = new i1(context, true, 0);
            fVar.f18100f = i1Var;
            i1Var.r(fVar.f18101g, true);
            fVar.f18100f.e(true);
        }
        SnsMethodCalculate.markStartTimeMs("updateUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        TextView textView2 = fVar.f18103i;
        if (textView2 != null) {
            textView2.setText(adClickActionInfo.U);
        }
        TextView textView3 = fVar.f18104m;
        if (textView3 != null) {
            textView3.setText(adClickActionInfo.V);
        }
        TextView textView4 = fVar.f18105n;
        if (textView4 != null) {
            textView4.setText(adClickActionInfo.W);
        }
        bw3.c.a(R.id.n5u, adClickActionInfo.T, fVar.f18102h);
        SnsMethodCalculate.markEndTimeMs("updateUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        if (!fVar.f18100f.i()) {
            fVar.f18100f.u();
        }
        SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick");
        return true;
    }
}
