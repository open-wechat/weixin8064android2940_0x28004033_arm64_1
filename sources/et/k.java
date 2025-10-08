package et;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import oh5.f0;
import sn0.g0;
import wk5.n0;
import xn4.w;

/* loaded from: classes7.dex */
public final class k extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void I3() {
        qn4.c cVar;
        f0 f0Var;
        ft4.f fVarD3;
        String string;
        String stringExtra = getIntent().getStringExtra("params");
        if (stringExtra == null) {
            getActivity().finish();
            return;
        }
        rs.f fVar = new rs.f();
        fVar.fromJsonStr(stringExtra);
        i8 i8VarK = g0.U0.k(fVar.t(), fVar.p());
        String str = "";
        if (i8VarK != null) {
            cVar = new qn4.c();
            String strX1 = i8VarK.X1();
            if (strX1 == null) {
                strX1 = "";
            }
            cVar.fromXml(strX1);
        } else {
            cVar = null;
        }
        w wVar = new w();
        rs.f fVar2 = n0.K(fVar.u()) ^ true ? fVar : null;
        f0 f0Var2 = f0.f319900a;
        if (fVar2 != null) {
            wVar.fromXml(fVar2.u());
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            if (cVar != null) {
                bn4.b bVarM = cVar.m();
                if (bVarM != null && (string = bVarM.getString(bVarM.f17155e + 43)) != null) {
                    str = string;
                }
                wVar.fromXml(str);
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.j("MicroMsg.RecordDetailDataUIC", "invalid input", null);
                getActivity().finish();
                return;
            }
        }
        ft4.f fVarD32 = D3();
        if (fVarD32 == null || ((rs.e) fVarD32.getState()) == null || (fVarD3 = D3()) == null) {
            return;
        }
        fVarD3.v(new rs.a(fVar, wVar));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), new h(this));
        }
        ft4.f fVarD32 = D3();
        if (fVarD32 != null) {
            fVarD32.r(getActivity(), new i(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        LifecycleScope lifecycleScopeB3 = B3();
        if (lifecycleScopeB3 != null) {
            us4.i.d(lifecycleScopeB3, null, new j(this, null), 1, null);
        }
    }
}
