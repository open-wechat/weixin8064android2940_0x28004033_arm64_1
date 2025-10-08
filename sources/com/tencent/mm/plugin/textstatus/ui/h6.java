package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class h6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomStatusView f164040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164041e;

    public h6(CustomStatusView customStatusView, TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164040d = customStatusView;
        this.f164041e = textStatusDoWhatActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f164040d.isExpand;
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164041e;
        if (z16) {
            TextStatusDoWhatActivityV2.M6(textStatusDoWhatActivityV2);
            textStatusDoWhatActivityV2.R++;
        } else {
            l5 l5Var = TextStatusDoWhatActivityV2.f163595w1;
            textStatusDoWhatActivityV2.S6().f();
            textStatusDoWhatActivityV2.Q++;
        }
        textStatusDoWhatActivityV2.U6().f309176h.f226108a++;
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
