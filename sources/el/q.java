package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class q extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_media_video_item_x2c_old";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        X2CRelativeLayout x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, q0.f343066d);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, q0.f343066d);
        i0 i0Var = j0.f343046a;
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        x2CRelativeLayout.setTag(R.id.psd, marginLayoutParams);
        MaskImageView maskImageView = (MaskImageView) h(context, "com.tencent.mm.plugin.sns.ui.MaskImageView", 1);
        if (maskImageView == null) {
            maskImageView = new MaskImageView(context, q0.f343066d);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, maskImageView, "com.tencent.mm.plugin.sns.ui.MaskImageView", R.id.f41785hc1);
        i0Var.B(context, layoutParams, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.I(context, maskImageView, "com.tencent.mm.plugin.sns.ui.MaskImageView", ImageView.ScaleType.CENTER_CROP);
        MaskImageView maskImageView2 = maskImageView;
        i0Var.K(context, maskImageView, "com.tencent.mm.plugin.sns.ui.MaskImageView", r(context, maskImageView2, "com.tencent.mm.plugin.sns.ui.MaskImageView", "@color/BG_3", R.color.f35333d));
        maskImageView.setLayoutParams(layoutParams);
        x2CRelativeLayout.addView(maskImageView);
        d(context, maskImageView2, "com.tencent.mm.plugin.sns.ui.MaskImageView", false, 1);
        X2CImageView x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 2);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", R.id.hbz);
        i0Var.B(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.v(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -1);
        X2CImageView x2CImageView2 = x2CImageView;
        i0Var.f(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", r(context, x2CImageView2, "com.tencent.mm.view.x2c.X2CImageView", "@raw/shortvideo_play_btn", R.raw.shortvideo_play_btn));
        x2CImageView.setLayoutParams(layoutParams2);
        x2CRelativeLayout.addView(x2CImageView);
        d(context, x2CImageView2, "com.tencent.mm.view.x2c.X2CImageView", false, 2);
        ImproveVideoFrameLayout improveVideoFrameLayout = (ImproveVideoFrameLayout) h(context, "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout", 3);
        if (improveVideoFrameLayout == null) {
            improveVideoFrameLayout = new ImproveVideoFrameLayout(context, q0.f343066d);
        }
        ImproveVideoFrameLayout improveVideoFrameLayout2 = improveVideoFrameLayout;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, improveVideoFrameLayout2, "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout", R.id.f41784hc0);
        i0Var.B(context, layoutParams3, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams3, "X2CRelativeLayout.LayoutParams", -1);
        improveVideoFrameLayout2.setLayoutParams(layoutParams3);
        x2CRelativeLayout.addView(improveVideoFrameLayout2);
        d(context, improveVideoFrameLayout2, "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout", false, 3);
        d(context, x2CRelativeLayout, "com.tencent.mm.view.x2c.X2CRelativeLayout", true, 0);
        n();
        return x2CRelativeLayout;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        if (i16 == 0) {
            o();
        }
        if (i16 == 0) {
            view = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
            g(context, view, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
        } else {
            view = null;
        }
        if (i16 == 1) {
            view = (MaskImageView) h(context, "com.tencent.mm.plugin.sns.ui.MaskImageView", 1);
            if (view != null) {
                i0 i0Var = j0.f343046a;
                i0Var.p(context, view, "com.tencent.mm.plugin.sns.ui.MaskImageView", R.id.f41785hc1);
                i0Var.I(context, view, "com.tencent.mm.plugin.sns.ui.MaskImageView", ImageView.ScaleType.CENTER_CROP);
                i0Var.K(context, view, "com.tencent.mm.plugin.sns.ui.MaskImageView", r(context, view, "com.tencent.mm.plugin.sns.ui.MaskImageView", "@color/BG_3", R.color.f35333d));
            }
            g(context, view, "com.tencent.mm.plugin.sns.ui.MaskImageView", 1);
        }
        if (i16 == 2) {
            view = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 2);
            if (view != null) {
                view.setId(R.id.hbz);
                view.setBackground(r(context, view, "com.tencent.mm.view.x2c.X2CImageView", "@raw/shortvideo_play_btn", R.raw.shortvideo_play_btn));
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CImageView", 2);
        }
        if (i16 == 3) {
            view = (ImproveVideoFrameLayout) h(context, "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout", 3);
            if (view != null) {
                view.setId(R.id.f41784hc0);
            }
            g(context, view, "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout", 3);
        }
        if (i16 == 3) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dif;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Media_Video_Item_X2c_Old_X2C";
    }
}
