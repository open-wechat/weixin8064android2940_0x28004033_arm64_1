package hl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final View f262478a;

    /* renamed from: b, reason: collision with root package name */
    public NestedScrollView f262479b;

    /* renamed from: c, reason: collision with root package name */
    public WeImageView f262480c;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f262481d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f262482e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f262483f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f262484g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f262485h;

    /* renamed from: i, reason: collision with root package name */
    public SpeechInputLayout f262486i;

    /* renamed from: j, reason: collision with root package name */
    public WeButton f262487j;

    /* renamed from: k, reason: collision with root package name */
    public LinearLayout f262488k;

    /* renamed from: l, reason: collision with root package name */
    public CheckBox f262489l;

    /* renamed from: m, reason: collision with root package name */
    public WeButton f262490m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f262491n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f262492o;

    /* renamed from: p, reason: collision with root package name */
    public WeButton f262493p;

    /* renamed from: q, reason: collision with root package name */
    public MMEditText f262494q;

    /* renamed from: r, reason: collision with root package name */
    public WxRecyclerView f262495r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f262496s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f262497t;

    /* renamed from: u, reason: collision with root package name */
    public RelativeLayout f262498u;

    public b(View view) {
        this.f262478a = view;
    }

    public WeButton a() {
        if (this.f262490m == null) {
            this.f262490m = (WeButton) this.f262478a.findViewById(R.id.b08);
        }
        return this.f262490m;
    }

    public WxRecyclerView b() {
        if (this.f262495r == null) {
            this.f262495r = (WxRecyclerView) this.f262478a.findViewById(R.id.soz);
        }
        return this.f262495r;
    }

    public NestedScrollView c() {
        if (this.f262479b == null) {
            this.f262479b = (NestedScrollView) this.f262478a.findViewById(R.id.f40577sp0);
        }
        return this.f262479b;
    }

    public LinearLayout d() {
        if (this.f262497t == null) {
            this.f262497t = (LinearLayout) this.f262478a.findViewById(R.id.sso);
        }
        return this.f262497t;
    }

    public MMEditText e() {
        if (this.f262494q == null) {
            this.f262494q = (MMEditText) this.f262478a.findViewById(R.id.stv);
        }
        return this.f262494q;
    }

    public WeImageView f() {
        if (this.f262481d == null) {
            this.f262481d = (WeImageView) this.f262478a.findViewById(R.id.t_h);
        }
        return this.f262481d;
    }

    public LinearLayout g() {
        if (this.f262488k == null) {
            this.f262488k = (LinearLayout) this.f262478a.findViewById(R.id.tbx);
        }
        return this.f262488k;
    }

    public RelativeLayout h() {
        if (this.f262498u == null) {
            this.f262498u = (RelativeLayout) this.f262478a.findViewById(R.id.thj);
        }
        return this.f262498u;
    }

    public WeButton i() {
        if (this.f262487j == null) {
            this.f262487j = (WeButton) this.f262478a.findViewById(R.id.mlf);
        }
        return this.f262487j;
    }

    public SpeechInputLayout j() {
        if (this.f262486i == null) {
            this.f262486i = (SpeechInputLayout) this.f262478a.findViewById(R.id.f43285ty0);
        }
        return this.f262486i;
    }

    public FrameLayout k() {
        if (this.f262484g == null) {
            this.f262484g = (FrameLayout) this.f262478a.findViewById(R.id.f43286ty1);
        }
        return this.f262484g;
    }

    public TextView l() {
        if (this.f262496s == null) {
            this.f262496s = (TextView) this.f262478a.findViewById(R.id.oqh);
        }
        return this.f262496s;
    }
}
