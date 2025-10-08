package uz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.b1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b1 f377117d;

    public c0(b1 b1Var) {
        this.f377117d = b1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b1 b1Var = this.f377117d;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$7");
        m2.j("MicroMsg.VideoTimeLineItem", "ProxySightClickListener onClick", null);
        try {
            if (b1Var.f159344h.f160244b.m() == 0 || b1Var.f159344h.f160244b.m() == 1) {
                b1Var.f159344h.f160248f.I.onClick(view);
            }
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
            b1Var.f159417u = true;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        } catch (Exception e16) {
            m2.e("MicroMsg.VideoTimeLineItem", "ProxySightClickListener onClick, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$7");
    }
}
