package com.tencent.mm.plugin.card.ui;

import android.view.View;
import com.tencent.mm.ui.q9;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class l3 implements q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89687a;

    public l3(CardNewMsgUI cardNewMsgUI) {
        this.f89687a = cardNewMsgUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        int i16 = CardNewMsgUI.f89516o;
        CardNewMsgUI cardNewMsgUI = this.f89687a;
        cardNewMsgUI.K6();
        s3 s3Var = cardNewMsgUI.f89518f;
        if ((s3Var.f89780o >= s3Var.f89781p) && gm1.t0.Ba().x0() == 0) {
            View view = cardNewMsgUI.f89520h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$5", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$5", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
