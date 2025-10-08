package com.tencent.mm.plugin.card.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class CardTextPreference extends Preference {
    public TextView K;
    public int L;
    public TextView M;
    public boolean N;
    public final Context P;

    public CardTextPreference(Context context) {
        super(context, null);
        this.L = 0;
        this.N = true;
        this.P = context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        int i16;
        super.F(view);
        this.K = (TextView) view.findViewById(R.id.summary);
        this.M = (TextView) view.findViewById(R.id.title);
        TextView textView = this.K;
        if (textView != null && (i16 = this.L) != 0) {
            textView.setTextColor(i16);
        }
        T(this.N);
    }

    public final void T(boolean z16) throws Resources.NotFoundException {
        TextView textView = this.M;
        if (textView != null) {
            Rect rect = new Rect();
            rect.left = textView.getPaddingLeft();
            rect.right = textView.getPaddingRight();
            rect.top = textView.getPaddingTop();
            rect.bottom = textView.getPaddingBottom();
            this.M.setSingleLine(z16);
            if (z16) {
                return;
            }
            Context context = this.P;
            rect.top = context.getResources().getDimensionPixelOffset(com.tencent.mm.R.dimen.f36677hf);
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(com.tencent.mm.R.dimen.f36677hf);
            rect.bottom = dimensionPixelOffset;
            TextView textView2 = this.M;
            if (textView2 != null) {
                textView2.setPadding(rect.left, rect.top, rect.right, dimensionPixelOffset);
            }
        }
    }

    public CardTextPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = 0;
        this.N = true;
        this.P = context;
    }

    public CardTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = 0;
        this.N = true;
        this.G = com.tencent.mm.R.layout.byv;
        this.P = context;
    }
}
