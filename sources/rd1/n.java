package rd1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.AppBrandActionBarCustomImageView;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import j61.q0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010*\u001a\u00020)\u00a2\u0006\u0004\b+\u0010,J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u0019\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0016J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016J\n\u0010#\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010&\u001a\u00020\u0003H\u0016J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020 H\u0016\u00a8\u0006-"}, d2 = {"Lrd1/n;", "Landroid/widget/RelativeLayout;", "Lrd1/k0;", "", "color", "Loh5/f0;", "setSecurityTipsTitleColor", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "setSecurityTipsTitle", "Landroid/widget/TextView;", "getSecurityTipsTextView", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setForwardOnClickListener", "forwardText", "setForwardText", q0.NAME, "setOptionButtonClickListener", "", "setMainTitle", "setForegroundColor", "", "alpha", "setBackgroundAlpha", "setCloseButtonClickListener", "Landroid/view/View;", "getActionView", "getForegroundColor", "getMainTitle", "getBackgroundAlpha", "setBackButtonClickListener", "", "visible", "setLoadingIconVisibility", "getCapsuleView", "style", "setForegroundStyle", "getBackgroundColor", "hidden", "setNavHidden", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class n extends RelativeLayout implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public int f344425d;

    /* renamed from: e, reason: collision with root package name */
    public double f344426e;

    /* renamed from: f, reason: collision with root package name */
    public final m21.a f344427f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f344426e = 1.0d;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44098e3, (ViewGroup) this, false);
        int i16 = R.id.f39271gw;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.f39271gw);
        if (linearLayout != null) {
            i16 = R.id.myv;
            ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.myv);
            if (imageView != null) {
                i16 = R.id.myw;
                LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewInflate, R.id.myw);
                if (linearLayout2 != null) {
                    i16 = R.id.myx;
                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewInflate, R.id.myx);
                    if (linearLayout3 != null) {
                        i16 = R.id.myy;
                        TextView textView = (TextView) q5.b.a(viewInflate, R.id.myy);
                        if (textView != null) {
                            i16 = R.id.myz;
                            AppBrandActionBarCustomImageView appBrandActionBarCustomImageView = (AppBrandActionBarCustomImageView) q5.b.a(viewInflate, R.id.myz);
                            if (appBrandActionBarCustomImageView != null) {
                                i16 = R.id.f43171mz0;
                                LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewInflate, R.id.f43171mz0);
                                if (linearLayout4 != null) {
                                    LinearLayout linearLayout5 = (LinearLayout) viewInflate;
                                    int i17 = R.id.f43173mz2;
                                    LinearLayout linearLayout6 = (LinearLayout) q5.b.a(viewInflate, R.id.f43173mz2);
                                    if (linearLayout6 != null) {
                                        i17 = R.id.f43174mz3;
                                        TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.f43174mz3);
                                        if (textView2 != null) {
                                            i17 = R.id.f43175mz4;
                                            TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.f43175mz4);
                                            if (textView3 != null) {
                                                this.f344427f = new m21.a(linearLayout5, linearLayout, imageView, linearLayout2, linearLayout3, textView, appBrandActionBarCustomImageView, linearLayout4, linearLayout5, linearLayout6, textView2, textView3);
                                                addView(linearLayout5);
                                                return;
                                            }
                                        }
                                    }
                                    i16 = i17;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // rd1.k0
    public View getActionView() {
        return this;
    }

    /* renamed from: getBackgroundAlpha, reason: from getter */
    public double getF344426e() {
        return this.f344426e;
    }

    @Override // rd1.k0
    /* renamed from: getBackgroundColor, reason: from getter */
    public int getF344425d() {
        return this.f344425d;
    }

    public View getCapsuleView() {
        return null;
    }

    public int getForegroundColor() {
        return this.f344427f.f302028j.getCurrentTextColor();
    }

    public CharSequence getMainTitle() {
        CharSequence text = this.f344427f.f302028j.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        return text;
    }

    public final TextView getSecurityTipsTextView() {
        TextView singlePageModeActionBarSecurityTipsTv = this.f344427f.f302027i;
        kotlin.jvm.internal.o.f(singlePageModeActionBarSecurityTipsTv, "singlePageModeActionBarSecurityTipsTv");
        return singlePageModeActionBarSecurityTipsTv;
    }

    @Override // rd1.k0
    public void setBackButtonClickListener(View.OnClickListener onClickListener) {
    }

    public void setBackgroundAlpha(double d16) {
        this.f344426e = d16;
        Drawable background = getBackground();
        if (background == null) {
            super.setBackgroundColor(this.f344425d);
            background = getBackground();
        }
        kotlin.jvm.internal.o.d(background);
        background.setAlpha((int) (255 * d16));
    }

    @Override // android.view.View, rd1.k0
    public void setBackgroundColor(int i16) {
        this.f344425d = i16;
        super.setBackgroundColor(i16);
        setBackgroundAlpha(this.f344426e);
    }

    @Override // rd1.k0
    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.f344427f.f302020b.setOnClickListener(onClickListener);
    }

    @Override // rd1.k0
    public void setForegroundColor(int i16) {
        this.f344427f.f302028j.setTextColor(i16);
    }

    @Override // rd1.k0
    public void setForegroundStyle(String str) {
    }

    public final void setForwardOnClickListener(View.OnClickListener onClickListener) {
        this.f344427f.f302022d.setOnClickListener(onClickListener);
    }

    public final void setForwardText(String forwardText) {
        kotlin.jvm.internal.o.g(forwardText, "forwardText");
        this.f344427f.f302023e.setText(forwardText);
    }

    @Override // rd1.k0
    public void setLoadingIconVisibility(boolean z16) {
    }

    @Override // rd1.k0
    public void setMainTitle(CharSequence charSequence) {
        this.f344427f.f302028j.setText(charSequence);
    }

    @Override // rd1.k0
    public void setNavHidden(boolean z16) {
    }

    public void setOptionButtonClickListener(View.OnClickListener onClickListener) {
        this.f344427f.f302024f.setOnClickListener(onClickListener);
    }

    public final void setSecurityTipsTitle(String title) {
        kotlin.jvm.internal.o.g(title, "title");
        this.f344427f.f302027i.setText(title);
    }

    public final void setSecurityTipsTitleColor(int i16) {
        this.f344427f.f302027i.setTextColor(i16);
    }
}
