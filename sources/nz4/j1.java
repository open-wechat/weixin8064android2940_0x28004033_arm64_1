package nz4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.wj;
import java.util.Map;

/* loaded from: classes13.dex */
public final class j1 extends ob3.a implements oh3.q0 {

    /* renamed from: d */
    public final oh5.g f315691d;

    /* renamed from: e */
    public boolean f315692e;

    /* renamed from: f */
    public boolean f315693f;

    /* renamed from: g */
    public final Map f315694g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f315691d = oh5.h.a(new i1(this));
        oh5.l lVar = new oh5.l(2, com.tencent.mm.ui.report.i.f196510f);
        oh5.l lVar2 = new oh5.l(5, com.tencent.mm.ui.report.i.f196509e);
        com.tencent.mm.ui.report.i iVar = com.tencent.mm.ui.report.i.f196511g;
        this.f315694g = ph5.c1.j(lVar, lVar2, new oh5.l(0, iVar), new oh5.l(3, iVar), new oh5.l(4, iVar));
    }

    public final jy4.e I3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final hl.v J3() {
        return (hl.v) ((oh5.n) this.f315691d).getValue();
    }

    public final boolean K3() {
        dy4.a aVar = dy4.a.f217018a;
        jy4.e eVarI3 = I3();
        String str = eVarI3 != null ? eVarI3.f284748w : null;
        jy4.e eVarI32 = I3();
        String str2 = eVarI32 != null ? eVarI32.B : null;
        if (aVar.b(str)) {
            return true ^ (str2 == null || str2.length() == 0) ? dy4.a.f217020c : dy4.a.f217019b;
        }
        return false;
    }

    public final void L3(int i16) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((v) d05.z.f207384a.a(activity).a(v.class)).getClass();
    }

    public final void M3(int i16) {
        if (((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).da(3)) {
            ft4.f fVarD3 = D3();
            if (fVarD3 != null) {
                fVarD3.v(new jy4.j(i16));
                return;
            }
            return;
        }
        jy4.e eVarI3 = I3();
        boolean z16 = false;
        if (eVarI3 != null && eVarI3.f284740o) {
            z16 = true;
        }
        if (!z16) {
            ft4.f fVarD32 = D3();
            if (fVarD32 != null) {
                fVarD32.v(new jy4.j(i16));
                return;
            }
            return;
        }
        Button buttonF = J3().f();
        kotlin.jvm.internal.o.f(buttonF, "getDownloadOpenBtn(...)");
        wj.d(buttonF, is4.a.f(getContext(), R.dimen.dr));
        J3().f().setVisibility(i16);
        J3().k().setVisibility(i16);
    }

    public final void N3(int i16, boolean z16) {
        int i17 = 8;
        if (i16 == 8 && J3().e().getVisibility() == 8) {
            L3(4);
        } else if (i16 == 0 && J3().e().getVisibility() == 4) {
            L3(8);
        }
        if (i16 != J3().r().getVisibility()) {
            Integer numValueOf = Integer.valueOf(i16);
            int i18 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FilePageLogicUIC", "setRoundProgressBar %s %s", numValueOf, new yy0.s1());
            J3().r().setVisibility(i16);
        }
        if (i16 == 0) {
            J3().r().setVisibility(0);
            J3().r().setProgressColor(getContext().getResources().getColor(z16 ? R.color.f5 : R.color.aaq));
            jy4.e eVarI3 = I3();
            J3().r().setProgress(eVarI3 != null ? eVarI3.f284743r : 0);
        }
        J3().r().setOnClickListener(new h1(this, z16));
        hl.v vVarJ3 = J3();
        if (vVarJ3.f263000m == null) {
            vVarJ3.f263000m = (TextView) vVarJ3.f262988a.findViewById(R.id.to3);
        }
        TextView textView = vVarJ3.f263000m;
        if (z16 && i16 == 0 && K3()) {
            i17 = 0;
        }
        textView.setVisibility(i17);
        P3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v38, types: [ft4.f] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final void O3(jy4.v action) {
        kotlin.jvm.internal.o.g(action, "action");
        v0 v0Var = new v0(this);
        hl.v vVarJ3 = J3();
        t0 t0Var = v0Var.f315768a;
        t0Var.a(8);
        vVarJ3.a().setVisibility(8);
        vVarJ3.n().setVisibility(8);
        vVarJ3.q().setVisibility(8);
        vVarJ3.j().setVisibility(8);
        ProgressBar progressBar = vVarJ3.f263001n;
        View view = vVarJ3.f262988a;
        if (progressBar == null) {
            vVarJ3.f263001n = (ProgressBar) view.findViewById(R.id.llo);
        }
        vVarJ3.f263001n.setVisibility(8);
        if (vVarJ3.f263013z == null) {
            vVarJ3.f263013z = (TextView) view.findViewById(R.id.b5q);
        }
        vVarJ3.f263013z.setVisibility(8);
        vVarJ3.g().setVisibility(8);
        vVarJ3.p().setVisibility(8);
        vVarJ3.o().setVisibility(8);
        vVarJ3.s().setVisibility(8);
        M3(8);
        N3(8, true);
        int i16 = action.f284773b;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = yy0.t1.f440489a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FilePageLogicUIC", "handleState %s %s", numValueOf, new yy0.s1());
        int i18 = R.string.cfb;
        switch (i16) {
            case 0:
                v0Var.a();
                break;
            case 1:
                hl.v vVarJ32 = J3();
                vVarJ32.q().setVisibility(0);
                TextView textViewQ = vVarJ32.q();
                jy4.e eVarI3 = I3();
                g73.f fVar = eVarI3 != null ? eVarI3.f284737i : null;
                if ((fVar != null && fVar.getInteger(fVar.f236587d + 9) == 1) == false) {
                    i18 = R.string.cfa;
                }
                textViewQ.setText(i18);
                if (vVarJ32.f263001n == null) {
                    vVarJ32.f263001n = (ProgressBar) vVarJ32.f262988a.findViewById(R.id.llo);
                }
                vVarJ32.f263001n.setVisibility(0);
                break;
            case 2:
                hl.v vVarJ33 = J3();
                vVarJ33.q().setVisibility(0);
                vVarJ33.q().setText(R.string.nd_);
                N3(0, true);
                break;
            case 3:
            case 4:
                if (action.f284774c != 105) {
                    if (K3()) {
                        J3().n().setVisibility(0);
                        J3().j().setText(getString(R.string.ndf));
                    } else {
                        J3().j().setText(getString(R.string.nde));
                    }
                    J3().j().setVisibility(0);
                    t0Var.a(0);
                    break;
                } else {
                    J3().s().setVisibility(0);
                    break;
                }
            case 5:
                jy4.e eVarI32 = I3();
                t0Var.b(false, eVarI32 != null ? eVarI32.f284747v : null);
                break;
            case 6:
                jy4.e eVarI33 = I3();
                String str = eVarI33 != null ? eVarI33.f284748w : null;
                ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
                String strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str);
                kotlin.jvm.internal.o.f(strG, "getMimeTypeByExt(...)");
                if ((strG.length() > 0) != false) {
                    jy4.e eVarI34 = I3();
                    String str2 = eVarI34 != null ? eVarI34.f284747v : null;
                    if (!(str2 != null ? wk5.n0.y(str2, ".apk", false) : false)) {
                        M3(0);
                        AppCompatActivity activity = getActivity();
                        kotlin.jvm.internal.o.g(activity, "activity");
                        ((v) d05.z.f207384a.a(activity).a(v.class)).J3();
                        ft4.f fVarD3 = D3();
                        if (fVarD3 != null) {
                            fVarD3.v(new jy4.x());
                            break;
                        }
                    } else {
                        hl.v vVarJ34 = J3();
                        vVarJ34.p().setVisibility(0);
                        vVarJ34.o().setVisibility(0);
                        break;
                    }
                }
                break;
            case 7:
                jy4.e eVarI35 = I3();
                t0Var.b(true, eVarI35 != null ? eVarI35.f284747v : null);
                break;
            case 8:
                hl.v vVarJ35 = J3();
                vVarJ35.q().setVisibility(0);
                TextView textViewQ2 = vVarJ35.q();
                jy4.e eVarI36 = I3();
                g73.f fVar2 = eVarI36 != null ? eVarI36.f284737i : null;
                if ((fVar2 != null && fVar2.getInteger(fVar2.f236587d + 9) == 1) == false) {
                    i18 = R.string.cfa;
                }
                textViewQ2.setText(i18);
                N3(0, false);
                break;
            case 9:
                hl.v vVarJ36 = J3();
                if (vVarJ36.s().getVisibility() != 0) {
                    vVarJ36.s().setVisibility(0);
                    Button buttonS = vVarJ36.s();
                    kotlin.jvm.internal.o.f(buttonS, "getUploadContinueBtn(...)");
                    wj.d(buttonS, lk.e(getContext(), R.dimen.bu));
                }
                vVarJ36.s().setOnClickListener(new u0(this));
                break;
            default:
                v0Var.a();
                break;
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((v) d05.z.f207384a.a(activity2).a(v.class)).X3();
        if (this.f315693f) {
            return;
        }
        this.f315693f = true;
        com.tencent.mm.ui.report.i iVar = (com.tencent.mm.ui.report.i) this.f315694g.get(Integer.valueOf(i16));
        if (iVar == null) {
            iVar = com.tencent.mm.ui.report.i.f196512h;
        }
        ?? D3 = D3();
        if (D3 != null) {
            jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196547q);
            nVar.f284762f = iVar;
            D3.v(nVar);
        }
    }

    public final void P3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((v) d05.z.f207384a.a(activity).a(v.class)).b4();
    }

    @Override // oh3.q0
    public void d0(oh3.l0 l0Var) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e1n;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        jy4.e eVarI3 = I3();
        boolean z16 = eVarI3 != null ? eVarI3.I : true;
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        AppCompatActivity activity = getActivity();
        ((as.a) vVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.h(activity, i16, i17, intent, z16, R.string.brq, R.string.brr, 1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new g1(this));
        }
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("");
            baseMvvmActivityC3.setActionbarColor(getActivity().getResources().getColor(R.color.aaw));
            baseMvvmActivityC3.hideActionbarLine();
            baseMvvmActivityC3.setBackBtn(new w0(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}
