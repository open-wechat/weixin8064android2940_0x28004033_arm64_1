package com.tencent.mm.pluginsdk.ui.wallet;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes10.dex */
public class WalletIconImageView extends WeImageView {

    /* renamed from: r, reason: collision with root package name */
    public int f181576r;

    /* renamed from: s, reason: collision with root package name */
    public int f181577s;

    /* renamed from: t, reason: collision with root package name */
    public int f181578t;

    /* renamed from: u, reason: collision with root package name */
    public int f181579u;

    /* renamed from: v, reason: collision with root package name */
    public int f181580v;

    /* renamed from: w, reason: collision with root package name */
    public String f181581w;

    /* renamed from: x, reason: collision with root package name */
    public View.OnClickListener f181582x;

    public WalletIconImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f181576r = -1;
        this.f181577s = 0;
        this.f181578t = 4;
        this.f181579u = -1;
        this.f181580v = -1;
        this.f181582x = null;
    }

    public void setIconContentDescription(String str) {
        this.f181581w = str;
    }

    @Override // com.tencent.mm.ui.widget.imageview.WeImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i16) {
        this.f181576r = i16;
        if (i16 != -1) {
            super.setImageResource(i16);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f181582x = onClickListener;
    }

    public void setToClearState(View.OnClickListener onClickListener) {
        super.setVisibility(0);
        int i16 = this.f181579u;
        if (i16 != -1) {
            super.setImageResource(i16);
            int i17 = this.f181580v;
            if (i17 != -1) {
                super.setColorFilter(i17, PorterDuff.Mode.SRC_ATOP);
                setIconColor(this.f181580v);
            }
        } else {
            super.setImageResource(R.drawable.f38680aj3);
            int i18 = this.f181580v;
            if (i18 != -1) {
                super.setColorFilter(i18, PorterDuff.Mode.SRC_ATOP);
                setIconColor(this.f181580v);
            } else {
                super.setColorFilter(getResources().getColor(R.color.FG_2), PorterDuff.Mode.SRC_ATOP);
                setIconColor(getResources().getColor(R.color.FG_2));
            }
        }
        super.setContentDescription(getContext().getString(R.string.f46888b91));
        super.setOnClickListener(onClickListener);
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i16) {
        this.f181578t = i16;
        super.setVisibility(i16);
    }

    public void setmUserSetImageIconColor(int i16) {
        this.f181577s = i16;
        if (i16 != -1) {
            setIconColor(i16);
        }
    }

    public void t() {
        super.setVisibility(this.f181578t);
        setImageResource(this.f181576r);
        setContentDescription(this.f181581w);
        int i16 = this.f181577s;
        if (i16 != -1) {
            super.setColorFilter(i16, PorterDuff.Mode.SRC_ATOP);
            setIconColor(this.f181577s);
        }
        View.OnClickListener onClickListener = this.f181582x;
        if (onClickListener != null) {
            super.setOnClickListener(onClickListener);
        }
    }

    public WalletIconImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public WalletIconImageView(Context context) {
        super(context);
        this.f181576r = -1;
        this.f181577s = 0;
        this.f181578t = 4;
        this.f181579u = -1;
        this.f181580v = -1;
        this.f181582x = null;
    }
}
