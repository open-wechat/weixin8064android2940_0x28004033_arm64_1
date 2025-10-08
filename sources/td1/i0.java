package td1;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes8.dex */
public class i0 extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f363651d;

    /* renamed from: e, reason: collision with root package name */
    public int f363652e;

    /* renamed from: f, reason: collision with root package name */
    public int f363653f;

    /* renamed from: g, reason: collision with root package name */
    public int f363654g;

    /* renamed from: h, reason: collision with root package name */
    public int f363655h;

    /* renamed from: i, reason: collision with root package name */
    public int f363656i;

    /* renamed from: m, reason: collision with root package name */
    public WeImageView f363657m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f363658n;

    public i0(Context context) {
        super(context);
        setOrientation(0);
        setOrientation(1);
        setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
    }

    public void a() {
        if (this.f363658n.getTextSize() > 0.0f) {
            DragFeatureView.F = Math.min(DragFeatureView.F, this.f363658n.getTextSize());
            if (this.f363658n.getTextSize() <= DragFeatureView.F || Build.VERSION.SDK_INT < 26) {
                return;
            }
            this.f363658n.setAutoSizeTextTypeUniformWithConfiguration(1, (int) DragFeatureView.F, 1, 0);
        }
    }

    public void b(boolean z16) {
        this.f363657m.setImageResource(z16 ? this.f363652e : this.f363651d);
        setBackgroundResource(z16 ? this.f363656i : this.f363655h);
        this.f363658n.setText(z16 ? this.f363654g : this.f363653f);
    }

    public void c(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f363651d = i16;
        this.f363652e = i17;
        this.f363653f = i18;
        this.f363654g = i19;
        this.f363655h = i26;
        this.f363656i = i27;
        setBackgroundResource(i26);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        addView(relativeLayout, layoutParams);
        WeImageView weImageView = new WeImageView(getContext());
        weImageView.setImageResource(i16);
        weImageView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = (int) (is4.a.f(getContext(), R.dimen.f36518cz) * k.a(getContext()));
        layoutParams2.height = (int) (is4.a.f(getContext(), R.dimen.f36518cz) * k.a(getContext()));
        layoutParams2.addRule(12);
        layoutParams2.addRule(14);
        weImageView.setIconColor(-1);
        weImageView.setLayoutParams(layoutParams2);
        this.f363657m = weImageView;
        relativeLayout.addView(weImageView);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        relativeLayout2.setPadding(is4.a.b(getContext(), 4), 0, is4.a.b(getContext(), 4), is4.a.b(getContext(), 4));
        addView(relativeLayout2, layoutParams3);
        TextView textView = new TextView(getContext());
        textView.setText(i18);
        textView.setTextSize(1, k.a(getContext()) * 12.0f);
        textView.setTextColor(getContext().getResources().getColor(R.color.f36366ab0));
        textView.setPadding(0, is4.a.b(getContext(), 2), 0, 0);
        textView.setGravity(49);
        if (Build.VERSION.SDK_INT >= 26) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(1, (int) (k.a(getContext()) * 12.0f), 1, 1);
        }
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f363658n = textView;
        relativeLayout2.addView(textView);
    }
}
