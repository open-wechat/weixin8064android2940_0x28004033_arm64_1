package s72;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveConfettiView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.g21;
import wq4.v61;

/* loaded from: classes3.dex */
public final class r extends u42.c implements u42.h {

    /* renamed from: e, reason: collision with root package name */
    public boolean f353267e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f353268f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f353269g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f353270h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageView f353271i;

    /* renamed from: m, reason: collision with root package name */
    public FinderLiveConfettiView f353272m;

    /* renamed from: n, reason: collision with root package name */
    public String f353273n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353273n = "";
    }

    @Override // u42.c
    public void C3() {
        c75.s0 s0Var = this.f369882d.f369890i;
        ViewGroup viewGroup = s0Var != null ? (ViewGroup) s0Var.n(R.id.djy) : null;
        this.f353268f = viewGroup;
        this.f353269g = viewGroup != null ? (ViewGroup) viewGroup.findViewById(R.id.f40849dk2) : null;
        ViewGroup viewGroup2 = this.f353268f;
        this.f353272m = viewGroup2 != null ? (FinderLiveConfettiView) viewGroup2.findViewById(R.id.djz) : null;
        ViewGroup viewGroup3 = this.f353269g;
        this.f353270h = viewGroup3 != null ? (TextView) viewGroup3.findViewById(R.id.f40847dk0) : null;
        ViewGroup viewGroup4 = this.f353269g;
        this.f353271i = viewGroup4 != null ? (WeImageView) viewGroup4.findViewById(R.id.f40848dk1) : null;
    }

    @Override // u42.c
    public void D3() {
        b2 b2Var = (b2) A3(b2.class);
        boolean z16 = b2Var != null ? b2Var.f352809i : false;
        this.f353267e = z16;
        if (!z16) {
            FinderLiveConfettiView finderLiveConfettiView = this.f353272m;
            if (finderLiveConfettiView != null) {
                finderLiveConfettiView.setVisibility(8);
            }
            ViewGroup viewGroup = this.f353269g;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        FinderLiveConfettiView finderLiveConfettiView2 = this.f353272m;
        if (finderLiveConfettiView2 != null) {
            finderLiveConfettiView2.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.f353269g;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        kotlinx.coroutines.x0 x0Var = this.f369882d.f369888g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new n(this, null), 3, null);
        }
    }

    @Override // u42.c
    public void I3() {
        this.f353273n = "";
        ViewGroup viewGroup = this.f353269g;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        FinderLiveConfettiView finderLiveConfettiView = this.f353272m;
        if (finderLiveConfettiView != null) {
            finderLiveConfettiView.setVisibility(8);
        }
        FinderLiveConfettiView finderLiveConfettiView2 = this.f353272m;
        if (finderLiveConfettiView2 != null) {
            finderLiveConfettiView2.e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M3() {
        /*
            r9 = this;
            java.lang.Class<s72.l> r0 = s72.l.class
            u42.c r0 = r9.A3(r0)
            s72.l r0 = (s72.l) r0
            r1 = 0
            if (r0 == 0) goto Le
            zd2.n0 r0 = r0.f353089g
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L14
            java.util.List r2 = r0.f443948b
            goto L15
        L14:
            r2 = r1
        L15:
            r3 = 0
            if (r0 == 0) goto L1e
            boolean r0 = r0.f443947a
            r4 = 1
            if (r0 != r4) goto L1e
            goto L1f
        L1e:
            r4 = r3
        L1f:
            if (r2 == 0) goto L25
            int r3 = r2.size()
        L25:
            if (r3 <= 0) goto L3d
            if (r4 != 0) goto L2a
            goto L3d
        L2a:
            u42.g r0 = r9.f369882d
            kotlinx.coroutines.x0 r3 = r0.f369888g
            if (r3 == 0) goto L3d
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293216c
            r5 = 0
            s72.o r6 = new s72.o
            r6.<init>(r2, r9, r1)
            r7 = 2
            r8 = 0
            kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.r.M3():void");
    }

    public final void N3(boolean z16) {
        Float fValueOf;
        kotlinx.coroutines.x0 x0Var;
        ViewGroup viewGroup;
        zd2.n0 n0Var;
        TextView textView;
        Context context;
        if (this.f353267e) {
            l lVar = (l) A3(l.class);
            Long lValueOf = lVar != null ? Long.valueOf(lVar.f353091i) : null;
            ViewGroup viewGroup2 = this.f353268f;
            if (viewGroup2 == null || (context = viewGroup2.getContext()) == null) {
                fValueOf = null;
            } else {
                Object systemService = context.getSystemService("window");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                if (defaultDisplay != null) {
                    defaultDisplay.getMetrics(displayMetrics);
                }
                fValueOf = Float.valueOf((12.0f * displayMetrics.density) / context.getResources().getDisplayMetrics().density);
            }
            if (fValueOf != null && (textView = this.f353270h) != null) {
                textView.setTextSize(1, fValueOf.floatValue());
            }
            TextView textView2 = this.f353270h;
            if (textView2 != null) {
                textView2.setText(lValueOf != null ? md2.k4.f304092a.T(lValueOf.longValue(), 4) : null);
            }
            String str = (lVar == null || (n0Var = lVar.f353089g) == null) ? null : n0Var.f443949c;
            com.tencent.mm.sdk.platformtools.m2.j("LiveConvertCheerUIController", "updateCheerIcon:  " + z16 + ", " + str + ", " + this.f353273n, null);
            if (!kotlin.jvm.internal.o.b(str, this.f353273n) || z16) {
                ViewGroup viewGroup3 = this.f353268f;
                Context context2 = viewGroup3 != null ? viewGroup3.getContext() : null;
                if (context2 != null && (x0Var = this.f369882d.f369888g) != null) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new q(context2, str, this, null), 3, null);
                }
            }
            long j16 = lVar != null ? lVar.f353092m : 0L;
            FinderLiveConfettiView finderLiveConfettiView = this.f353272m;
            if (finderLiveConfettiView != null) {
                finderLiveConfettiView.f111116n += j16;
            }
            ViewGroup viewGroup4 = this.f353269g;
            if ((viewGroup4 != null && viewGroup4.getVisibility() == 0) || (viewGroup = this.f353269g) == null) {
                return;
            }
            viewGroup.setVisibility(0);
        }
    }

    @Override // u42.h
    public void onLiveMsg(g21 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        M3();
        N3(false);
    }

    @Override // u42.h
    public void onLiveStart(v61 v61Var) {
        M3();
        N3(true);
    }
}
