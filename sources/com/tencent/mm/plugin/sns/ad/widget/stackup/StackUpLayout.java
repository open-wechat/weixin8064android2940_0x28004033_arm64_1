package com.tencent.mm.plugin.sns.ad.widget.stackup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv3.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import java.util.ArrayList;
import java.util.List;
import uq3.g0;
import xu3.d;
import yv3.a;

/* loaded from: classes4.dex */
public class StackUpLayout extends FrameLayout {

    /* renamed from: d */
    public int f154091d;

    /* renamed from: e */
    public int f154092e;

    /* renamed from: f */
    public int f154093f;

    public StackUpLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f154091d = 0;
        this.f154092e = 0;
        this.f154093f = 0;
    }

    private void setAdapterInternal(a aVar) {
        g0 g0Var;
        int i16;
        SnsMethodCalculate.markStartTimeMs("setAdapterInternal", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
        if (aVar != null) {
            d dVar = (d) aVar;
            if (dVar.b() != 0) {
                int childCount = getChildCount();
                int iB = dVar.b();
                int i17 = this.f154092e;
                int i18 = (iB * i17) - ((iB - 1) * this.f154091d);
                if (i18 < i17) {
                    setVisibility(8);
                    SnsMethodCalculate.markEndTimeMs("setAdapterInternal", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
                    return;
                }
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams == null) {
                    setLayoutParams(new ViewGroup.LayoutParams(i18, -2));
                } else if (layoutParams.width != i18) {
                    layoutParams.width = i18;
                }
                if (childCount < iB) {
                    for (int i19 = iB - childCount; i19 > 0; i19--) {
                        Context context = getContext();
                        int i26 = this.f154092e;
                        int i27 = this.f154093f;
                        SnsMethodCalculate.markStartTimeMs("newView", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                        RoundCornerImageView roundCornerImageView = new RoundCornerImageView(context);
                        roundCornerImageView.setLayoutParams(new ViewGroup.LayoutParams(i26, i27));
                        roundCornerImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        roundCornerImageView.r(is4.a.b(context, 1), context.getResources().getColor(R.color.c));
                        roundCornerImageView.f198010f = i26;
                        roundCornerImageView.f198011g = i27;
                        roundCornerImageView.setBackgroundResource(R.drawable.b13);
                        SnsMethodCalculate.markEndTimeMs("newView", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                        int childCount2 = getChildCount();
                        SnsMethodCalculate.markStartTimeMs("onNewView", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.f154092e, this.f154093f);
                        layoutParams2.leftMargin = (this.f154092e * childCount2) - (childCount2 * this.f154091d);
                        roundCornerImageView.setLayoutParams(layoutParams2);
                        SnsMethodCalculate.markEndTimeMs("onNewView", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
                        addView(roundCornerImageView);
                    }
                } else if (childCount > iB) {
                    while (childCount > iB) {
                        childCount--;
                        removeViewAt(childCount);
                    }
                }
                for (int i28 = 0; i28 < getChildCount(); i28++) {
                    View childAt = getChildAt(i28);
                    SnsMethodCalculate.markStartTimeMs("fillChildView", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                    try {
                        g0Var = dVar.f427711b;
                    } catch (Throwable unused) {
                        m2.s("SnsAd.Participants", "fillChildView error ", null);
                    }
                    if (g0Var == null) {
                        SnsMethodCalculate.markEndTimeMs("fillChildView", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                    } else {
                        List list = g0Var.f374912e;
                        int[] iArr = dVar.f427712c;
                        if (!(list == null || ((ArrayList) list).isEmpty())) {
                            SnsMethodCalculate.markStartTimeMs("isEmpty", "com.tencent.mm.plugin.sns.ad.utils.CollectionUtils");
                            boolean z16 = iArr == null || iArr.length == 0;
                            SnsMethodCalculate.markEndTimeMs("isEmpty", "com.tencent.mm.plugin.sns.ad.utils.CollectionUtils");
                            if (!z16) {
                                if (i28 >= 0 && i28 < iArr.length && (i16 = iArr[i28]) >= 0) {
                                    ArrayList arrayList = (ArrayList) list;
                                    if (i16 < arrayList.size() && (childAt instanceof ImageView)) {
                                        z.d((String) arrayList.get(iArr[i28]), (ImageView) childAt, 2);
                                    }
                                }
                                SnsMethodCalculate.markEndTimeMs("fillChildView", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("fillChildView", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("setAdapterInternal", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
                return;
            }
        }
        setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("setAdapterInternal", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
    }

    public void setAdapter(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setAdapter", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
        try {
            setAdapterInternal(aVar);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("setAdapter", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
    }

    public void setStackUpWidthSize(int i16) {
        SnsMethodCalculate.markStartTimeMs("setStackUpWidthSize", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
        this.f154091d = i16;
        SnsMethodCalculate.markEndTimeMs("setStackUpWidthSize", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
    }

    public StackUpLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f154091d = 0;
        this.f154092e = 0;
        this.f154093f = 0;
    }
}
