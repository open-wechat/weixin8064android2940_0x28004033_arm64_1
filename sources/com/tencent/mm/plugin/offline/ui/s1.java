package com.tencent.mm.plugin.offline.ui;

import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class s1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f143915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143916e;

    public s1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, int i16) {
        this.f143916e = walletOfflineCoinPurseUI;
        this.f143915d = i16;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/offline/ui/WalletOfflineCoinPurseUI$23", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143916e;
        if (action == 0) {
            walletOfflineCoinPurseUI.f143702J.setBackgroundDrawable(walletOfflineCoinPurseUI.getContext().getResources().getDrawable(R.drawable.bac));
        } else if (motionEvent.getAction() == 1) {
            walletOfflineCoinPurseUI.f143702J.setBackgroundDrawable(walletOfflineCoinPurseUI.getContext().getResources().getDrawable(R.drawable.bad));
            ((GradientDrawable) walletOfflineCoinPurseUI.f143702J.getBackground()).setColor(this.f143915d);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/offline/ui/WalletOfflineCoinPurseUI$23", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
