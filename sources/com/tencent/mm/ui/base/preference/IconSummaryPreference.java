package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class IconSummaryPreference extends Preference {
    public String K;
    public int L;
    public int M;
    public final int N;
    public final int P;
    public final int Q;
    public int R;
    public ImageView S;
    public ViewGroup T;
    public View U;
    public TextView V;
    public final int W;
    public final int X;
    public final Context Y;

    public IconSummaryPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        int i16;
        CharSequence charSequence;
        super.F(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.h9o);
        if (imageView != null) {
            imageView.setVisibility(8);
            Drawable drawable = this.f186189p;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
            } else {
                int i17 = this.f186187n;
                if (i17 != 0) {
                    imageView.setImageResource(i17);
                    imageView.setVisibility(0);
                }
            }
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jlx);
        int i18 = this.X;
        if (i18 != -1) {
            linearLayout.setMinimumHeight(i18);
        }
        TextView textView = (TextView) view.findViewById(R.id.o58);
        if (textView != null) {
            textView.setVisibility(this.M);
            textView.setText(this.K);
            int i19 = this.L;
            if (i19 != -1) {
                textView.setBackgroundDrawable(is4.a.i(this.Y, i19));
            }
        }
        if (this.S == null) {
            this.S = (ImageView) view.findViewById(R.id.h_s);
        }
        if (this.T == null) {
            this.T = (ViewGroup) view.findViewById(R.id.m4_);
        }
        if (this.U == null) {
            this.U = view.findViewById(R.id.m47);
        }
        View view2 = this.U;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.Q));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/base/preference/IconSummaryPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/base/preference/IconSummaryPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i26 = this.N;
        if (i26 != -1) {
            this.S.setImageResource(i26);
        }
        this.S.setVisibility(this.P);
        this.T.setVisibility(0);
        TextView textView2 = (TextView) view.findViewById(R.id.m4g);
        this.V = textView2;
        if (textView2 != null && (charSequence = this.f186186m) != null && charSequence.length() > 0) {
            this.V.setText(this.f186186m);
            this.V.setVisibility(this.R);
        }
        TextView textView3 = this.V;
        if (textView3 == null || (i16 = this.W) == -1) {
            return;
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(i16, 0, 0, 0);
        this.V.setCompoundDrawablePadding(com.tencent.mm.sdk.platformtools.j.d(this.f186180d, 2.0f));
        this.V.setVisibility(this.R);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.bzj, viewGroup2);
        return viewG;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void O(int i16) {
        CharSequence charSequence;
        super.O(i16);
        if (this.V == null || (charSequence = this.f186186m) == null || charSequence.length() <= 0) {
            return;
        }
        this.V.setText(this.f186186m);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void P(CharSequence charSequence) {
        CharSequence charSequence2;
        super.P(charSequence);
        if (this.V == null || (charSequence2 = this.f186186m) == null || charSequence2.length() <= 0) {
            return;
        }
        this.V.setText(this.f186186m);
    }

    public IconSummaryPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = -1;
        this.M = 8;
        this.N = -1;
        this.P = 8;
        this.Q = 8;
        this.R = 8;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = -1;
        this.X = -1;
        this.Y = context;
        this.G = R.layout.byv;
    }
}
