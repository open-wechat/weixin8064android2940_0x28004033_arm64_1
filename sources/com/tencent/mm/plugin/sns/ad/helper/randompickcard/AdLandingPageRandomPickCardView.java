package com.tencent.mm.plugin.sns.ad.helper.randompickcard;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv3.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import er3.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rr3.c0;
import rr3.q;
import rr3.s;
import rr3.u;
import wk5.i0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\f\u0010\u0010J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/helper/randompickcard/AdLandingPageRandomPickCardView;", "Lcom/tencent/mm/plugin/sns/ad/helper/randompickcard/RandomPickCardView;", "", "getSelectCardId", "getSelectCardTitle", "cardId", "Loh5/f0;", "setSelectWithAnim", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AdLandingPageRandomPickCardView extends RandomPickCardView {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f152955v = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f152956q;

    /* renamed from: r, reason: collision with root package name */
    public Animator f152957r;

    /* renamed from: s, reason: collision with root package name */
    public Animator f152958s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f152959t;

    /* renamed from: u, reason: collision with root package name */
    public Animator f152960u;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdLandingPageRandomPickCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView
    public void b() {
        SnsMethodCalculate.markStartTimeMs("cancelLastAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        m2.j(getTAG(), "cancelLastAnim", null);
        Animator animator = this.f152957r;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f152958s;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.f152959t;
        if (animator3 != null) {
            animator3.cancel();
        }
        Animator animator4 = this.f152960u;
        if (animator4 != null) {
            animator4.cancel();
        }
        List<c0> mItemViewList = getMItemViewList();
        if (!(mItemViewList == null || mItemViewList.isEmpty())) {
            Iterator<c0> it = getMItemViewList().iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }
        SnsMethodCalculate.markEndTimeMs("cancelLastAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
    }

    public final String getSelectCardId() {
        SnsMethodCalculate.markStartTimeMs("getSelectCardId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        String str = this.f152956q;
        SnsMethodCalculate.markEndTimeMs("getSelectCardId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        return str;
    }

    public final String getSelectCardTitle() {
        String strE;
        SnsMethodCalculate.markStartTimeMs("getSelectCardTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        String str = "";
        if (this.f152956q == null) {
            SnsMethodCalculate.markEndTimeMs("getSelectCardTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
            return "";
        }
        for (c0 c0Var : getMItemViewList()) {
            if (i0.o(this.f152956q, c0Var.f(), false, 2, null)) {
                s sVarH = c0Var.h();
                if (sVarH != null && (strE = sVarH.e()) != null) {
                    str = strE;
                }
                SnsMethodCalculate.markEndTimeMs("getSelectCardTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
                return str;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSelectCardTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        return "";
    }

    @Override // com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView
    public void h(c0 vh6, s itemData, u cardInfo) {
        SnsMethodCalculate.markStartTimeMs("initItem", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        o.g(vh6, "vh");
        o.g(itemData, "itemData");
        o.g(cardInfo, "cardInfo");
        m2.j(getTAG(), "initItem, pos=" + vh6.i() + ", id=" + vh6.f(), null);
        TextView textViewG = vh6.g();
        if (textViewG != null) {
            textViewG.setText(itemData.e());
            textViewG.setTextSize(0, k(12));
            if (itemData.g()) {
                SnsMethodCalculate.markStartTimeMs("getTitleColorPicked", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                int i16 = cardInfo.f348844c;
                SnsMethodCalculate.markEndTimeMs("getTitleColorPicked", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                textViewG.setTextColor(i16);
            } else {
                SnsMethodCalculate.markStartTimeMs("getTitleColorAvailable", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                int i17 = cardInfo.f348842a;
                SnsMethodCalculate.markEndTimeMs("getTitleColorAvailable", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                textViewG.setTextColor(i17);
            }
        }
        ImageView imageViewD = vh6.d();
        if (imageViewD != null) {
            int iK = k(42);
            if (imageViewD.getLayoutParams() == null) {
                a.l();
                imageViewD.setLayoutParams(new ViewGroup.MarginLayoutParams(iK, -2));
            } else {
                ViewGroup.LayoutParams layoutParams = imageViewD.getLayoutParams();
                layoutParams.width = iK;
                imageViewD.setLayoutParams(layoutParams);
            }
            int iK2 = k(6);
            if (imageViewD.getLayoutParams() == null) {
                a.l();
                imageViewD.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iK2));
            } else {
                ViewGroup.LayoutParams layoutParams2 = imageViewD.getLayoutParams();
                layoutParams2.height = iK2;
                imageViewD.setLayoutParams(layoutParams2);
            }
            imageViewD.setImageResource(R.raw.sns_ad_random_pick_card_landingpage_ellipse_icon);
        }
        ImageView imageViewE = vh6.e();
        if (imageViewE != null) {
            z.f(itemData.imageUrl, imageViewE);
            imageViewE.setRotationY(0.0f);
        }
        ImageView imageViewB = vh6.b();
        if (imageViewB != null) {
            z.f(cardInfo.backgroundImageUrl, imageViewB);
            imageViewB.setRotationY(0.0f);
        }
        SnsMethodCalculate.markEndTimeMs("initItem", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
    }

    @Override // com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView
    public int k(int i16) {
        SnsMethodCalculate.markStartTimeMs("relativeDp", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        int mContainerWidth = (int) ((getMContainerWidth() * i16) / 375.0f);
        SnsMethodCalculate.markEndTimeMs("relativeDp", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        return mContainerWidth;
    }

    @Override // com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView
    public void l(c0 vh6) {
        SnsMethodCalculate.markStartTimeMs("resetItemForAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        o.g(vh6, "vh");
        super.l(vh6);
        if (!f()) {
            m2.e(getTAG(), "no pickedCard", null);
            TextView textViewG = vh6.g();
            if (textViewG != null) {
                textViewG.setAlpha(0.0f);
            }
            ImageView imageViewD = vh6.d();
            if (imageViewD != null) {
                imageViewD.setAlpha(1.0f);
            }
            ImageView imageViewE = vh6.e();
            if (imageViewE != null) {
                imageViewE.setAlpha(0.0f);
            }
            ImageView imageViewB = vh6.b();
            if (imageViewB != null) {
                imageViewB.setAlpha(1.0f);
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetItemForAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
    }

    public final Animator n(List list) {
        SnsMethodCalculate.markStartTimeMs("startUnPickedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("startUnPickedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
            return null;
        }
        m2.j(getTAG(), "startUnPickedAnim, size=" + list.size(), null);
        Animator animatorG = q.f348820a.g(list);
        SnsMethodCalculate.markEndTimeMs("startUnPickedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        return animatorG;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSelectWithAnim(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView.setSelectWithAnim(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLandingPageRandomPickCardView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setTAG("AdLandingPageRandomPickCardView");
    }
}
