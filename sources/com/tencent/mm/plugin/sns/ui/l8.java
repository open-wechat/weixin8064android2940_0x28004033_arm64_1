package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class l8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View.OnClickListener f159718d;

    /* renamed from: e */
    public final /* synthetic */ ShowCommentImageView f159719e;

    public l8(ShowCommentImageView showCommentImageView, View.OnClickListener onClickListener) {
        this.f159719e = showCommentImageView;
        this.f159718d = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ShowCommentImageView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/ShowCommentImageView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bitmap bitmap = ShowCommentImageView.f156888e;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.ShowCommentImageView");
        this.f159719e.f156893d = true;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.ShowCommentImageView");
        this.f159718d.onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/ShowCommentImageView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ShowCommentImageView$1");
    }
}
