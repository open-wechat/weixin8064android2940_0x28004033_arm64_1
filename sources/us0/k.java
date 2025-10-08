package us0;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.n3;

/* loaded from: classes3.dex */
public final class k extends UIComponent {
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f375295d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f375296e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f375297f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f375298g;

    /* renamed from: h, reason: collision with root package name */
    public n3 f375299h;

    /* renamed from: i, reason: collision with root package name */
    public int f375300i;

    /* renamed from: m, reason: collision with root package name */
    public int f375301m;

    /* renamed from: n, reason: collision with root package name */
    public int f375302n;

    /* renamed from: o, reason: collision with root package name */
    public int f375303o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f375304p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f375305q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f375306r;

    /* renamed from: s, reason: collision with root package name */
    public View.OnTouchListener f375307s;

    /* renamed from: t, reason: collision with root package name */
    public GestureDetector f375308t;

    /* renamed from: u, reason: collision with root package name */
    public VelocityTracker f375309u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f375310v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f375311w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f375312x;

    /* renamed from: y, reason: collision with root package name */
    public float f375313y;

    /* renamed from: z, reason: collision with root package name */
    public int f375314z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f375295d = oh5.h.a(new d(this));
        this.f375296e = oh5.h.a(new a(this));
        this.f375297f = oh5.h.a(new j(this));
        this.f375298g = oh5.h.a(new i(this));
        this.f375313y = 1.0f;
    }

    public final View B3() {
        Object value = ((oh5.n) this.f375296e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View C3() {
        Object value = ((oh5.n) this.f375295d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View D3() {
        Object value = ((oh5.n) this.f375297f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void E3(boolean z16) {
        int i16;
        m2.j("MicroMsg.Maas.FakeVideoAniUIC", "runExitAni >> " + this.f375305q, null);
        int width = C3().getWidth();
        int height = C3().getHeight();
        int i17 = this.f375302n;
        if (i17 != 0 && (i16 = this.f375303o) != 0) {
            height = (int) ((width / i17) * i16);
        }
        n3 n3Var = this.f375299h;
        if (n3Var != null) {
            n3Var.f197277f = width;
            n3Var.f197278g = height;
            n3Var.e(this.f375300i, this.f375301m, i17, this.f375303o);
            if (!(((double) this.f375313y) == 1.0d)) {
                n3 n3Var2 = this.f375299h;
                kotlin.jvm.internal.o.d(n3Var2);
                float f16 = 1;
                n3Var2.f197285n = f16 / this.f375313y;
                if (this.f375314z != 0 || this.A != 0) {
                    int width2 = ((int) ((C3().getWidth() / 2) * (f16 - this.f375313y))) + this.f375314z;
                    int height2 = (int) (((C3().getHeight() / 2) + this.A) - ((height / 2) * this.f375313y));
                    n3 n3Var3 = this.f375299h;
                    kotlin.jvm.internal.o.d(n3Var3);
                    n3Var3.f197286o = width2;
                    n3Var3.f197287p = height2;
                }
            }
            n3Var.d(D3(), B3(), false, new h(this, z16), null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        E3(false);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f375300i = getIntent().getIntExtra("intent_left", 0);
        this.f375301m = getIntent().getIntExtra("intent_top", 0);
        this.f375303o = getIntent().getIntExtra("intent_height", 0);
        this.f375302n = getIntent().getIntExtra("intent_width", 0);
        this.f375304p = getIntent().getBooleanExtra("intent_video_is_preview", false);
        this.f375299h = new n3(getActivity());
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String stringExtra = ((MaasFakeVideoPlayUIC) d05.z.f207384a.a(activity).a(MaasFakeVideoPlayUIC.class)).getIntent().getStringExtra("intent_video_thumb_path");
        if (stringExtra == null) {
            stringExtra = "";
        }
        m2.j("MicroMsg.Maas.FakeVideoAniUIC", "onCreate, " + this.f375304p + ", thumbPath:" + stringExtra, null);
        Object value = ((oh5.n) this.f375298g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ImageView) value).setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(stringExtra, 1.0f));
        m2.j("MicroMsg.Maas.FakeVideoAniUIC", "runEnterAni >> " + this.f375305q, null);
        if (!this.f375305q) {
            this.f375305q = true;
            n3 n3Var = this.f375299h;
            if (n3Var != null) {
                n3Var.e(this.f375300i, this.f375301m, this.f375302n, this.f375303o);
                ViewTreeObserver viewTreeObserver = D3().getViewTreeObserver();
                kotlin.jvm.internal.o.f(viewTreeObserver, "getViewTreeObserver(...)");
                viewTreeObserver.addOnPreDrawListener(new f(this, n3Var));
            }
        }
        if (this.f375304p) {
            return;
        }
        this.f375308t = new GestureDetector(getActivity(), new b(this));
        this.f375307s = new c(this);
        D3().setOnTouchListener(this.f375307s);
    }
}
