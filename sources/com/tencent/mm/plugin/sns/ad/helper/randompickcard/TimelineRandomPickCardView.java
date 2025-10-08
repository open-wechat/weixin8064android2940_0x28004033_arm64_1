package com.tencent.mm.plugin.sns.ad.helper.randompickcard;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import bv3.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rr3.c0;
import rr3.s;
import rr3.u;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/helper/randompickcard/TimelineRandomPickCardView;", "Lcom/tencent/mm/plugin/sns/ad/helper/randompickcard/RandomPickCardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class TimelineRandomPickCardView extends RandomPickCardView {

    /* renamed from: q */
    public Animator f152973q;

    /* renamed from: r */
    public Animator f152974r;

    /* renamed from: s */
    public List f152975s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimelineRandomPickCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView
    public void b() {
        SnsMethodCalculate.markStartTimeMs("cancelLastAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView");
        m2.j(getTAG(), "cancelLastAnim", null);
        Animator animator = this.f152973q;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f152974r;
        if (animator2 != null) {
            animator2.cancel();
        }
        List list = this.f152975s;
        if (!(list == null || list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).cancel();
            }
        }
        List<c0> mItemViewList = getMItemViewList();
        if (!(mItemViewList == null || mItemViewList.isEmpty())) {
            Iterator<c0> it5 = getMItemViewList().iterator();
            while (it5.hasNext()) {
                a(it5.next());
            }
        }
        SnsMethodCalculate.markEndTimeMs("cancelLastAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView");
    }

    @Override // com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView
    public void h(c0 vh6, s itemData, u cardInfo) {
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs("initItem", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView");
        o.g(vh6, "vh");
        o.g(itemData, "itemData");
        o.g(cardInfo, "cardInfo");
        TextView textViewG = vh6.g();
        if (textViewG != null) {
            textViewG.setText(itemData.e());
            if (itemData.g()) {
                if (oj.C()) {
                    SnsMethodCalculate.markStartTimeMs("getTitleColorPickedDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                    i17 = cardInfo.f348845d;
                    SnsMethodCalculate.markEndTimeMs("getTitleColorPickedDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                } else {
                    SnsMethodCalculate.markStartTimeMs("getTitleColorPicked", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                    i17 = cardInfo.f348844c;
                    SnsMethodCalculate.markEndTimeMs("getTitleColorPicked", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                }
                textViewG.setTextColor(i17);
            } else {
                if (oj.C()) {
                    SnsMethodCalculate.markStartTimeMs("getTitleColorAvailableDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                    i16 = cardInfo.f348843b;
                    SnsMethodCalculate.markEndTimeMs("getTitleColorAvailableDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                } else {
                    SnsMethodCalculate.markStartTimeMs("getTitleColorAvailable", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                    i16 = cardInfo.f348842a;
                    SnsMethodCalculate.markEndTimeMs("getTitleColorAvailable", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
                }
                textViewG.setTextColor(i16);
            }
        }
        ImageView imageViewD = vh6.d();
        if (imageViewD != null) {
            imageViewD.setImageResource(oj.C() ? R.raw.sns_ad_random_pick_card_ellipse_dark_icon : R.raw.sns_ad_random_pick_card_ellipse_light_icon);
        }
        ImageView imageViewE = vh6.e();
        if (imageViewE != null) {
            z.e(itemData.imageUrl, imageViewE);
            imageViewE.setRotationY(0.0f);
        }
        ImageView imageViewB = vh6.b();
        if (imageViewB != null) {
            z.e(cardInfo.backgroundImageUrl, imageViewB);
            imageViewB.setRotationY(0.0f);
        }
        SnsMethodCalculate.markEndTimeMs("initItem", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView");
    }

    @Override // com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView
    public int k(int i16) {
        SnsMethodCalculate.markStartTimeMs("relativeDp", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView");
        int mContainerWidth = (int) ((getMContainerWidth() * i16) / 298.0f);
        SnsMethodCalculate.markEndTimeMs("relativeDp", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView");
        return mContainerWidth;
    }

    /* JADX WARN: Removed duplicated region for block: B:439:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x054c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0529 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(boolean r43) {
        /*
            Method dump skipped, instructions count: 2692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickCardView.n(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineRandomPickCardView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setTAG("TimelineRandomPickCardView");
    }
}
