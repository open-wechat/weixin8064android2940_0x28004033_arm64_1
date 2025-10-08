package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class z implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongTextView f164473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f164474e;

    public z(LongTextView longTextView, String str) {
        this.f164473d = longTextView;
        this.f164474e = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        CharSequence text;
        LongTextView longTextView = this.f164473d;
        longTextView.removeOnLayoutChangeListener(this);
        TextView tvInvisible = longTextView.getTvInvisible();
        if (tvInvisible != null) {
            tvInvisible.setVisibility(4);
            tvInvisible.setText(this.f164474e);
            int measuredHeight = longTextView.getMeasuredHeight();
            int measuredHeight2 = tvInvisible.getMeasuredHeight();
            float fB = s65.x.b(tvInvisible.getContext(), (float) Math.ceil(Math.min(measuredHeight, measuredHeight2)));
            longTextView.setFullTextHeight(measuredHeight2);
            p64.x1 textviewSuffixWrapper = longTextView.getTextviewSuffixWrapper();
            Transition transition = textviewSuffixWrapper != null ? textviewSuffixWrapper.f325496q : null;
            if (transition != null) {
                ((TransitionSet) transition).Z((long) ((fB * 1000) / 5000));
            }
            com.tencent.mm.sdk.platformtools.m2.j("LongTextView", "tvInvisible: tvHeight:" + measuredHeight2 + " rootViewHeight:" + measuredHeight + " rootView.paddingTop:" + tvInvisible.getRootView().getPaddingTop() + " duration:" + longTextView.getAnimationDuration() + " speed:5000", null);
            tvInvisible.setText("");
            tvInvisible.setVisibility(8);
            TextView tvLongText = longTextView.getTvLongText();
            if (tvLongText != null) {
                tvLongText.getHeight();
            }
            TextView tvLongText2 = longTextView.getTvLongText();
            if (tvLongText2 != null) {
                tvLongText2.getPaddingTop();
            }
            TextView tvLongText3 = longTextView.getTvLongText();
            if (tvLongText3 != null) {
                tvLongText3.getPaddingBottom();
            }
            TextView tvLongText4 = longTextView.getTvLongText();
            Objects.toString(tvLongText4 != null ? ah0.v.q(tvLongText4) : null);
            TextView tvLongText5 = longTextView.getTvLongText();
            if (tvLongText5 != null && (text = tvLongText5.getText()) != null) {
                text.length();
            }
            TextView tvLongText6 = longTextView.getTvLongText();
            if (tvLongText6 != null) {
                tvLongText6.getVisibility();
            }
            longTextView.getFullTextHeightChangeListener();
        }
        ViewGroup rootView = longTextView.getRootView();
        if (rootView != null) {
            rootView.post(new y(longTextView));
        }
    }
}
