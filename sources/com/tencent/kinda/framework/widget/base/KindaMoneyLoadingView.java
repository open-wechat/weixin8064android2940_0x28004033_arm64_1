package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.tencent.kinda.framework.widget.tools.ColorUtil;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.Gravity;
import com.tencent.kinda.gen.KMoneyLoadingView;
import com.tencent.kinda.gen.TextAlign;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;
import fi5.d;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.x;
import wk5.i0;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001@B\u0007\u00a2\u0006\u0004\b>\u0010?J\u0014\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\f\u001a\u00020\u000b*\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000bH\u0016J\u0012\u0010\u001f\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020#H\u0016J\u0012\u0010'\u001a\u00020\u000f2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b<\u0010=\u00a8\u0006A"}, d2 = {"Lcom/tencent/kinda/framework/widget/base/KindaMoneyLoadingView;", "Lcom/tencent/kinda/framework/widget/base/MMKView;", "Landroid/view/View;", "Lcom/tencent/kinda/gen/KMoneyLoadingView;", "Landroid/content/Context;", "", "dp", "", "dp2Px", "", "fontName", "", "isFont", "context", "createView", "Loh5/f0;", "setFont", "", "money", "animated", "setMoney", "startLoading", "stopLoading", "value", "setCurrencySymbol", "getCurrencySymbol", "setTextSize", "getTextSize", "value2", "setTextSizeNotScaleable", "Lcom/tencent/kinda/gen/DynamicColor;", "setTextColor", "getTextColor", "setAnimationDuration", "getAnimationDuration", "Lcom/tencent/kinda/gen/TextAlign;", "updateTextAlignment", "Lcom/tencent/kinda/gen/Gravity;", "gravity", "setGravity", "Lcom/tencent/mm/plugin/wallet_core/ui/view/WcPayMoneyLoadingView;", "loadingView", "Lcom/tencent/mm/plugin/wallet_core/ui/view/WcPayMoneyLoadingView;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "currencySymbol", "Ljava/lang/String;", "textSize", "F", "textColor", "Lcom/tencent/kinda/gen/DynamicColor;", "Landroid/graphics/Typeface;", "customTypeface", "Landroid/graphics/Typeface;", "animationDurationInMillis", "J", "textAlign", "Lcom/tencent/kinda/gen/TextAlign;", "Landroid/widget/LinearLayout;", "linearLayout", "Landroid/widget/LinearLayout;", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaMoneyLoadingView extends MMKView<View> implements KMoneyLoadingView {
    public static final String TAG = "KindaMoneyLoadingView";
    private long animationDurationInMillis;
    private Typeface customTypeface;
    private LinearLayout linearLayout;
    private WcPayMoneyLoadingView loadingView;
    private ProgressBar progressBar;
    private String currencySymbol = "\u00a5";
    private float textSize = 15.0f;
    private DynamicColor textColor = new DynamicColor();
    private TextAlign textAlign = TextAlign.CENTER;

    private final int dp2Px(Context context, float f16) {
        return x.a(context, f16);
    }

    private final boolean isFont(String str, String str2) {
        return i0.n(str, str2, true);
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public View createView(Context context) {
        if (context == null) {
            View viewCreateView = super.createView(context);
            o.f(viewCreateView, "createView(...)");
            return viewCreateView;
        }
        ProgressBar progressBar = new ProgressBar(new ContextThemeWrapper(context, R.style.f50305w2));
        progressBar.setVisibility(4);
        this.progressBar = progressBar;
        WcPayMoneyLoadingView wcPayMoneyLoadingView = new WcPayMoneyLoadingView(context);
        wcPayMoneyLoadingView.setId(View.generateViewId());
        wcPayMoneyLoadingView.setPrefixSymbol(this.currencySymbol);
        setTextColor(this.textColor);
        wcPayMoneyLoadingView.setAnimationDuration(this.animationDurationInMillis);
        Typeface typeface = this.customTypeface;
        if (typeface != null) {
            wcPayMoneyLoadingView.setTypeface(typeface);
        }
        int childCount = wcPayMoneyLoadingView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = wcPayMoneyLoadingView.getChildAt(i16);
            if (childAt != null) {
                childAt.setImportantForAccessibility(2);
            }
        }
        wcPayMoneyLoadingView.setLoadingPb(this.progressBar);
        wcPayMoneyLoadingView.setProgressBarStyle(1);
        this.loadingView = wcPayMoneyLoadingView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(8388613);
        ProgressBar progressBar2 = this.progressBar;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp2Px(context, 16.0f), dp2Px(context, 16.0f));
        layoutParams.setMargins(0, 0, dp2Px(context, 4.0f), 0);
        layoutParams.gravity = 16;
        linearLayout.addView(progressBar2, layoutParams);
        WcPayMoneyLoadingView wcPayMoneyLoadingView2 = this.loadingView;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        linearLayout.addView(wcPayMoneyLoadingView2, layoutParams2);
        this.linearLayout = linearLayout;
        return linearLayout;
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public float getAnimationDuration() {
        return this.animationDurationInMillis / 1000.0f;
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public String getCurrencySymbol() {
        return this.currencySymbol;
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public DynamicColor getTextColor() {
        return this.textColor;
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public float getTextSize() {
        return this.textSize;
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void setAnimationDuration(float f16) {
        long jC = d.c(f16 * 1000.0f);
        this.animationDurationInMillis = jC;
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
        if (wcPayMoneyLoadingView != null) {
            wcPayMoneyLoadingView.setAnimationDuration(jC);
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void setCurrencySymbol(String str) {
        if (str == null) {
            return;
        }
        this.currencySymbol = str;
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
        if (wcPayMoneyLoadingView != null) {
            wcPayMoneyLoadingView.setPrefixSymbol(str);
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void setFont(String str) {
        if (str == null) {
            return;
        }
        int i16 = isFont(str, "WeChat-Sans-SS-Light") ? 2 : isFont(str, "WeChat-Sans-SS-Medium") ? 0 : isFont(str, "WeChat-Sans-SS-Regular") ? 3 : isFont(str, "WeChat-Sans-SS-Bold") ? 1 : isFont(str, "WeChat-Sans-Std-Medium") ? 4 : isFont(str, "WeChat-Sans-Std-Light") ? 6 : isFont(str, "WeChat-Sans-Std-Bold") ? 5 : isFont(str, "WeChat-Sans-Std-Regular") ? 7 : -1;
        if (i16 != -1) {
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(a3.f181960a.getAssets(), r1.G(i16));
                this.customTypeface = typefaceCreateFromAsset;
                WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
                if (wcPayMoneyLoadingView != null) {
                    wcPayMoneyLoadingView.setTypeface(typefaceCreateFromAsset);
                }
            } catch (Exception e16) {
                m2.e(TAG, "setTypeface() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void setGravity(Gravity gravity) {
        if (gravity != null) {
            if (gravity == Gravity.END) {
                LinearLayout linearLayout = this.linearLayout;
                if (linearLayout != null) {
                    linearLayout.setGravity(8388613);
                }
                m2.j(TAG, "setGravity END", null);
            }
            if (gravity == Gravity.CENTER_VERTICAL) {
                LinearLayout linearLayout2 = this.linearLayout;
                if (linearLayout2 != null) {
                    linearLayout2.setGravity(16);
                }
                m2.j(TAG, "setGravity CENTER_VERTICAL", null);
            }
            if (gravity == Gravity.CENTER_HORIZONTAL) {
                LinearLayout linearLayout3 = this.linearLayout;
                if (linearLayout3 != null) {
                    linearLayout3.setGravity(1);
                }
                m2.j(TAG, "setGravity CENTER_HORIZONTAL", null);
            }
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void setMoney(long j16, boolean z16) {
        String strO = r1.o(r1.i(String.valueOf(j16), "100", 2, RoundingMode.HALF_UP).doubleValue());
        if (this.textAlign == TextAlign.RIGHT) {
            WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
            if (wcPayMoneyLoadingView != null) {
                wcPayMoneyLoadingView.f(strO, true, z16, false);
                return;
            }
            return;
        }
        WcPayMoneyLoadingView wcPayMoneyLoadingView2 = this.loadingView;
        if (wcPayMoneyLoadingView2 != null) {
            wcPayMoneyLoadingView2.f(strO, true, z16, true);
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void setTextColor(DynamicColor dynamicColor) {
        if (dynamicColor == null) {
            return;
        }
        this.textColor = dynamicColor;
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
        if (wcPayMoneyLoadingView != null) {
            wcPayMoneyLoadingView.setTextColor((int) ColorUtil.getColorByMode(dynamicColor));
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void setTextSize(float f16) {
        this.textSize = f16;
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
        if (wcPayMoneyLoadingView != null) {
            Context mContext = this.mContext;
            o.f(mContext, "mContext");
            wcPayMoneyLoadingView.setTextSize(dp2Px(mContext, this.textSize));
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void setTextSizeNotScaleable(float f16, boolean z16) {
        this.textSize = f16;
        if (z16) {
            WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
            if (wcPayMoneyLoadingView != null) {
                Context mContext = this.mContext;
                o.f(mContext, "mContext");
                wcPayMoneyLoadingView.setTextSizeNotScaled(dp2Px(mContext, this.textSize));
                return;
            }
            return;
        }
        WcPayMoneyLoadingView wcPayMoneyLoadingView2 = this.loadingView;
        if (wcPayMoneyLoadingView2 != null) {
            Context mContext2 = this.mContext;
            o.f(mContext2, "mContext");
            wcPayMoneyLoadingView2.setTextSize(dp2Px(mContext2, this.textSize));
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void startLoading() {
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
        if (wcPayMoneyLoadingView != null) {
            m2.j("MicroMsg.WcPayMoneyLoadingView", "show loading pb", null);
            ProgressBar progressBar = wcPayMoneyLoadingView.f170719e;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void stopLoading() {
        if (this.textAlign == TextAlign.RIGHT) {
            WcPayMoneyLoadingView wcPayMoneyLoadingView = this.loadingView;
            if (wcPayMoneyLoadingView != null) {
                wcPayMoneyLoadingView.a(false);
                return;
            }
            return;
        }
        WcPayMoneyLoadingView wcPayMoneyLoadingView2 = this.loadingView;
        if (wcPayMoneyLoadingView2 != null) {
            wcPayMoneyLoadingView2.a(true);
        }
    }

    @Override // com.tencent.kinda.gen.KMoneyLoadingView
    public void updateTextAlignment(TextAlign value) {
        o.g(value, "value");
        this.textAlign = value;
        if (value == TextAlign.RIGHT) {
            ProgressBar progressBar = this.progressBar;
            if (progressBar == null) {
                return;
            }
            progressBar.setVisibility(4);
            return;
        }
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 == null) {
            return;
        }
        progressBar2.setVisibility(8);
    }
}
