package com.tencent.mm.plugin.transvoice.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import gw0.u;
import wq4.oh3;

/* loaded from: classes7.dex */
public class c implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f165381a;

    /* renamed from: b */
    public final /* synthetic */ e f165382b;

    public c(e eVar, String str) {
        this.f165382b = eVar;
        this.f165381a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        String str = this.f165381a;
        e eVar = this.f165382b;
        if (i16 == 0 && fVar.f66521b == 0) {
            u uVar = eVar.f165389e;
            if (uVar != null) {
                uVar.c(((oh3) fVar.f66523d).f406564d.i(), true, ((oh3) fVar.f66523d).f406565e);
            }
            oh3 oh3Var = (oh3) fVar.f66523d;
            if (oh3Var.f406565e) {
                u uVar2 = eVar.f165389e;
                if (uVar2 != null) {
                    uVar2.e(0);
                    eVar.f165389e = null;
                }
            } else {
                e.a(eVar, str, oh3Var.f406568h, oh3Var.f406566f);
            }
            ((oh3) fVar.f66523d).f406564d.i();
            boolean z16 = ((oh3) fVar.f66523d).f406565e;
        } else if (i16 == 2) {
            Context context = a3.f181960a;
            int i17 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.mum);
            b4Var.c();
            u uVar3 = eVar.f165389e;
            if (uVar3 != null) {
                uVar3.c(str, false, true);
                eVar.f165389e.e(0);
            }
        }
        return fVar;
    }
}
