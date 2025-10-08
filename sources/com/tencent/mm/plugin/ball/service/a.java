package com.tencent.mm.plugin.ball.service;

import android.view.View;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zh1.w f87707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87708e;

    public a(zh1.w wVar, BallInfo ballInfo) {
        this.f87707d = wVar;
        this.f87708e = ballInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/service/FloatBallCustomViewFlatFactory$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        zh1.w wVar = this.f87707d;
        if (wVar != null) {
            wVar.a(this.f87708e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/service/FloatBallCustomViewFlatFactory$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
