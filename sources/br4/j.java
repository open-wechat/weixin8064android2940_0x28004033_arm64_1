package br4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.x3;
import nt0.w1;
import nt0.wb;

/* loaded from: classes9.dex */
public final class j implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f17535d;

    public j(p pVar) {
        this.f17535d = pVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        String strS = w1.s();
        wb wbVar = wb.f314525c;
        if (wbVar.c(strS)) {
            wbVar.i(strS, "last_logout_no_pwd_ticket", "");
        }
        x3.h(new i(this.f17535d));
    }
}
