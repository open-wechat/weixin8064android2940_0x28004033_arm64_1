package fu4;

import android.app.Activity;
import com.tencent.mm.ui.MMActivity;
import oh5.f0;
import ph5.z;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.k0;
import yt4.n0;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f233696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f233697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f233698f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f233699g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Activity f233700h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16, h0 h0Var, g0 g0Var, di5.l lVar, Activity activity) {
        super(0);
        this.f233696d = z16;
        this.f233697e = h0Var;
        this.f233698f = g0Var;
        this.f233699g = lVar;
        this.f233700h = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        g0 g0Var = this.f233698f;
        h0 h0Var = this.f233697e;
        boolean z16 = this.f233696d;
        if (z16) {
            eu4.h.f224079a.a(202L, Long.valueOf(h0Var.f439633e), Long.valueOf(g0Var.f439617e), Boolean.TRUE);
        }
        ((e1) ((n0) bv4.n0.c(n0.class))).ob(h0Var.f439632d, g0Var.f439616d, z16);
        f0 f0Var2 = f0.f319900a;
        di5.l lVar = this.f233699g;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            t tVar = t.f233727a;
            String str = h0Var.f439632d;
            Activity activity = this.f233700h;
            if (z16) {
                if (activity instanceof MMActivity) {
                    ((MMActivity) activity).onBusinessPermissionGranted(str);
                } else if (activity instanceof k0) {
                    ((k0) activity).onBusinessPermissionGranted(str);
                } else if (!z.E(t.f233729c, activity.getClass().getSimpleName())) {
                    activity.finish();
                    activity.overridePendingTransition(0, 0);
                    ah0.v.T(50L, new i(activity));
                }
            } else if (activity instanceof MMActivity) {
                ((MMActivity) activity).onBusinessPermissionDenied(str);
            } else if (activity instanceof k0) {
                ((k0) activity).onBusinessPermissionDenied(str);
            } else {
                String[] strArr = t.f233729c;
                if (!z.E(strArr, activity.getClass().getSimpleName())) {
                    activity.finish();
                } else if (!z.E(strArr, activity.getClass().getSimpleName()) && (activity instanceof MMActivity)) {
                    ((MMActivity) activity).onBusinessPermissionDenied(str);
                }
            }
        }
        return f0Var2;
    }
}
