package com.tencent.mm.feature.openmsg.uic;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v f63429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar) {
        super(1);
        this.f63429d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WxRecyclerAdapter wxRecyclerAdapter;
        v60.a state = (v60.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof s60.b)) {
            s60.b bVar = (s60.b) dVar;
            ArrayList arrayList = new ArrayList();
            final v vVar = this.f63429d;
            AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = bVar.f352128b;
            if (appBrandOpenMaterialCollection != null) {
                m4 m4Var = (m4) bv4.n0.c(m4.class);
                if (m4Var != null && vVar.f63433e == null) {
                    vVar.f63433e = new r60.j(((ra1.p) m4Var).ya(state.f379225p, state.f379223n, appBrandOpenMaterialCollection, state.f379224o), arrayList.size());
                }
                for (AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel : appBrandOpenMaterialCollection.f81210g) {
                    kotlin.jvm.internal.o.d(appBrandOpenMaterialDetailModel);
                    arrayList.add(new o(appBrandOpenMaterialDetailModel));
                }
            }
            m2.j("MicroMsg.OpenMsgByAppBrandUIC", "fetchOpenMaterialsQuickly dataList:" + arrayList.size() + " collection:" + appBrandOpenMaterialCollection, null);
            if (arrayList.size() > 0) {
                hl.a aVarJ3 = vVar.J3();
                if (aVarJ3.f262454b == null) {
                    aVarJ3.f262454b = (TextView) aVarJ3.f262453a.findViewById(R.id.sdr);
                }
                aVarJ3.f262454b.setVisibility(0);
                vVar.J3().b().setVisibility(0);
                int iB = is4.a.b(a3.f181960a, 32);
                if (!bVar.f352131e && arrayList.size() > 3) {
                    vVar.J3().a().setVisibility(0);
                    v.I3(vVar, 0);
                    WxRecyclerAdapter wxRecyclerAdapter2 = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.feature.openmsg.uic.OpenMsgByAppBrandUIC$itemConvertFactory$1
                        @Override // c75.s
                        public c75.r getItemConvert(int type) {
                            r60.e eVar;
                            r60.j jVar = vVar.f63433e;
                            if (jVar != null) {
                                if (jVar.f342742b == null) {
                                    jVar.f342742b = new r60.i(jVar);
                                }
                                eVar = jVar.f342742b;
                                kotlin.jvm.internal.o.d(eVar);
                            } else {
                                eVar = null;
                            }
                            return new q(eVar);
                        }
                    }, new ArrayList(ph5.n0.I0(arrayList, 3)), false);
                    vVar.J3().a().setOnClickListener(new r(vVar, iB, wxRecyclerAdapter2, arrayList));
                    wxRecyclerAdapter = wxRecyclerAdapter2;
                } else {
                    vVar.J3().a().setVisibility(8);
                    v.I3(vVar, iB);
                    wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.feature.openmsg.uic.OpenMsgByAppBrandUIC$itemConvertFactory$1
                        @Override // c75.s
                        public c75.r getItemConvert(int type) {
                            r60.e eVar;
                            r60.j jVar = vVar.f63433e;
                            if (jVar != null) {
                                if (jVar.f342742b == null) {
                                    jVar.f342742b = new r60.i(jVar);
                                }
                                eVar = jVar.f342742b;
                                kotlin.jvm.internal.o.d(eVar);
                            } else {
                                eVar = null;
                            }
                            return new q(eVar);
                        }
                    }, arrayList, false);
                }
                wxRecyclerAdapter.f20416o = new s(arrayList, vVar, appBrandOpenMaterialCollection, bVar);
                vVar.J3().b().setLayoutManager(new LinearLayoutManager(vVar.getContext(), 1, false));
                vVar.J3().b().setAdapter(wxRecyclerAdapter);
            } else {
                hl.a aVarJ32 = vVar.J3();
                if (aVarJ32.f262454b == null) {
                    aVarJ32.f262454b = (TextView) aVarJ32.f262453a.findViewById(R.id.sdr);
                }
                aVarJ32.f262454b.setVisibility(8);
                vVar.J3().b().setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
