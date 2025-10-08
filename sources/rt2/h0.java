package rt2;

import android.os.Bundle;
import android.os.Vibrator;
import android.view.GestureDetector;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.gallery.view.AlbumScrollBarContainer;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.s2;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class h0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final String f349442f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f349443g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f349444h;

    /* renamed from: i, reason: collision with root package name */
    public final int f349445i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f349446m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f349447n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f349448o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f349449p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f349450q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f349451r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f349452s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f349453t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f349454u;

    /* renamed from: v, reason: collision with root package name */
    public final float f349455v;

    /* renamed from: w, reason: collision with root package name */
    public final long f349456w;

    /* renamed from: x, reason: collision with root package name */
    public st2.z f349457x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f349458y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f349459z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349442f = "MicroMsg.AlbumScrollBarUIC";
        this.f349445i = 2;
        this.f349446m = oh5.h.a(new d0(this));
        this.f349447n = oh5.h.a(new c0(this));
        this.f349448o = oh5.h.a(new b0(this));
        this.f349449p = oh5.h.a(new f0(activity));
        this.f349450q = oh5.h.a(new t(activity));
        this.f349451r = oh5.h.a(new g0(activity));
        this.f349452s = oh5.h.a(new s(this));
        this.f349453t = oh5.h.a(new r(this));
        this.f349454u = oh5.h.a(new y(activity, this));
        this.f349455v = 1.0f;
        this.f349456w = 50L;
        this.f349459z = oh5.h.a(new e0(this));
    }

    public static final void L3(h0 h0Var) {
        if (h0Var.f349444h) {
            h0Var.f349444h = false;
            m2.j(h0Var.f349442f, "scrollbar: event come, notifyModeChanged --> FULL_SCREEN_FOCUS", null);
            AppCompatActivity activity = h0Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            n0 n0Var = (n0) d05.z.f207384a.a(activity).e(n0.class);
            if (n0Var != null) {
                n0Var.L3(s2.FULL_SCREEN_FOCUS);
            }
        }
    }

    @Override // rt2.c
    public void K3(s2 oldMode, s2 newMode) {
        kotlin.jvm.internal.o.g(oldMode, "oldMode");
        kotlin.jvm.internal.o.g(newMode, "newMode");
        StringBuilder sb6 = new StringBuilder("onSelectModeChanged: oldMode=");
        sb6.append(oldMode);
        sb6.append(", newMode=");
        sb6.append(newMode);
        sb6.append(", scrollBarFocusing=");
        sb6.append(O3().getF130265e() == s2.FULL_SCREEN_FOCUS);
        sb6.append(", scrollBarDragging=");
        sb6.append(this.f349443g);
        m2.j(this.f349442f, sb6.toString(), null);
        if (oldMode == newMode) {
            return;
        }
        if (newMode == s2.NORMAL) {
            this.f349443g = false;
        } else {
            S3();
            N3(true);
        }
    }

    public final void M3() {
        if (this.f349457x != null) {
            P3().removeCallbacks(this.f349457x);
            this.f349457x = null;
            P3().getVisibility();
        }
    }

    public final void N3(boolean z16) {
        Vibrator vibrator;
        s2 s2Var = s2.FULL_SCREEN_FOCUS;
        s2 s2Var2 = s2.NORMAL;
        s2 s2Var3 = z16 ? s2Var : s2Var2;
        Objects.toString(O3().getF130265e());
        s2Var3.toString();
        if (O3().getF130265e() != s2Var3) {
            if (z16 && (vibrator = (Vibrator) ((oh5.n) this.f349451r).getValue()) != null) {
                vibrator.vibrate(this.f349456w);
            }
            String str = "refreshScrollBarMode: oldMode=" + O3().getF130265e() + ", newMode=" + s2Var3;
            String str2 = this.f349442f;
            m2.j(str2, str, null);
            if (O3().getF130265e() == s2Var3) {
                m2.j(str2, "refreshScrollBarMode: same mode, skip", null);
                return;
            }
            if (s2Var3 == s2Var2) {
                tt2.d.a(O3(), s2Var2, 500L, null, null, 4, null);
                return;
            }
            float translationY = P3().getTranslationY();
            float fA = Q3().a(((TouchableGalleryScrollBar) O3()).c(Q3().b(), s2Var3)) - translationY;
            if (this.f349443g) {
                tt2.d.a(O3(), s2Var, 100L, null, null, 4, null);
            } else {
                ((TouchableGalleryScrollBar) O3()).b(s2Var, 100L, new a0(this, translationY, fA), null);
            }
        }
    }

    public final tt2.d O3() {
        return (tt2.d) ((oh5.n) this.f349448o).getValue();
    }

    public final AlbumScrollBarContainer P3() {
        Object value = ((oh5.n) this.f349447n).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (AlbumScrollBarContainer) value;
    }

    public final st2.t Q3() {
        return (st2.t) ((oh5.n) this.f349446m).getValue();
    }

    public final void R3(long j16) {
        if (P3().getVisibility() == 0) {
            this.f349457x = new st2.z(P3(), Q3(), 0L, 0L, new z(this), null, 44, null);
            P3().postDelayed(this.f349457x, j16);
        }
    }

    public final void S3() {
        if (P3().getVisibility() != 0) {
            N3(false);
            new st2.j(P3(), true, 0L, null, 12, null).run();
            st2.t tVarQ3 = Q3();
            int iB = tVarQ3.b();
            TouchableGalleryScrollBar touchableGalleryScrollBar = (TouchableGalleryScrollBar) tVarQ3.f358928b;
            P3().setTranslationY(tVarQ3.a(touchableGalleryScrollBar.c(iB, touchableGalleryScrollBar.f130265e)));
            m2.j(this.f349442f, "showScrollBar: ", null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        n0 n0Var = (n0) d05.z.f207384a.a(activity).e(n0.class);
        if (n0Var != null) {
            n0.N3(n0Var, this, 0, 2, null);
        }
        I3().f(new w(this));
        I3().P(new x(this));
        P3().setOnTouchListener(new u(this, new GestureDetector(getContext(), new v(this)), new kotlin.jvm.internal.e0()));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        st2.z zVar = this.f349457x;
        if (zVar != null) {
            zVar.f358953g = null;
            zVar.f358954h = null;
        }
        P3().removeCallbacks(this.f349457x);
    }
}
