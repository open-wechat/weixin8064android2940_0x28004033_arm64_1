package com.tencent.mm.plugin.scanner;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiCodeMaskView f149800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f149801e;

    public o0(MultiCodeMaskView multiCodeMaskView, ArrayList arrayList) {
        this.f149800d = multiCodeMaskView;
        this.f149801e = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/MultiCodeMaskView$setCancelView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MultiCodeMaskView multiCodeMaskView = this.f149800d;
        multiCodeMaskView.a();
        e0 mMultiCodeMaskViewListener = multiCodeMaskView.getMMultiCodeMaskViewListener();
        if (mMultiCodeMaskViewListener != null) {
            mMultiCodeMaskViewListener.b(this.f149801e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/MultiCodeMaskView$setCancelView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
