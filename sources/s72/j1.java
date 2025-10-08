package s72;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.pa;
import pp2.k9;

/* loaded from: classes3.dex */
public final class j1 extends u42.c implements u42.h, v42.c {

    /* renamed from: e */
    public final String f353030e;

    /* renamed from: f */
    public boolean f353031f;

    /* renamed from: g */
    public int f353032g;

    /* renamed from: h */
    public int f353033h;

    /* renamed from: i */
    public com.tencent.mm.ui.tools.z3 f353034i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353030e = "LiveConvertLiveRoomViewController";
    }

    /* JADX WARN: Removed duplicated region for block: B:478:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x048e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M3(c75.s0 r51, android.view.ViewGroup r52, sf2.f1 r53) {
        /*
            Method dump skipped, instructions count: 1226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.j1.M3(c75.s0, android.view.ViewGroup, sf2.f1):void");
    }

    public void N3(c75.s0 holder, boolean z16) {
        Window window;
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.itemView;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(R.id.fq1);
            if (viewFindViewById != null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f353030e, "pluginLayout:" + viewFindViewById.hashCode() + " exitLiveRoomInFeed, stopped:" + z16, null);
                FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = viewFindViewById instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) viewFindViewById : null;
                if (finderLiveVisitorPluginLayout == null) {
                    return;
                }
                Context context = viewGroup.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null ? activity.isFinishing() : false) {
                    finderLiveVisitorPluginLayout.checkMiniWindow();
                }
                if (!finderLiveVisitorPluginLayout.getHasQuitLiveActionReported()) {
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0.Qe((yc2.p0) mVarC, viewGroup.getContext(), yc2.t3.f434554i, null, false, null, 28, null);
                }
                finderLiveVisitorPluginLayout.unMount();
                ViewParent parent = ((FinderLiveVisitorPluginLayout) viewFindViewById).getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(viewFindViewById);
                }
                int i16 = xb5.s.f422307a;
                finderLiveVisitorPluginLayout.setUiState(3);
            }
            if (this.f353033h != 0) {
                RecyclerView recyclerViewL = holder.l();
                if (recyclerViewL != null) {
                    recyclerViewL.setDescendantFocusability(this.f353033h);
                }
                this.f353033h = 0;
            }
            com.tencent.mm.ui.tools.z3 z3Var = this.f353034i;
            if (z3Var != null) {
                z3Var.d();
            }
            com.tencent.mm.ui.tools.z3 z3Var2 = this.f353034i;
            if (z3Var2 != null) {
                z3Var2.f197543b = null;
            }
            this.f353034i = null;
            if (this.f353031f) {
                Context context2 = holder.f20431e;
                Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                if (activity2 != null && (window = activity2.getWindow()) != null) {
                    window.setFlags(this.f353032g, 2147483646);
                }
            }
            this.f353031f = false;
        }
    }

    public final String O3(c75.s0 s0Var) {
        Intent intent;
        Intent intent2;
        Context context = s0Var.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        boolean booleanExtra = false;
        boolean z16 = (activity == null || (intent2 = activity.getIntent()) == null || intent2.getIntExtra("key_reuqest_scene", 0) != 55) ? false : true;
        if (activity != null && (intent = activity.getIntent()) != null) {
            booleanExtra = intent.getBooleanExtra("key_enable_mixed_timeline_with_liveroom", false);
        }
        if (booleanExtra) {
            return z16 ? "mmbiz_oftenread_bar_list" : "mmbiz_sideways";
        }
        pa paVar = (pa) bv4.n0.c(pa.class);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        k9 k9VarWc = ((dz0.d2) paVar).Wc(context2);
        Integer numValueOf = k9VarWc != null ? Integer.valueOf(((jz) k9VarWc).f126830m) : null;
        return (numValueOf != null && numValueOf.intValue() == 120) ? "mmbiz_profile_mix" : "";
    }
}
