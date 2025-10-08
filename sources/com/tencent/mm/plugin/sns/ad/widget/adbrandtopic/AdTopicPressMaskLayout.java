package com.tencent.mm.plugin.sns.ad.widget.adbrandtopic;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdTopicPressMaskLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class AdTopicPressMaskLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f153505d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f153506e;

    /* renamed from: f, reason: collision with root package name */
    public final PorterDuffColorFilter f153507f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTopicPressMaskLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // android.view.View
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdTopicPressMaskLayout");
        super.onFinishInflate();
        this.f153505d = (ImageView) findViewById(R.id.u1o);
        this.f153506e = (ImageView) findViewById(R.id.f40149sh1);
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdTopicPressMaskLayout");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdTopicPressMaskLayout");
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        boolean z16 = true;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            ImageView imageView = this.f153505d;
            if (imageView != null) {
                imageView.setPressed(true);
            }
            ImageView imageView2 = this.f153506e;
            if (imageView2 != null) {
                imageView2.setColorFilter(this.f153507f);
            }
        } else {
            if ((numValueOf == null || numValueOf.intValue() != 3) && (numValueOf == null || numValueOf.intValue() != 1)) {
                z16 = false;
            }
            if (z16) {
                ImageView imageView3 = this.f153505d;
                if (imageView3 != null) {
                    imageView3.setPressed(false);
                }
                ImageView imageView4 = this.f153506e;
                if (imageView4 != null) {
                    imageView4.clearColorFilter();
                }
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdTopicPressMaskLayout");
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdTopicPressMaskLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f153507f = new PorterDuffColorFilter(a.d(a3.f181960a, R.color.agr), PorterDuff.Mode.SRC_ATOP);
    }
}
