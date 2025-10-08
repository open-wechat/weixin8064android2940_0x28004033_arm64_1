package com.tencent.mm.plugin.masssend.ui;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import j43.g;
import j43.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB%\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0002\u00a2\u0006\u0004\b\n\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/masssend/ui/MassSendHistoryListView;", "Landroid/widget/ListView;", "", b.INDEX, "Loh5/f0;", "setHighLightChildNew", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MassSendHistoryListView extends ListView {
    public MassSendHistoryListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void setHighLightChildNew(int i16) {
        PropertyValuesHolder propertyValuesHolderOfFloat;
        int iMax = Math.max(0, i16);
        View childAt = getChildAt(iMax);
        MassMaskAnimLinearLayout massMaskAnimLinearLayout = null;
        View viewFindViewById = childAt != null ? childAt.findViewById(R.id.jci) : null;
        MassMaskAnimLinearLayout massMaskAnimLinearLayout2 = viewFindViewById instanceof MassMaskAnimLinearLayout ? (MassMaskAnimLinearLayout) viewFindViewById : null;
        if (massMaskAnimLinearLayout2 == null) {
            m2.e("ChattingListView", "null == view index:%s", Integer.valueOf(iMax));
        } else {
            massMaskAnimLinearLayout = massMaskAnimLinearLayout2;
        }
        if (massMaskAnimLinearLayout == null) {
            m2.e("MicroMsg.MassSendHistoryListView", "null == view index:%s", Integer.valueOf(iMax));
            return;
        }
        massMaskAnimLinearLayout.clearAnimation();
        boolean zC = oj.C();
        Paint paint = massMaskAnimLinearLayout.f139748f;
        if (zC) {
            paint.setColor(massMaskAnimLinearLayout.getResources().getColor(R.color.f35393an));
        } else {
            paint.setColor(massMaskAnimLinearLayout.getResources().getColor(R.color.f35550f3));
        }
        m2.j("MicroMsg.MaskAnimView", "[setHighLightChild]view rect:%s", new Rect(massMaskAnimLinearLayout.getLeft(), massMaskAnimLinearLayout.getTop(), massMaskAnimLinearLayout.getRight(), massMaskAnimLinearLayout.getBottom()));
        if (oj.C()) {
            propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("alpha", 0.0f, 0.08f, 0.08f, 0.08f, 0.08f, 0.08f, 0.0f);
            o.d(propertyValuesHolderOfFloat);
        } else {
            propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("alpha", 0.0f, 0.1f, 0.1f, 0.1f, 0.1f, 0.1f, 0.0f);
            o.d(propertyValuesHolderOfFloat);
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderOfFloat);
        massMaskAnimLinearLayout.clearAnimation();
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new g(massMaskAnimLinearLayout, massMaskAnimLinearLayout));
        valueAnimatorOfPropertyValuesHolder.addListener(new h(massMaskAnimLinearLayout));
        valueAnimatorOfPropertyValuesHolder.setDuration(1150L);
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public MassSendHistoryListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
