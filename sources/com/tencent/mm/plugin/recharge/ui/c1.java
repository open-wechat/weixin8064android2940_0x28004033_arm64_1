package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f145930d;

    public c1(RechargeUI rechargeUI) {
        this.f145930d = rechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf4.f fVarB = sf4.f.b();
        RechargeUI rechargeUI = this.f145930d;
        String str = rechargeUI.f145918u.f169789d;
        fVarB.getClass();
        if (!x8.K0(str)) {
            HashMap map = (HashMap) fVarB.f355721a;
            if (map.containsKey(str)) {
                MallNews mallNews = (MallNews) map.get(str);
                if ("1".equals(mallNews.f169801d)) {
                    mallNews.f169801d = "2";
                    fVarB.g();
                }
            }
        }
        rechargeUI.f145910m.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
