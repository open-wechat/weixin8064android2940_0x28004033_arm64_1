package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class h implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ m f170866a;

    public h(m mVar) {
        this.f170866a = mVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        List list = (List) obj;
        if (list != null && list.size() > 0) {
            int size = list.size();
            LinkedList linkedList = new LinkedList();
            m mVar = this.f170866a;
            mVar.f170893d = linkedList;
            for (int i16 = 0; i16 < size; i16++) {
                Bankcard bankcard = (Bankcard) list.get(i16);
                if (bankcard.E0()) {
                    m2.j("MicroMsg.BankcardLogoHelper", "ignore balance!!", null);
                } else {
                    mVar.f170893d.add(bankcard.field_bankcardType);
                }
            }
            if (mVar.f170893d.size() > 0) {
                m2.j("MicroMsg.BankcardLogoHelper", "need fetch bank logo, %s", Integer.valueOf(mVar.f170893d.size()));
                e65.b bVarB = e65.u.b();
                jf4.f fVar = new jf4.f(mVar.f170893d);
                rg0.j1.i();
                rg0.j1.n().f345592b.a(1650, new g(this, bVarB));
                rg0.j1.i();
                rg0.j1.n().f345592b.g(fVar);
                bVarB.b();
            }
        }
        return null;
    }
}
