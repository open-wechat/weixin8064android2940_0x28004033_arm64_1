package com.tencent.mm.plugin.scanner;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiCodeMaskView f149394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f149395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageQBarDataBean f149396f;

    public g0(MultiCodeMaskView multiCodeMaskView, ArrayList arrayList, ImageQBarDataBean imageQBarDataBean) {
        this.f149394d = multiCodeMaskView;
        this.f149395e = arrayList;
        this.f149396f = imageQBarDataBean;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/MultiCodeMaskView$initData$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MultiCodeMaskView multiCodeMaskView = this.f149394d;
        e0 mMultiCodeMaskViewListener = multiCodeMaskView.getMMultiCodeMaskViewListener();
        if (mMultiCodeMaskViewListener != null) {
            mMultiCodeMaskViewListener.a(this.f149395e, this.f149396f, false);
        }
        multiCodeMaskView.a();
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/MultiCodeMaskView$initData$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
