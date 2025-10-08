package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class no implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyWishFooter f138614d;

    public no(LuckyMoneyWishFooter luckyMoneyWishFooter) {
        this.f138614d = luckyMoneyWishFooter;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyWishFooter$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        LuckyMoneyWishFooter luckyMoneyWishFooter = this.f138614d;
        luckyMoneyWishFooter.f138031u = false;
        luckyMoneyWishFooter.f138028r.setVisibility(8);
        luckyMoneyWishFooter.f138028r.h();
        luckyMoneyWishFooter.f138025o.setImageResource(R.raw.icons_outlined_emoji);
        luckyMoneyWishFooter.getClass();
        luckyMoneyWishFooter.f138029s = 0;
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyWishFooter$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
