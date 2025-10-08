package com.tencent.mm.feature.openmsg.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import java.util.Arrays;
import tw4.e1;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n f63398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar) {
        super(1);
        this.f63398d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v60.a state = (v60.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        boolean z16 = state.f379218f;
        n nVar = this.f63398d;
        nVar.f63408e = z16;
        nVar.f63407d = state.f379221i;
        nVar.f63411h = state.f379217e;
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof s60.a)) {
            s60.a aVar = (s60.a) dVar;
            nVar.f63410g = aVar.f352126d;
            nVar.f63409f = aVar.f352127e;
            AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = aVar.f352125c;
            AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = aVar.f352124b;
            if (z16) {
                j jVar = new j(nVar, aVar);
                if (appBrandOpenMaterialDetailModel.f81217h) {
                    AppCompatActivity activity = nVar.getActivity();
                    String unstatedWording = appBrandOpenMaterialCollection.f81212i;
                    kotlin.jvm.internal.o.f(unstatedWording, "unstatedWording");
                    String str = String.format(unstatedWording, Arrays.copyOf(new Object[]{appBrandOpenMaterialDetailModel.f81218i}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    e1.D(activity, str, "", nVar.getActivity().getResources().getString(R.string.l_e), false, new i(jVar));
                } else {
                    jVar.invoke();
                }
            } else {
                n.I3(nVar, appBrandOpenMaterialDetailModel, appBrandOpenMaterialCollection);
            }
        }
        return oh5.f0.f319900a;
    }
}
