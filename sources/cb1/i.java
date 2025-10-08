package cb1;

import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandCapsuleFrameLayoutWithHotspot;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandCapsuleHomeButton;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandTranslateLayout;

/* loaded from: classes8.dex */
public final class i extends AppBrandCapsuleFrameLayoutWithHotspot implements q0, ma5.a {

    /* renamed from: i */
    public int f21552i;

    /* renamed from: m */
    public final AppBrandOptionButton f21553m;

    /* renamed from: n */
    public final AppBrandCapsuleHomeButton f21554n;

    /* renamed from: o */
    public final ConstraintLayout f21555o;

    /* renamed from: p */
    public final int f21556p;

    /* renamed from: q */
    public final View f21557q;

    /* renamed from: r */
    public final TextView f21558r;

    /* renamed from: s */
    public final ViewStub f21559s;

    /* renamed from: t */
    public AppBrandTranslateLayout f21560t;

    /* renamed from: u */
    public boolean f21561u;

    public i(Context context) {
        super(context);
        this.f21552i = 0;
        this.f21561u = false;
        LayoutInflater.from(context).inflate(R.layout.eg, (ViewGroup) this, true);
        AppBrandOptionButton appBrandOptionButton = (AppBrandOptionButton) findViewById(R.id.go);
        this.f21553m = appBrandOptionButton;
        AppBrandCapsuleHomeButton appBrandCapsuleHomeButton = (AppBrandCapsuleHomeButton) findViewById(R.id.gn);
        this.f21554n = appBrandCapsuleHomeButton;
        this.f21555o = (ConstraintLayout) findViewById(R.id.gk);
        this.f21557q = findViewById(R.id.gm);
        this.f21558r = (TextView) findViewById(R.id.e5d);
        this.f21559s = (ViewStub) findViewById(R.id.f91);
        appBrandOptionButton.setAccessibilityLabel(getContext().getString(R.string.iq));
        appBrandCapsuleHomeButton.setAccessibilityLabel(getContext().getString(R.string.im));
        this.f21556p = context.getResources().getDimensionPixelSize(R.dimen.m8);
    }

    private void setTranslateLayoutStyleColor(int i16) {
        AppBrandTranslateLayout appBrandTranslateLayout = this.f21560t;
        if (appBrandTranslateLayout != null) {
            appBrandTranslateLayout.setStyleColor(i16);
        }
    }

    public View getCapsuleContentAreaView() {
        return this.f21555o;
    }

    public AppBrandCapsuleHomeButton getCapsuleHomeButton() {
        return this.f21554n;
    }

    public AppBrandOptionButton getOptionBtn() {
        return this.f21553m;
    }

    public AppBrandTranslateLayout getTranslateLayout() {
        if (this.f21560t == null) {
            AppBrandTranslateLayout appBrandTranslateLayout = (AppBrandTranslateLayout) this.f21559s.inflate().findViewById(R.id.f91);
            this.f21560t = appBrandTranslateLayout;
            appBrandTranslateLayout.setDivider(findViewById(R.id.emv));
            this.f21560t.setStyleColor(this.f21552i);
        }
        return this.f21560t;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        draw(canvas);
        return true;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i16, int i17, int i18, int i19) {
        if (view.getId() == R.id.gk) {
            view.getLayoutParams().height = this.f21556p;
        }
        super.measureChildWithMargins(view, i16, i17, i18, i19);
    }

    public void setCapsuleContentAreaMarginEnd(int i16) {
        ViewGroup.LayoutParams layoutParams = getCapsuleContentAreaView().getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.getMarginEnd() == i16 && marginLayoutParams.rightMargin == i16) {
                return;
            }
            marginLayoutParams.rightMargin = i16;
            marginLayoutParams.setMarginEnd(i16);
            getCapsuleContentAreaView().setLayoutParams(marginLayoutParams);
        }
    }

    public void setHomeButtonOnClickListener(View.OnClickListener onClickListener) {
        this.f21554n.setOnClickListener(onClickListener);
    }

    public void setOptionButtonOnClickListener(View.OnClickListener onClickListener) {
        this.f21553m.setOnClickListener(onClickListener);
    }

    public void setStyleColor(int i16) {
        if (i16 == this.f21552i) {
            return;
        }
        AppBrandCapsuleHomeButton appBrandCapsuleHomeButton = this.f21554n;
        AppBrandOptionButton appBrandOptionButton = this.f21553m;
        TextView textView = this.f21558r;
        View view = this.f21557q;
        ConstraintLayout constraintLayout = this.f21555o;
        if (i16 == -1) {
            this.f21552i = -1;
            view.setBackgroundResource(R.color.cs);
            textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.ov));
            if (this.f21561u) {
                constraintLayout.setBackgroundResource(R.drawable.yk);
            } else {
                constraintLayout.setBackgroundResource(R.drawable.cl);
            }
            appBrandOptionButton.setColor(-1);
            appBrandCapsuleHomeButton.setColor(-1);
            setTranslateLayoutStyleColor(-1);
            return;
        }
        this.f21552i = -16777216;
        view.setBackgroundResource(R.color.ct);
        textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.afd));
        if (this.f21561u) {
            constraintLayout.setBackgroundResource(R.drawable.aen);
        } else {
            constraintLayout.setBackgroundResource(R.drawable.cm);
        }
        appBrandOptionButton.setColor(-16777216);
        appBrandCapsuleHomeButton.setColor(-16777216);
        setTranslateLayoutStyleColor(-16777216);
    }
}
