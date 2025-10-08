package com.tencent.mm.plugin.subapp.ui.pluginapp;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.base.preference.Preference;
import is4.a;

/* loaded from: classes.dex */
public class AddFriendItemPreference extends Preference {
    public final String K;
    public final int L;
    public int M;
    public final int N;
    public final Context P;

    public AddFriendItemPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        MMImageView mMImageView = (MMImageView) view.findViewById(R.id.h9o);
        if (mMImageView != null) {
            mMImageView.setVisibility(8);
            Drawable drawable = this.f186189p;
            if (drawable != null) {
                mMImageView.setImageDrawable(drawable);
                mMImageView.setVisibility(0);
            } else {
                int i16 = this.f186187n;
                if (i16 != 0) {
                    mMImageView.setImageResource(i16);
                    mMImageView.setVisibility(0);
                }
            }
            int i17 = this.f186188o;
            if (i17 != 0) {
                mMImageView.getDrawable().setColorFilter(i17, PorterDuff.Mode.SRC_ATOP);
            } else if (mMImageView.getDrawable() != null) {
                mMImageView.getDrawable().clearColorFilter();
            }
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jlx);
        int i18 = this.N;
        if (i18 != -1) {
            linearLayout.setMinimumHeight(i18);
        }
        TextView textView = (TextView) view.findViewById(R.id.o58);
        if (textView != null) {
            textView.setVisibility(this.M);
            textView.setText(this.K);
            int i19 = this.L;
            if (i19 != -1) {
                textView.setBackgroundDrawable(a.i(this.P, i19));
            }
        }
    }

    public AddFriendItemPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AddFriendItemPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = -1;
        this.M = 8;
        this.N = -1;
        this.P = context;
        this.G = R.layout.bz8;
    }
}
