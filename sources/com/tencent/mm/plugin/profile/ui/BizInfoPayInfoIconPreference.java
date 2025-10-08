package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.base.preference.Preference;
import is4.a;
import java.util.List;

/* loaded from: classes4.dex */
public class BizInfoPayInfoIconPreference extends Preference {
    public final LayoutInflater K;
    public LinearLayout L;
    public List M;
    public int N;

    public BizInfoPayInfoIconPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.L = (LinearLayout) view.findViewById(R.id.ns9);
        X();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        this.K.inflate(R.layout.a27, viewGroup2);
        return viewG;
    }

    public final void T(int i16) {
        ImageView imageView = (ImageView) this.K.inflate(R.layout.f44787a14, (ViewGroup) null);
        Context context = this.f186180d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a.b(context, 20), a.b(context, 20));
        layoutParams.rightMargin = a.b(context, 6);
        imageView.setImageResource(i16);
        this.L.addView(imageView, layoutParams);
    }

    public void V(int i16) {
        if (i16 == this.N) {
            return;
        }
        this.N = i16;
        X();
    }

    public void W(List list) {
        this.M = list;
        X();
    }

    public final void X() {
        LinearLayout linearLayout = this.L;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        int i16 = this.N;
        if (i16 >= 0) {
            for (int i17 = 0; i17 < 5; i17++) {
                if (i16 <= 0) {
                    T(R.raw.biz_info_brand_unselect);
                } else {
                    if (i16 <= 10) {
                        T(R.raw.biz_info_brand_half_selected);
                    } else if (i16 <= 20) {
                        T(R.raw.biz_info_brand_selected);
                    } else {
                        T(R.raw.biz_info_brand_selected);
                    }
                    i16 -= 20;
                }
            }
            return;
        }
        List<String> list = this.M;
        if (list != null) {
            for (String str : list) {
                Context context = this.f186180d;
                CdnImageView cdnImageView = new CdnImageView(context, null);
                cdnImageView.setUrl(str);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a.b(context, 20), a.b(context, 20));
                layoutParams.rightMargin = a.b(context, 6);
                this.L.addView(cdnImageView, layoutParams);
            }
        }
    }

    public BizInfoPayInfoIconPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BizInfoPayInfoIconPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = -1;
        this.K = (LayoutInflater) context.getSystemService("layout_inflater");
        this.G = R.layout.byv;
    }
}
