package fe2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.bu;
import com.tencent.mm.plugin.finder.live.plugin.cz;
import com.tencent.mm.plugin.finder.live.plugin.lc;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.plugin.finder.live.plugin.wh;
import com.tencent.mm.plugin.finder.live.plugin.yw;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.ui.oj;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes3.dex */
public final class u3 implements com.tencent.mm.plugin.finder.live.view.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l5 f228343a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ td2.c f228344b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f228345c;

    public u3(l5 l5Var, td2.c cVar, al2 al2Var) {
        this.f228343a = l5Var;
        this.f228344b = cVar;
        this.f228345c = al2Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.g
    public void a(aj0.b status, Bundle bundle) throws JSONException, Resources.NotFoundException {
        AppCompatActivity appCompatActivity;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        td2.c cVar = this.f228344b;
        l5 l5Var = this.f228343a;
        if (iOrdinal != 42) {
            if (iOrdinal == 49) {
                cz czVar = l5Var.O0;
                if (czVar == null) {
                    czVar = new cz((ViewGroup) l5Var.e(R.id.f9c, cVar), cVar, this.f228345c);
                }
                l5Var.O0 = czVar;
                cz czVar2 = l5Var.O0;
                if (czVar2 != null) {
                    czVar2.K0(8);
                }
                cz czVar3 = l5Var.O0;
                if (czVar3 != null) {
                    czVar3.y0();
                    return;
                }
                return;
            }
            if (iOrdinal == 83) {
                td2.c cVar2 = l5Var.f389183c;
                if (cVar2 != null) {
                    yw ywVar = l5Var.f228210w0;
                    int i16 = R.id.fs6;
                    AppCompatActivity appCompatActivity2 = l5Var.f389182b;
                    if (ywVar == null) {
                        kotlin.jvm.internal.o.e(appCompatActivity2, "null cannot be cast to non-null type android.app.Activity");
                        ViewGroup viewGroup = (ViewGroup) (((FinderLiveVisitorPluginLayout) appCompatActivity2.findViewById(R.id.f41374fq1)).getIsPresentedInTimeLineUI() ? appCompatActivity2.findViewById(R.id.fs6) : appCompatActivity2.findViewById(R.id.evz));
                        md2.n4 n4Var = !oj.C() ? md2.n4.f304135e : md2.n4.f304134d;
                        md2.p4 p4Var = md2.p4.f304158a;
                        LayoutInflater layoutInflater = appCompatActivity2.getLayoutInflater();
                        kotlin.jvm.internal.o.f(layoutInflater, "getLayoutInflater(...)");
                        appCompatActivity = appCompatActivity2;
                        ViewGroup viewGroup2 = (ViewGroup) p4Var.b(R.layout.dam, viewGroup, false, n4Var, appCompatActivity2, layoutInflater);
                        if (viewGroup != null) {
                            viewGroup.addView(viewGroup2);
                        }
                        yw ywVar2 = new yw(viewGroup2, n4Var, cVar2);
                        l5Var.f228210w0 = ywVar2;
                        ywVar2.K0(8);
                        yw ywVar3 = l5Var.f228210w0;
                        if (ywVar3 != null) {
                            ywVar3.y0();
                        }
                    } else {
                        appCompatActivity = appCompatActivity2;
                    }
                    if (l5Var.f228212x0 == null && ((zd2.x0) l5Var.c(zd2.x0.class)).N3()) {
                        AppCompatActivity appCompatActivity3 = appCompatActivity;
                        kotlin.jvm.internal.o.e(appCompatActivity3, "null cannot be cast to non-null type android.app.Activity");
                        if (!((FinderLiveVisitorPluginLayout) appCompatActivity3.findViewById(R.id.f41374fq1)).getIsPresentedInTimeLineUI()) {
                            i16 = R.id.evz;
                        }
                        ViewGroup viewGroup3 = (ViewGroup) appCompatActivity3.findViewById(i16);
                        md2.n4 n4Var2 = !oj.C() ? md2.n4.f304135e : md2.n4.f304134d;
                        md2.p4 p4Var2 = md2.p4.f304158a;
                        LayoutInflater layoutInflater2 = appCompatActivity3.getLayoutInflater();
                        kotlin.jvm.internal.o.f(layoutInflater2, "getLayoutInflater(...)");
                        ViewGroup viewGroup4 = (ViewGroup) p4Var2.b(R.layout.dxu, viewGroup3, false, n4Var2, appCompatActivity3, layoutInflater2);
                        if (viewGroup3 != null) {
                            viewGroup3.addView(viewGroup4);
                        }
                        bu buVar = new bu(viewGroup4, n4Var2, cVar2);
                        l5Var.f228212x0 = buVar;
                        buVar.K0(8);
                        bu buVar2 = l5Var.f228212x0;
                        if (buVar2 != null) {
                            buVar2.y0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (iOrdinal == 85 || iOrdinal == 89) {
                AppCompatActivity appCompatActivity4 = l5Var.f389182b;
                kotlin.jvm.internal.o.e(appCompatActivity4, "null cannot be cast to non-null type android.app.Activity");
                if (!(cVar instanceof com.tencent.mm.plugin.finder.live.view.k0)) {
                    cVar = null;
                }
                v5.b(l5Var, appCompatActivity4, cVar != null ? (ViewGroup) cVar.findViewById(R.id.f41373fq0) : null);
                return;
            }
            if (iOrdinal != 127) {
                if (iOrdinal == 145) {
                    if (l5Var.f228156d0 == null) {
                        l5Var.f228156d0 = ((zd2.v0) l5Var.c(zd2.v0.class)).Q ? new se2.n((ViewGroup) l5Var.e(R.id.enm, cVar), cVar) : new se2.i0((ViewGroup) l5Var.e(R.id.fpn, cVar), cVar);
                        se2.z zVar = l5Var.f228156d0;
                        if (zVar != null) {
                            zVar.K0(8);
                        }
                        se2.z zVar2 = l5Var.f228156d0;
                        if (zVar2 != null) {
                            zVar2.y0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (iOrdinal == 180) {
                    if (l5Var.G0 == null) {
                        l5Var.G0 = new lc((ViewGroup) l5Var.e(R.id.eu_, cVar), cVar);
                        lc lcVar = l5Var.G0;
                        if (lcVar != null) {
                            lcVar.K0(8);
                        }
                        lc lcVar2 = l5Var.G0;
                        if (lcVar2 != null) {
                            lcVar2.y0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (iOrdinal == 204) {
                    if (l5Var.N0 == null) {
                        l5Var.N0 = new wh((ViewGroup) l5Var.e(R.id.ey7, cVar), this.f228344b, null, 4, null);
                        wh whVar = l5Var.N0;
                        if (whVar != null) {
                            whVar.K0(8);
                        }
                        wh whVar2 = l5Var.N0;
                        if (whVar2 != null) {
                            whVar2.y0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (iOrdinal == 71) {
                    if (l5Var.R == null) {
                        l5Var.R = new rk((ViewGroup) l5Var.e(R.id.f1i, cVar), this.f228344b, null, 4, null);
                        rk rkVar = l5Var.R;
                        if (rkVar != null) {
                            rkVar.K0(8);
                        }
                        rk rkVar2 = l5Var.R;
                        if (rkVar2 != null) {
                            rkVar2.y0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (iOrdinal == 72 && l5Var.R == null) {
                    l5Var.R = new rk((ViewGroup) l5Var.e(R.id.f1i, cVar), this.f228344b, null, 4, null);
                    rk rkVar3 = l5Var.R;
                    if (rkVar3 != null) {
                        rkVar3.K0(8);
                    }
                    rk rkVar4 = l5Var.R;
                    if (rkVar4 != null) {
                        rkVar4.y0();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (l5Var.f228209w == null) {
            l5Var.f228209w = new nr((ViewGroup) l5Var.e(R.id.ia_, cVar), cVar);
            nr nrVar = l5Var.f228209w;
            if (nrVar != null) {
                nrVar.K0(8);
            }
            nr nrVar2 = l5Var.f228209w;
            if (nrVar2 != null) {
                nrVar2.y0();
            }
        }
    }
}
