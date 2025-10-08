package com.tencent.mm.plugin.transvoice.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import gw0.u;
import wq4.do6;

/* loaded from: classes7.dex */
public class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f165379a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f165380b;

    public b(e eVar, String str) {
        this.f165380b = eVar;
        this.f165379a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        com.tencent.mm.protobuf.g gVar = ((do6) fVar.f66523d).f397474d;
        String str = this.f165379a;
        e eVar = this.f165380b;
        if (i16 == 0 && fVar.f66521b == 0) {
            e.a(eVar, str, gVar, com.tencent.mm.protobuf.g.b(new byte[0]));
            com.tencent.mm.protobuf.g gVar2 = ((do6) fVar.f66523d).f397474d;
            if (gVar2 != null) {
                String strI = gVar2.i();
                g gVar3 = g.f165402J;
                gVar3.getClass();
                gVar3.H = strI;
            }
        } else if (fVar.f66521b == -104) {
            u uVar = eVar.f165389e;
            if (uVar != null) {
                uVar.c(str, true, true);
                eVar.f165389e.e(0);
            }
        } else {
            Context context = a3.f181960a;
            int i17 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.mum);
            b4Var.c();
            g.f165402J.I = 1;
            u uVar2 = eVar.f165389e;
            if (uVar2 != null) {
                uVar2.c(str, false, true);
                eVar.f165389e.e(0);
            }
        }
        return fVar;
    }
}
