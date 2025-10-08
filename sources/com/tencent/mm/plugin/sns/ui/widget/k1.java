package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class k1 extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f161314g = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f161315d;

    /* renamed from: e, reason: collision with root package name */
    public final int f161316e;

    /* renamed from: f, reason: collision with root package name */
    public final int f161317f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(Context context, int i16, int i17, int i18) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f161315d = i16;
        this.f161316e = i17;
        this.f161317f = i18;
        WeImageView weImageView = new WeImageView(context);
        weImageView.setIconColor(is4.a.d(getContext(), R.color.FG_3));
        if (i16 == 1) {
            setBackgroundColor(is4.a.d(context, R.color.BW_0_Alpha_0_0_3));
            weImageView.setImageResource(R.raw.smile_filled);
        } else if (i16 == 2) {
            setBackgroundResource(R.drawable.d3m);
            weImageView.setImageResource(R.raw.picture_filled);
        }
        int iMin = Math.min(Math.min(is4.a.h(context, R.dimen.f36506cn), i17), Math.min(is4.a.h(context, R.dimen.f36506cn), i18));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin, iMin);
        layoutParams.gravity = 17;
        addView(weImageView, layoutParams);
    }

    public final int getH() {
        SnsMethodCalculate.markStartTimeMs("getH", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentDefaultThumbView");
        SnsMethodCalculate.markEndTimeMs("getH", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentDefaultThumbView");
        return this.f161317f;
    }

    public final int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentDefaultThumbView");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentDefaultThumbView");
        return this.f161315d;
    }

    public final int getW() {
        SnsMethodCalculate.markStartTimeMs("getW", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentDefaultThumbView");
        SnsMethodCalculate.markEndTimeMs("getW", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentDefaultThumbView");
        return this.f161316e;
    }
}
