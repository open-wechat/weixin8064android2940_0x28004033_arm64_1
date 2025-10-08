package n25;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class x implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f308532a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qn4.c f308533b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f308534c;

    public x(i40.d0 d0Var, qn4.c cVar, Context context) {
        this.f308532a = d0Var;
        this.f308533b = cVar;
        this.f308534c = context;
    }

    @Override // i40.f0
    public void fail() {
        en4.c cVar;
        en4.d dVarK;
        en4.c cVar2;
        en4.d dVarK2;
        m2.j("ChattingGameCardView", "openLiteApp fail %s. fallback to H5", this.f308532a.f266620a);
        qn4.c cVar3 = this.f308533b;
        bn4.b bVarM = cVar3.m();
        String strM = (bVarM == null || (cVar2 = (en4.c) bVarM.getCustom(bVarM.f17155e + 39)) == null || (dVarK2 = cVar2.k()) == null) ? null : dVarK2.m();
        if (strM == null || strM.length() == 0) {
            return;
        }
        Intent intent = new Intent();
        bn4.b bVarM2 = cVar3.m();
        intent.putExtra("rawUrl", (bVarM2 == null || (cVar = (en4.c) bVarM2.getCustom(bVarM2.f17155e + 39)) == null || (dVarK = cVar.k()) == null) ? null : dVarK.m());
        oq4.l.j(this.f308534c, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("ChattingGameCardView", "openLiteApp success %s.", this.f308532a.f266620a);
    }
}
