package sy3;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.n3;

/* loaded from: classes3.dex */
public final class d0 extends UIComponent {
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f359568d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f359569e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f359570f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f359571g;

    /* renamed from: h, reason: collision with root package name */
    public n3 f359572h;

    /* renamed from: i, reason: collision with root package name */
    public int f359573i;

    /* renamed from: m, reason: collision with root package name */
    public int f359574m;

    /* renamed from: n, reason: collision with root package name */
    public int f359575n;

    /* renamed from: o, reason: collision with root package name */
    public int f359576o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f359577p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f359578q;

    /* renamed from: r, reason: collision with root package name */
    public String f359579r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f359580s;

    /* renamed from: t, reason: collision with root package name */
    public GestureDetector f359581t;

    /* renamed from: u, reason: collision with root package name */
    public VelocityTracker f359582u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f359583v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f359584w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f359585x;

    /* renamed from: y, reason: collision with root package name */
    public float f359586y;

    /* renamed from: z, reason: collision with root package name */
    public int f359587z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359568d = oh5.h.a(new w(this));
        this.f359569e = oh5.h.a(new t(this));
        this.f359570f = oh5.h.a(new c0(this));
        this.f359571g = oh5.h.a(new b0(this));
        this.f359579r = "";
        this.f359586y = 1.0f;
    }

    public static final /* synthetic */ VelocityTracker B3(d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMVelocityTracker$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        VelocityTracker velocityTracker = d0Var.f359582u;
        SnsMethodCalculate.markEndTimeMs("access$getMVelocityTracker$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        return velocityTracker;
    }

    public static final /* synthetic */ View C3(d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getRoot", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        View viewG3 = d0Var.G3();
        SnsMethodCalculate.markEndTimeMs("access$getRoot", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        return viewG3;
    }

    public static final /* synthetic */ boolean D3(d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getScaled$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        boolean z16 = d0Var.f359583v;
        SnsMethodCalculate.markEndTimeMs("access$getScaled$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        return z16;
    }

    public static final /* synthetic */ View E3(d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getVideoContainer", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        View viewJ3 = d0Var.J3();
        SnsMethodCalculate.markEndTimeMs("access$getVideoContainer", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        return viewJ3;
    }

    public static final /* synthetic */ void F3(d0 d0Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$setLongPress$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        d0Var.f359584w = z16;
        SnsMethodCalculate.markEndTimeMs("access$setLongPress$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
    }

    public final View G3() {
        SnsMethodCalculate.markStartTimeMs("getRoot", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        Object value = ((oh5.n) this.f359568d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        SnsMethodCalculate.markEndTimeMs("getRoot", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        return view;
    }

    public final ImageView I3() {
        SnsMethodCalculate.markStartTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        Object value = ((oh5.n) this.f359571g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        SnsMethodCalculate.markEndTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        return imageView;
    }

    public final View J3() {
        SnsMethodCalculate.markStartTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        Object value = ((oh5.n) this.f359570f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        SnsMethodCalculate.markEndTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        return view;
    }

    public final void K3(boolean z16) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("runExitAni", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        m2.j("MicroMsg.SnsFakeVideoAniUIC", "runExitAni >> " + this.f359578q, null);
        int width = G3().getWidth();
        int height = G3().getHeight();
        int i17 = this.f359575n;
        if (i17 != 0 && (i16 = this.f359576o) != 0) {
            height = (int) ((width / i17) * i16);
        }
        n3 n3Var = this.f359572h;
        if (n3Var != null) {
            n3Var.f197277f = width;
            n3Var.f197278g = height;
            n3Var.e(this.f359573i, this.f359574m, i17, this.f359576o);
            if (!(((double) this.f359586y) == 1.0d)) {
                n3 n3Var2 = this.f359572h;
                kotlin.jvm.internal.o.d(n3Var2);
                float f16 = 1;
                n3Var2.f197285n = f16 / this.f359586y;
                if (this.f359587z != 0 || this.A != 0) {
                    int width2 = ((int) ((G3().getWidth() / 2) * (f16 - this.f359586y))) + this.f359587z;
                    int height2 = (int) (((G3().getHeight() / 2) + this.A) - ((height / 2) * this.f359586y));
                    n3 n3Var3 = this.f359572h;
                    kotlin.jvm.internal.o.d(n3Var3);
                    n3Var3.f197286o = width2;
                    n3Var3.f197287p = height2;
                }
            }
            View viewJ3 = J3();
            SnsMethodCalculate.markStartTimeMs("getGalleyBg", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
            Object value = ((oh5.n) this.f359569e).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            SnsMethodCalculate.markEndTimeMs("getGalleyBg", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
            n3Var.d(viewJ3, (View) value, false, new a0(this, z16), null);
        }
        SnsMethodCalculate.markEndTimeMs("runExitAni", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        this.f359573i = getIntent().getIntExtra("intent_left", 0);
        this.f359574m = getIntent().getIntExtra("intent_top", 0);
        this.f359576o = getIntent().getIntExtra("intent_height", 0);
        this.f359575n = getIntent().getIntExtra("intent_width", 0);
        this.f359577p = getIntent().getBooleanExtra("intent_video_is_preview", false);
        String stringExtra = getIntent().getStringExtra("intent_video_thumb_path");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f359579r = stringExtra;
        this.f359572h = new n3(getActivity());
        m2.j("MicroMsg.SnsFakeVideoAniUIC", "thumbPath >> " + this.f359579r, null);
        I3().setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(this.f359579r, 1.0f));
        SnsMethodCalculate.markStartTimeMs("runEnterAni", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        m2.j("MicroMsg.SnsFakeVideoAniUIC", "runEnterAni >> " + this.f359578q, null);
        if (this.f359578q) {
            SnsMethodCalculate.markEndTimeMs("runEnterAni", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        } else {
            this.f359578q = true;
            n3 n3Var = this.f359572h;
            if (n3Var != null) {
                n3Var.e(this.f359573i, this.f359574m, this.f359575n, this.f359576o);
                ViewTreeObserver viewTreeObserver = J3().getViewTreeObserver();
                kotlin.jvm.internal.o.f(viewTreeObserver, "getViewTreeObserver(...)");
                viewTreeObserver.addOnPreDrawListener(new y(this, n3Var));
            }
            SnsMethodCalculate.markEndTimeMs("runEnterAni", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        }
        if (!this.f359577p) {
            this.f359581t = new GestureDetector(getActivity(), new u(this));
            J3().setOnTouchListener(new v(this));
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
    }
}
