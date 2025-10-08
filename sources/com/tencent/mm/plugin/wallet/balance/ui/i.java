package com.tencent.mm.plugin.wallet.balance.ui;

import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class i implements o4 {

    /* renamed from: d */
    public final /* synthetic */ k f167872d;

    public i(k kVar) {
        this.f167872d = kVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        int i16 = 0;
        for (rf4.e eVar : this.f167872d.f167879d.f345013j.f344986a) {
            if (!x8.K0(eVar.f344996a)) {
                if (x8.K0(eVar.f344997b)) {
                    g4Var.f(i16, eVar.f344996a);
                } else {
                    g4Var.p(i16, eVar.f344996a, eVar.f344997b, 0);
                }
            }
            i16++;
        }
    }
}
