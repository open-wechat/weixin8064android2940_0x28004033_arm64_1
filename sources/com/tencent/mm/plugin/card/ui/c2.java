package com.tencent.mm.plugin.card.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f89586d;

    /* renamed from: e */
    public final /* synthetic */ CardGiftVideoUI f89587e;

    public c2(CardGiftVideoUI cardGiftVideoUI, boolean z16) {
        this.f89587e = cardGiftVideoUI;
        this.f89586d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        CardGiftVideoUI cardGiftVideoUI = this.f89587e;
        Integer numValueOf = Integer.valueOf(cardGiftVideoUI.hashCode());
        boolean z16 = this.f89586d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftVideoUI", "%d switch video model isVideoPlay %b", numValueOf, Boolean.valueOf(z16));
        if (z16) {
            View view = (View) cardGiftVideoUI.f89474m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftVideoUI$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardGiftVideoUI$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            cardGiftVideoUI.f89476o.setVisibility(8);
            return;
        }
        View view2 = (View) cardGiftVideoUI.f89474m;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftVideoUI$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardGiftVideoUI$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        cardGiftVideoUI.f89476o.setVisibility(0);
    }
}
