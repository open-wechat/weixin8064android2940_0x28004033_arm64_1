package com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import hr0.c1;
import hr0.d1;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/SelectorView;", "Landroid/widget/FrameLayout;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOnCheckedChangeListener", "", "buttonId", "setCheckedBtn", "Landroid/view/View;", "d", "Loh5/g;", "getRadioGroup", "()Landroid/view/View;", "radioGroup", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SelectorView extends FrameLayout {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f65575e = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g radioGroup;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final View getRadioGroup() {
        Object value = ((n) this.radioGroup).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final boolean a() {
        if (getVisibility() != 0) {
            return false;
        }
        setVisibility(4);
        return true;
    }

    public final void b(int i16, int i17, int i18) {
        View radioGroup = getRadioGroup();
        View viewFindViewById = radioGroup.findViewById(R.id.rpa);
        o.f(viewFindViewById, "findViewById(...)");
        RadioButton radioButton = (RadioButton) viewFindViewById;
        View viewFindViewById2 = radioGroup.findViewById(R.id.s46);
        o.f(viewFindViewById2, "findViewById(...)");
        RadioButton radioButton2 = (RadioButton) viewFindViewById2;
        View viewFindViewById3 = radioGroup.findViewById(R.id.s8e);
        o.f(viewFindViewById3, "findViewById(...)");
        RadioButton radioButton3 = (RadioButton) viewFindViewById3;
        radioButton.setText(radioGroup.getContext().getString(i16));
        radioButton.setContentDescription(radioButton.getText());
        radioButton2.setText(radioGroup.getContext().getString(i17));
        radioButton2.setContentDescription(radioButton2.getText());
        radioButton3.setText(radioGroup.getContext().getString(i18));
        radioButton3.setContentDescription(radioButton3.getText());
    }

    public final void c(View referenceView, int i16) {
        o.g(referenceView, "referenceView");
        int[] iArr = new int[2];
        referenceView.getLocationOnScreen(iArr);
        l lVar = new l(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        int iIntValue = ((Number) lVar.f319907d).intValue();
        int iIntValue2 = ((Number) lVar.f319908e).intValue();
        setOnTouchListener(new d1(this, iIntValue, referenceView, iIntValue2));
        getRadioGroup().measure(0, 0);
        int height = (iIntValue2 + (referenceView.getHeight() / 2)) - (getRadioGroup().getMeasuredHeight() / 2);
        View radioGroup = getRadioGroup();
        ViewGroup.LayoutParams layoutParams = getRadioGroup().getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 53;
        layoutParams2.topMargin = height;
        layoutParams2.rightMargin = i16;
        radioGroup.setLayoutParams(layoutParams2);
        setVisibility(0);
    }

    public final void setCheckedBtn(int i16) {
        View radioGroup = getRadioGroup();
        RadioGroup radioGroup2 = radioGroup instanceof RadioGroup ? (RadioGroup) radioGroup : null;
        if (radioGroup2 != null) {
            radioGroup2.check(i16);
        }
    }

    public final void setOnCheckedChangeListener(RadioGroup.OnCheckedChangeListener listener) {
        o.g(listener, "listener");
        View radioGroup = getRadioGroup();
        RadioGroup radioGroup2 = radioGroup instanceof RadioGroup ? (RadioGroup) radioGroup : null;
        if (radioGroup2 != null) {
            radioGroup2.setOnCheckedChangeListener(listener);
        }
    }

    public /* synthetic */ SelectorView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.radioGroup = h.a(new c1(context));
        addView(getRadioGroup());
        setVisibility(4);
    }
}
