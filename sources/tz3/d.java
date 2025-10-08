package tz3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class d extends i1 {

    /* renamed from: h2, reason: collision with root package name */
    public final Context f368324h2;

    /* renamed from: i2, reason: collision with root package name */
    public int f368325i2;

    /* renamed from: j2, reason: collision with root package name */
    public w64.p f368326j2;

    /* renamed from: k2, reason: collision with root package name */
    public nz3.p f368327k2;

    /* renamed from: l2, reason: collision with root package name */
    public View.OnLongClickListener f368328l2;

    /* renamed from: m2, reason: collision with root package name */
    public FlexibleVideoView f368329m2;

    /* renamed from: n2, reason: collision with root package name */
    public q84 f368330n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context, 1, true);
        kotlin.jvm.internal.o.g(context, "context");
        this.f368324h2 = context;
        n(false);
        this.M1 = true;
        this.L1 = true;
        LinearLayout linearLayout = this.S;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            this.S.removeAllViews();
            this.S.setGravity(17);
            View viewInflate = LayoutInflater.from(this.f198460h).inflate(R.layout.f45302by3, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.odb);
            textView.setText("\u89c6\u9891Debug\u9762\u677f");
            textView.setGravity(81);
            if (this.V1) {
                textView.setTextColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_8));
            }
            this.S.addView(viewInflate, -1, -2);
        }
        this.f198461i = a.f368312d;
        this.f198469q = new b(this);
    }

    @Override // com.tencent.mm.ui.widget.dialog.i1
    public void u() {
        SnsMethodCalculate.markStartTimeMs("tryShow", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        Window window = this.f198459g.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        super.u();
        SnsMethodCalculate.markEndTimeMs("tryShow", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
    }
}
