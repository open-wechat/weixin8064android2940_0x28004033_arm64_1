package kb2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import g4.d1;
import g4.o1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlinx.coroutines.p1;
import org.json.JSONException;
import qb2.nc;
import tw4.e1;
import zd2.k4;
import zd2.v0;

/* loaded from: classes3.dex */
public final class s extends com.tencent.mm.plugin.finder.live.plugin.i implements View.OnClickListener {
    public float A;

    /* renamed from: p, reason: collision with root package name */
    public final ConstraintLayout f288129p;

    /* renamed from: q, reason: collision with root package name */
    public final ViewGroup f288130q;

    /* renamed from: r, reason: collision with root package name */
    public long f288131r;

    /* renamed from: s, reason: collision with root package name */
    public long f288132s;

    /* renamed from: t, reason: collision with root package name */
    public long f288133t;

    /* renamed from: u, reason: collision with root package name */
    public int f288134u;

    /* renamed from: v, reason: collision with root package name */
    public String f288135v;

    /* renamed from: w, reason: collision with root package name */
    public final jb2.a f288136w;

    /* renamed from: x, reason: collision with root package name */
    public final RelativeLayout f288137x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f288138y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f288139z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ViewGroup root, aj0.c statusMonitor, ConstraintLayout bottomLayout, ViewGroup viewGroup) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(bottomLayout, "bottomLayout");
        this.f288129p = bottomLayout;
        this.f288130q = viewGroup;
        this.f288134u = 1;
        this.f288135v = "";
        this.f288136w = new jb2.f(this);
        FrameLayout frameLayout = (FrameLayout) root.findViewById(R.id.f6a);
        RelativeLayout relativeLayout = (RelativeLayout) root.findViewById(R.id.fpt);
        this.f288137x = relativeLayout;
        this.f288138y = oh5.h.a(new r(root, this));
        this.f288139z = oh5.h.a(new q(root));
        frameLayout.setOnClickListener(this);
        relativeLayout.setOnClickListener(this);
        relativeLayout.setOnTouchListener(new a(this));
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        if (!v0()) {
            ViewGroup.LayoutParams layoutParams2 = root.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = nk.c(root.getContext()) + i16;
        }
        b bVar = new b(this, root, i16);
        WeakHashMap weakHashMap = o1.f235921a;
        d1.u(root, bVar);
        K0(8);
    }

    public static final void s1(s sVar) {
        if (sVar.f288133t > 0) {
            jb2.b.f279031a.a(4, System.currentTimeMillis() - sVar.f288133t);
            sVar.f288133t = 0L;
        }
        sVar.f288132s = System.currentTimeMillis();
        ViewParent parent = sVar.f288137x.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.requestDisallowInterceptTouchEvent(false);
        }
        sVar.x1();
    }

    public static final void t1(s sVar) throws JSONException {
        sVar.getClass();
        sVar.f288133t = System.currentTimeMillis();
        jb2.b.f279031a.a(3, 0L);
        nc ncVar = nc.f334681a;
        yb2.f fVarT = ncVar.t("activeMicHeartBeat");
        if (fVarT != null) {
            m2.j("LoopTask", "stopTaskLoop task: activeMicHeartBeat", null);
            fVarT.f433613d.b();
        }
        yb2.f fVarT2 = ncVar.t("activeMicHeartBeat");
        yb2.e eVar = fVarT2 instanceof yb2.e ? (yb2.e) fVarT2 : null;
        if (eVar != null) {
            eVar.f433611e = false;
            String str = sVar.f288135v;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            eVar.f433612f = str;
        }
        yb2.f fVarT3 = ncVar.t("activeMicHeartBeat");
        if (fVarT3 != null) {
            fVarT3.a(0L);
        }
    }

    @Override // aj0.a
    public void F0(int i16, int i17, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        m2.j("FinderLiveMicIntercomBo", "onRequestPermissionsResult requestCode: " + i16 + " businessCode: " + i17, null);
        if (i17 == hashCode() && i16 == 80) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                m2.j("FinderLiveMicIntercomBo", "onRequestPermissionsResult microphone granted", null);
                return;
            }
            m2.j("FinderLiveMicIntercomBo", "FinderLive request permission " + i16 + " failed", null);
            ViewGroup viewGroup = this.f3734d;
            e1.B(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.hhn), viewGroup.getContext().getResources().getString(R.string.hht), viewGroup.getContext().getResources().getString(R.string.g6z), viewGroup.getContext().getResources().getString(R.string.f46319sg), false, new o(this), p.f288125d);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void I0() {
        if (v1().f297386r) {
            m2.e("FinderLiveMicIntercomBo", "page pause start exit mic", null);
            x1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        if (i16 == 8 && v1().f297386r) {
            v1().b();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            ((k4) P0(k4.class)).f443879m.observe(this, new g(this));
            ((k4) P0(k4.class)).f443880n.observe(this, new h(this));
            ((k4) P0(k4.class)).f443882p.observe(this, new i(this));
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        if (iOrdinal == 191) {
            if (v1().f297386r && kotlin.jvm.internal.o.b(((k4) P0(k4.class)).f443879m.getValue(), Boolean.TRUE)) {
                co.a.makeText(viewGroup.getContext(), R.string.dvf, 0).show();
                m2.e("FinderLiveMicIntercomBo", "receive anchor pause start exit mic", null);
                x1();
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.f288130q;
        ConstraintLayout constraintLayout = this.f288129p;
        if (iOrdinal == 231) {
            jb2.b.f279031a.a(1, 0L);
            this.f288134u = 2;
            viewGroup.setTranslationY(u1());
            K0(0);
            w1(constraintLayout);
            w1(viewGroup2);
            viewGroup.animate().translationY(0.0f).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(null).start();
            return;
        }
        if (iOrdinal != 237) {
            if (iOrdinal == 27 || iOrdinal == 28) {
                K0(8);
                return;
            }
            return;
        }
        if ((bundle != null && bundle.getBoolean("isShow")) || this.f288134u == 1) {
            y1();
            return;
        }
        this.f288134u = 2;
        viewGroup.setTranslationY(0.0f);
        viewGroup.setVisibility(0);
        constraintLayout.setTranslationY(u1());
        constraintLayout.setVisibility(4);
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(u1());
        }
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(4);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        y1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/micintercom/plugin/FinderLiveMicIntercomBottomPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f6a) {
            this.f288134u = 1;
            z1(this.f288129p);
            z1(this.f288130q);
            this.f3734d.animate().translationY(u1()).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new j(this)).start();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/micintercom/plugin/FinderLiveMicIntercomBottomPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final float u1() {
        if (this.A == 0.0f) {
            ConstraintLayout constraintLayout = this.f288129p;
            constraintLayout.getLocationOnScreen(new int[2]);
            this.A = ((nk.b(a3.f181960a).y - r2[1]) + constraintLayout.getHeight()) * 2;
        }
        return this.A;
    }

    public final lb2.s v1() {
        return (lb2.s) this.f288138y.getValue();
    }

    public final void w1(View view) {
        if (view != null) {
            view.animate().translationY(u1()).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new f(view)).start();
        }
    }

    public final void x1() {
        m2.j("FinderLiveMicIntercomBo", "hideWindow", null);
        v1().b();
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            v0Var.R().enableMixExternalAudioFrame(false, false);
        }
        ei0.v0 v0Var2 = nc.f334685c;
        if (v0Var2 != null) {
            v0Var2.Z(true);
        }
        ei0.v0 v0Var3 = nc.f334685c;
        if (v0Var3 != null) {
            v0Var3.x0(false);
        }
        yb2.f fVarT = ncVar.t("activeMicHeartBeat");
        if (fVarT != null) {
            m2.j("LoopTask", "stopTaskLoop task: activeMicHeartBeat", null);
            fVarT.f433613d.b();
        }
        yb2.f fVarT2 = ncVar.t("activeMicHeartBeat");
        yb2.e eVar = fVarT2 instanceof yb2.e ? (yb2.e) fVarT2 : null;
        if (eVar != null) {
            eVar.f433611e = true;
        }
        yb2.f fVarT3 = ncVar.t("activeMicHeartBeat");
        if (fVarT3 != null) {
            fVarT3.a(0L);
        }
        String str = this.f288135v;
        if (str == null || str.length() == 0) {
            return;
        }
        ld2.u.n(this, p1.f293216c, null, new e(this, null), 2, null);
    }

    public final void y1() {
        ConstraintLayout constraintLayout = this.f288129p;
        constraintLayout.setVisibility(0);
        constraintLayout.setTranslationY(0.0f);
        ViewGroup viewGroup = this.f288130q;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        if (viewGroup != null) {
            viewGroup.setTranslationY(0.0f);
        }
        ViewGroup viewGroup2 = this.f3734d;
        viewGroup2.setVisibility(8);
        viewGroup2.setTranslationY(u1());
        this.f288134u = 1;
    }

    public final void z1(View view) {
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/micintercom/plugin/FinderLiveMicIntercomBottomPlugin", "showBottomLayout", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/micintercom/plugin/FinderLiveMicIntercomBottomPlugin", "showBottomLayout", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setTranslationY(u1());
            view.animate().translationY(0.0f).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(null).start();
        }
    }
}
