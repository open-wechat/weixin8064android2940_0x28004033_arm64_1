package wd2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class s2 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391073d;

    public s2(x3 x3Var) {
        this.f391073d = x3Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        x3 x3Var = this.f391073d;
        com.tencent.mm.sdk.platformtools.m2.j(x3Var.f391145d, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        boolean z17 = i16 > 0;
        TextView textViewN3 = x3Var.N3();
        ViewGroup.LayoutParams layoutParams = textViewN3 != null ? textViewN3.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        TextView textViewS3 = x3Var.S3();
        ViewGroup.LayoutParams layoutParams3 = textViewS3 != null ? textViewS3.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
        View viewO3 = x3Var.O3();
        ViewGroup.LayoutParams layoutParams5 = viewO3 != null ? viewO3.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
        ScrollView scrollViewV3 = x3Var.V3();
        ViewGroup.LayoutParams layoutParams7 = scrollViewV3 != null ? scrollViewV3.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams8 = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
        if (z17) {
            if (layoutParams6 != null) {
                layoutParams6.bottomMargin = (int) x3Var.R1;
            }
            float f16 = x3Var.P1;
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = (int) f16;
            }
            if (layoutParams4 != null) {
                layoutParams4.bottomMargin = (int) f16;
            }
            if (layoutParams8 != null) {
                layoutParams8.height = x3Var.N1 - i16;
            }
            ScrollView scrollViewV32 = x3Var.V3();
            if (scrollViewV32 != null) {
                scrollViewV32.post(new s(x3Var));
            }
        } else {
            if (layoutParams6 != null) {
                layoutParams6.bottomMargin = (int) x3Var.S1;
            }
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = (int) x3Var.Q1;
            }
            if (layoutParams4 != null) {
                layoutParams4.bottomMargin = (int) x3Var.O1;
            }
            if (layoutParams8 != null) {
                layoutParams8.height = x3Var.N1;
            }
        }
        TextView textViewN32 = x3Var.N3();
        ViewParent parent = textViewN32 != null ? textViewN32.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.updateViewLayout(x3Var.N3(), layoutParams2);
            viewGroup.updateViewLayout(x3Var.S3(), layoutParams4);
        }
    }
}
