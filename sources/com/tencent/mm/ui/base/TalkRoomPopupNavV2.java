package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw4.j9;
import tw4.k9;
import tw4.l9;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/ui/base/TalkRoomPopupNavV2;", "Lcom/tencent/mm/ui/base/TalkRoomPopupNav;", "", "getInitViewLayout", "", "rotation", "Loh5/f0;", "setArrowRotation", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TalkRoomPopupNavV2 extends TalkRoomPopupNav {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TalkRoomPopupNavV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.base.TalkRoomPopupNav
    public void f(long j16) {
        this.f186094g.getLayoutParams().width = -2;
        this.f186094g.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = this.f186094g.getMeasuredHeight();
        LinearLayout linearLayout = this.f186093f;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(R.drawable.bcg);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.setInterpolator(new AccelerateDecelerateInterpolator());
        viewPropertyAnimatorAnimate.setDuration(j16);
        viewPropertyAnimatorAnimate.setUpdateListener(new j9(measuredHeight, this, 90.0f, 270.0f));
        viewPropertyAnimatorAnimate.start();
    }

    @Override // com.tencent.mm.ui.base.TalkRoomPopupNav
    public void g(long j16) {
        int height = this.f186094g.getHeight();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.setInterpolator(new AccelerateDecelerateInterpolator());
        viewPropertyAnimatorAnimate.setDuration(j16);
        viewPropertyAnimatorAnimate.setUpdateListener(new k9(height, 0, this, 270.0f, 90.0f));
        viewPropertyAnimatorAnimate.setListener(new l9(this, viewPropertyAnimatorAnimate));
        viewPropertyAnimatorAnimate.start();
    }

    @Override // com.tencent.mm.ui.base.TalkRoomPopupNav
    public int getInitViewLayout() {
        return R.layout.cxr;
    }

    @Override // com.tencent.mm.ui.base.TalkRoomPopupNav
    public void h() {
    }

    public final void setArrowRotation(float f16) {
        WeImageView weImageView = this.f186104t;
        if (weImageView == null) {
            return;
        }
        weImageView.setRotation(f16);
    }
}
