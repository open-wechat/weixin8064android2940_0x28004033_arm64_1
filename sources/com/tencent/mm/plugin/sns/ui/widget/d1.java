package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f161255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAvatarImageView f161256e;

    public d1(SnsAvatarImageView snsAvatarImageView, int[] iArr) {
        this.f161256e = snsAvatarImageView;
        this.f161255d = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView$1");
        int[] iArr = new int[2];
        SnsAvatarImageView snsAvatarImageView = this.f161256e;
        View contentView = snsAvatarImageView.f161003q.getContentView();
        contentView.getLocationOnScreen(iArr);
        View viewFindViewById = contentView.findViewById(R.id.qqi);
        viewFindViewById.measure(0, 0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.leftMargin = ((this.f161255d[0] + (snsAvatarImageView.getWidth() / 2)) - iArr[0]) - (viewFindViewById.getMeasuredWidth() / 2);
        viewFindViewById.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView$1");
    }
}
