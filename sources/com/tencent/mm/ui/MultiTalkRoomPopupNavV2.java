package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0014\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/ui/MultiTalkRoomPopupNavV2;", "Lcom/tencent/mm/ui/MultiTalkRoomPopupNav;", "", "getInitViewId", "color", "Loh5/f0;", "setNavBackgroundColor", "resource", "setNavBackgroundResource", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MultiTalkRoomPopupNavV2 extends MultiTalkRoomPopupNav {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTalkRoomPopupNavV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.MultiTalkRoomPopupNav
    public void a() throws Resources.NotFoundException {
        LinearLayout linearLayout;
        af afVar = this.f185426q;
        if ((afVar == null || (linearLayout = afVar.f185548a) == null || linearLayout.getVisibility() != 0) ? false : true) {
            findViewById(R.id.bzg).performClick();
            WeImageView weImageView = this.f185417e;
            if (weImageView != null) {
                weImageView.setRotation(90.0f);
            }
            WeImageView weImageView2 = this.f185417e;
            if (weImageView2 == null) {
                return;
            }
            weImageView2.setVisibility(0);
            return;
        }
        super.a();
        WeImageView weImageView3 = this.f185417e;
        if (weImageView3 != null) {
            weImageView3.setRotation(270.0f);
        }
        WeImageView weImageView4 = this.f185417e;
        if (weImageView4 == null) {
            return;
        }
        weImageView4.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MultiTalkRoomPopupNav
    public boolean f(int i16) {
        return true;
    }

    @Override // com.tencent.mm.ui.MultiTalkRoomPopupNav
    public int getInitViewId() {
        return R.layout.c3h;
    }

    @Override // com.tencent.mm.ui.MultiTalkRoomPopupNav
    public void j(LinearLayout linearLayout, long j16) {
        if (linearLayout == null) {
            return;
        }
        linearLayout.getLayoutParams().width = -2;
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = linearLayout.getMeasuredHeight();
        View view = this.f185418f;
        if (view != null) {
            view.setBackgroundResource(R.drawable.bcg);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.setInterpolator(new AccelerateDecelerateInterpolator());
        viewPropertyAnimatorAnimate.setDuration(j16);
        viewPropertyAnimatorAnimate.setUpdateListener(new cf(measuredHeight, linearLayout, 90.0f, 270.0f, this));
        viewPropertyAnimatorAnimate.start();
    }

    @Override // com.tencent.mm.ui.MultiTalkRoomPopupNav
    public void k(LinearLayout linearLayout, long j16) {
        if (linearLayout == null) {
            return;
        }
        int height = linearLayout.getHeight();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.setInterpolator(new AccelerateDecelerateInterpolator());
        viewPropertyAnimatorAnimate.setDuration(j16);
        viewPropertyAnimatorAnimate.setUpdateListener(new df(height, 0, linearLayout, 270.0f, 90.0f, this));
        viewPropertyAnimatorAnimate.setListener(new ef(linearLayout, this, viewPropertyAnimatorAnimate));
        viewPropertyAnimatorAnimate.start();
    }

    @Override // com.tencent.mm.ui.MultiTalkRoomPopupNav
    public void setNavBackgroundColor(int i16) {
    }

    @Override // com.tencent.mm.ui.MultiTalkRoomPopupNav
    public void setNavBackgroundResource(int i16) {
    }
}
