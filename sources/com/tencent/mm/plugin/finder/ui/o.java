package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.xw0;

/* loaded from: classes2.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f121867d;

    /* renamed from: e */
    public final /* synthetic */ FinderActivityDescUI f121868e;

    /* renamed from: f */
    public final /* synthetic */ boolean f121869f;

    public o(View view, FinderActivityDescUI finderActivityDescUI, boolean z16) {
        this.f121867d = view;
        this.f121868e = finderActivityDescUI;
        this.f121869f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        String string;
        int height = this.f121867d.getHeight();
        FinderActivityDescUI finderActivityDescUI = this.f121868e;
        View view = finderActivityDescUI.f120789q;
        if (view == null) {
            kotlin.jvm.internal.o.o("descContainer");
            throw null;
        }
        int height2 = view.getHeight();
        if (!this.f121869f) {
            int iB = is4.a.b(finderActivityDescUI.getContext(), 170);
            if (height - height2 > iB) {
                View view2 = finderActivityDescUI.f120789q;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("descContainer");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                layoutParams.height = height - iB;
                View view3 = finderActivityDescUI.f120789q;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("descContainer");
                    throw null;
                }
                view3.setLayoutParams(layoutParams);
            }
            TextView textView = finderActivityDescUI.f120798y;
            if (textView == null) {
                kotlin.jvm.internal.o.o("cancelBtn");
                throw null;
            }
            textView.setText(FinderActivityDescUI.T6(finderActivityDescUI));
            TextView textView2 = finderActivityDescUI.f120798y;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("cancelBtn");
                throw null;
            }
        }
        int iB2 = is4.a.b(finderActivityDescUI.getContext(), 170);
        if (height - height2 > iB2) {
            View view4 = finderActivityDescUI.f120789q;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("descContainer");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
            layoutParams2.height = height - iB2;
            View view5 = finderActivityDescUI.f120789q;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("descContainer");
                throw null;
            }
            view5.setLayoutParams(layoutParams2);
        }
        TextView textView3 = finderActivityDescUI.f120796x;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("participateBtn");
            throw null;
        }
        xw0 xw0Var = finderActivityDescUI.V;
        if (xw0Var != null) {
            string = xw0Var.getString(3);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        if (string == null) {
            string = finderActivityDescUI.getResources().getString(R.string.cj4);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        textView3.setText(string);
        TextView textView4 = finderActivityDescUI.f120796x;
        if (textView4 != null) {
            textView4.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("participateBtn");
            throw null;
        }
    }
}
