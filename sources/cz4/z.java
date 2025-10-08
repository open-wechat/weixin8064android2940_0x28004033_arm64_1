package cz4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.mm_compose.MMComposeView;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import dz0.ua;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import vj.a8;

/* loaded from: classes4.dex */
public final class z extends UIComponent {

    /* renamed from: d */
    public View f207290d;

    /* renamed from: e */
    public MMComposeView f207291e;

    /* renamed from: f */
    public String f207292f;

    /* renamed from: g */
    public String f207293g;

    /* renamed from: h */
    public r3 f207294h;

    /* renamed from: i */
    public final oh5.g f207295i;

    /* renamed from: m */
    public final androidx.lifecycle.g0 f207296m;

    /* renamed from: n */
    public boolean f207297n;

    /* renamed from: o */
    public boolean f207298o;

    /* renamed from: p */
    public kotlinx.coroutines.q2 f207299p;

    /* renamed from: q */
    public yo.c f207300q;

    /* renamed from: r */
    public boolean f207301r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207292f = "";
        this.f207293g = "";
        this.f207295i = oh5.h.a(new p(activity));
        this.f207296m = D3().f442185g;
        this.f207300q = yo.c.f437945d;
    }

    public final void B3() {
        this.f207297n = true;
        this.f207301r = true;
        yo.n nVar = yo.o.f438025c;
        if (nVar != null) {
            nVar.a(getActivity());
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        int i16 = ((v2) d05.z.f207384a.a(activity).a(v2.class)).f207264p;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "onActivityResult >> currentTab: " + i16, null);
        if (i16 == 0 || i16 == 1 || i16 == 2) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            j jVar = (j) d05.z.f207384a.a(activity2).a(j.class);
            View view = jVar.f207152d;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC", "openFeatureFromMediaHistory", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC", "openFeatureFromMediaHistory", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = jVar.f207154f;
            if (view2 != null) {
                J3(view2);
            }
        }
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        ((v2) d05.z.f207384a.a(activity3).a(v2.class)).F3();
        AppCompatActivity activity4 = getActivity();
        kotlin.jvm.internal.o.g(activity4, "activity");
        h0 h0Var = (h0) d05.z.f207384a.a(activity4).a(h0.class);
        yo.c cVar = yo.c.f437946e;
        h0Var.G3(cVar);
        this.f207300q = cVar;
        I3();
    }

    public final int C3() {
        if (this.f207298o) {
            return this.f207297n ? 1 : 2;
        }
        return 3;
    }

    public final z65.n0 D3() {
        return (z65.n0) this.f207295i.getValue();
    }

    public final int E3() {
        return D3().f442192q.size();
    }

    public final boolean F3() {
        v55.j0 j0Var = v55.j0.f378925a;
        boolean z16 = j0Var.a() && j0Var.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "getImageQueryEntrance >> " + z16, null);
        return z16;
    }

    public final boolean G3() {
        boolean z16 = (nt0.w1.j() & 1) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryEntranceConfig", "getC2CImageQuerySettingState: " + z16, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "getImageQueryFeatureState > " + z16, null);
        return z16;
    }

    public final void I3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "initIdentifyObserver", null);
        ah0.v.V(new r(this));
    }

    public final void J3(View parentView) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "initParentView", null);
        this.f207290d = parentView;
        MMComposeView mMComposeView = (MMComposeView) parentView.findViewById(R.id.gfk);
        this.f207291e = mMComposeView;
        yo.o.f438023a = true;
        if (mMComposeView != null) {
            mMComposeView.setVisibility(0);
        }
        MMComposeView mMComposeView2 = this.f207291e;
        if (mMComposeView2 != null) {
            mMComposeView2.setContent(q1.i.c(-1694448054, true, new v(this)));
        }
    }

    public final void K3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "postRunning", null);
        ah0.v.V(new s(this));
    }

    public final void L3(String query) {
        kotlin.jvm.internal.o.g(query, "query");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "updateQuery >> ".concat(query), null);
        this.f207293g = query;
        if (this.f207298o && this.f207297n) {
            D3().Q3(query);
            if (query.length() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "startToQuery: ".concat(query), null);
                z65.n0 n0VarD3 = D3();
                kotlin.jvm.internal.o.f(n0VarD3, "<get-imageDataQueryModel>(...)");
                List list = z65.n0.E;
                n0VarD3.C3(query, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            if (i17 == -1 && intent != null) {
                boolean booleanExtra = intent.getBooleanExtra("RESULT_OPEN_FEATURE", false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "onActivityResult >> " + booleanExtra, null);
                if (booleanExtra) {
                    B3();
                    return;
                }
                return;
            }
            boolean zG3 = G3();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "onActivityResult >> deal " + zG3 + ", " + this.f207297n, null);
            if (this.f207297n || !zG3) {
                return;
            }
            B3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("detail_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f207292f = stringExtra;
        this.f207297n = G3();
        boolean zF3 = F3();
        this.f207298o = zF3;
        if (this.f207297n && zF3) {
            this.f207299p = kotlinx.coroutines.l.d(androidx.lifecycle.d1.a(this), kotlinx.coroutines.p1.f293216c, null, new y(this, null), 2, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", "onDestroy >> " + this.f207297n + ", " + this.f207298o + '\uff0c' + this.f207301r, null);
        if (!this.f207297n || !this.f207298o || !this.f207301r) {
            bz4.a.f18829a.g(0);
            return;
        }
        bz4.a.f18829a.g(E3());
        kotlinx.coroutines.q2 q2Var = this.f207299p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        yo.n nVar = yo.o.f438025c;
        if (nVar != null) {
            nVar.d();
        }
        ((ua) ((a8) bv4.n0.c(a8.class))).Ba();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        yo.o.f438023a = true;
    }
}
