package nz4;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.otherway.OtherOpenWayAdapterBuilder$buildAdapter$2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.wj;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class g2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f315669d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.model.l2 f315670e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f315671f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f315672g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f315673h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f315669d = oh5.h.a(new f2(this));
        this.f315671f = true;
        this.f315672g = ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).da(3);
    }

    public final jy4.e I3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final hl.v J3() {
        return (hl.v) ((oh5.n) this.f315669d).getValue();
    }

    public final void K3() {
        ft4.f fVarD3;
        jy4.e eVarI3 = I3();
        if (eVarI3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.OpenFileWayUIC", "initOpenWayRecyclerView: downloadState is null", null);
            return;
        }
        String str = eVarI3.E;
        if (str.length() == 0) {
            str = null;
        }
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.OpenFileWayUIC", "initOpenWayRecyclerView: filePath is null", null);
            return;
        }
        if (this.f315670e == null) {
            String str2 = eVarI3.f284748w;
            ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
            String strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str2);
            kotlin.jvm.internal.o.f(strG, "getMimeTypeByExt(...)");
            bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
            Activity context = getContext();
            com.tencent.mm.pluginsdk.model.d2 d2Var = new com.tencent.mm.pluginsdk.model.d2(strG, str);
            d2Var.f178981d = eVarI3.f284735g;
            d2Var.f178982e = eVarI3.f284736h;
            d2Var.f178980c = eVarI3.f284748w;
            d2Var.f178984g = 3;
            ((as.a) vVar).getClass();
            com.tencent.mm.pluginsdk.ui.otherway.s0 s0Var = new com.tencent.mm.pluginsdk.ui.otherway.s0(context, d2Var);
            WxRecyclerView wxRecyclerViewH = J3().h();
            if (s0Var.f180562o == null) {
                com.tencent.mm.pluginsdk.ui.otherway.p0 p0Var = new com.tencent.mm.pluginsdk.ui.otherway.p0(new OtherOpenWayAdapterBuilder$buildAdapter$2(), s0Var.f());
                s0Var.f180562o = p0Var;
                p0Var.A = s0Var.f180564q;
            }
            wxRecyclerViewH.setAdapter(s0Var.f180562o);
            s0Var.f180563p = new d2(this);
            this.f315670e = s0Var;
        }
        WxRecyclerView wxRecyclerViewH2 = J3().h();
        kotlin.jvm.internal.o.f(wxRecyclerViewH2, "getDownloadOtherAppList(...)");
        kotlin.jvm.internal.o.f(J3().f(), "getDownloadOpenBtn(...)");
        TextView textViewK = J3().k();
        kotlin.jvm.internal.o.f(textViewK, "getFileOpenTipTv(...)");
        com.tencent.mm.pluginsdk.model.l2 l2Var = this.f315670e;
        if (l2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.OpenFileWayUIC", "initOpenWayAdapterBuilder: openWayAdapterBuilder is null", null);
            return;
        }
        com.tencent.mm.pluginsdk.ui.otherway.s0 s0Var2 = (com.tencent.mm.pluginsdk.ui.otherway.s0) l2Var;
        s0Var2.l();
        ArrayList arrayList = s0Var2.f180570f;
        this.f315671f = arrayList == null || arrayList.isEmpty();
        jy4.e eVarI32 = I3();
        if (eVarI32 != null && eVarI32.F) {
            if (this.f315671f) {
                L3(0);
                textViewK.setText(R.string.f47025nc3);
            } else {
                J3().f().setVisibility(0);
                wxRecyclerViewH2.setVisibility(0);
                wxRecyclerViewH2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                textViewK.setText(R.string.brw);
                if (wxRecyclerViewH2.getItemDecorationCount() == 0) {
                    wxRecyclerViewH2.N(new c2(this));
                }
            }
        }
        jy4.e eVarI33 = I3();
        if (eVarI33 == null || !eVarI33.F || (fVarD3 = D3()) == null) {
            return;
        }
        fVarD3.v(new jy4.w(false));
    }

    public final void L3(int i16) {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.OpenFileWayUIC", "open by other way visible: " + i16, null);
        J3().k().setVisibility(i16);
        boolean z17 = this.f315671f;
        if (z17 || !this.f315672g) {
            if (i16 == 0 && z17) {
                ViewGroup.LayoutParams layoutParams = J3().f().getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, is4.a.f(getContext(), R.dimen.f36546dr));
            }
            J3().f().setVisibility(i16);
            J3().h().setVisibility(8);
        } else {
            J3().h().setVisibility(i16);
            J3().f().setVisibility(8);
        }
        jy4.e eVarI3 = I3();
        boolean z18 = false;
        boolean z19 = eVarI3 != null ? eVarI3.K : false;
        if (i16 != 0 || !z19) {
            jy4.e eVarI32 = I3();
            if (eVarI32 != null && eVarI32.L) {
                z18 = true;
            }
            if (z18) {
                J3().m().setVisibility(8);
                J3().n().setVisibility(8);
                J3().k().setVisibility(8);
                return;
            }
            return;
        }
        dy4.a aVar = dy4.a.f217018a;
        jy4.e eVarI33 = I3();
        String str = eVarI33 != null ? eVarI33.f284748w : null;
        jy4.e eVarI34 = I3();
        String str2 = eVarI34 != null ? eVarI34.B : null;
        if (aVar.b(str)) {
            z16 = (str2 == null || str2.length() == 0) ^ true ? dy4.a.f217020c : dy4.a.f217019b;
        } else {
            z16 = false;
        }
        if (z16) {
            J3().f().setVisibility(8);
            J3().h().setVisibility(8);
            J3().k().setVisibility(8);
            J3().m().setVisibility(0);
            Button buttonM = J3().m();
            kotlin.jvm.internal.o.f(buttonM, "getOpenOriginFileBtn(...)");
            wj.d(buttonM, lk.e(getContext(), R.dimen.f36474bu));
            J3().n().setVisibility(0);
            if (this.f315673h) {
                return;
            }
            jy4.e eVarI35 = I3();
            if (eVarI35 != null && !eVarI35.K) {
                z18 = true;
            }
            if (z18) {
                ft4.f fVarD3 = D3();
                if (fVarD3 != null) {
                    jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196542i);
                    nVar.f284759c = true;
                    fVarD3.v(nVar);
                }
                this.f315673h = true;
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new e2(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f315672g) {
            jy4.e eVarI3 = I3();
            boolean z16 = false;
            if (eVarI3 != null && eVarI3.F) {
                z16 = true;
            }
            if (z16) {
                K3();
            }
        }
    }
}
