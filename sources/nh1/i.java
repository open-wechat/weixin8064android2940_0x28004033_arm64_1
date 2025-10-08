package nh1;

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.g0;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f311470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f311471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f311472f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f311473g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f311474h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Activity f311475i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f311476m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f311477n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(f0 f0Var, LinearLayout linearLayout, MMSwitchBtn mMSwitchBtn, g0 g0Var, TextView textView, Activity activity, MMSwitchBtn mMSwitchBtn2, MMSwitchBtn mMSwitchBtn3) {
        super(0);
        this.f311470d = f0Var;
        this.f311471e = linearLayout;
        this.f311472f = mMSwitchBtn;
        this.f311473g = g0Var;
        this.f311474h = textView;
        this.f311475i = activity;
        this.f311476m = mMSwitchBtn2;
        this.f311477n = mMSwitchBtn3;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f311470d;
        int i16 = f0Var.f292775d & 1;
        MMSwitchBtn mMSwitchBtn = this.f311472f;
        LinearLayout linearLayout = this.f311471e;
        if (i16 != 0) {
            linearLayout.setVisibility(0);
            mMSwitchBtn.setCheck(true);
        } else {
            linearLayout.setVisibility(8);
            mMSwitchBtn.setCheck(false);
        }
        g0 g0Var = this.f311473g;
        long j16 = g0Var.f292780d;
        TextView textView = this.f311474h;
        if (j16 > 0) {
            textView.setVisibility(0);
            textView.setText(this.f311475i.getString(R.string.mxx, yg1.s.a(g0Var.f292780d)));
        } else {
            textView.setVisibility(8);
        }
        this.f311476m.setCheck((f0Var.f292775d & 2) != 0);
        this.f311477n.setCheck((f0Var.f292775d & 4) != 0);
        return oh5.f0.f319900a;
    }
}
