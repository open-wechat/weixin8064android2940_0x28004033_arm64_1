package n25;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qn4.c f308535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308536e;

    public y(qn4.c cVar, Context context) {
        this.f308535d = cVar;
        this.f308536e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        en4.c cVar;
        en4.d dVarK;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingGameCardView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qn4.c cVar2 = this.f308535d;
        fn4.d dVarP = cVar2.p();
        String string = dVarP != null ? dVarP.getString(dVarP.f437858d + 0) : null;
        boolean z16 = string == null || string.length() == 0;
        Context context = this.f308536e;
        if (z16) {
            bn4.b bVarM = cVar2.m();
            String strM = (bVarM == null || (cVar = (en4.c) bVarM.getCustom(bVarM.f17155e + 39)) == null || (dVarK = cVar.k()) == null) ? null : dVarK.m();
            if (!(strM == null || strM.length() == 0)) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", strM);
                oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            }
        } else {
            i40.d0 d0Var = new i40.d0();
            d0Var.f266620a = string;
            fn4.d dVarP2 = cVar2.p();
            d0Var.f266621b = dVarP2 != null ? dVarP2.p() : null;
            fn4.d dVarP3 = cVar2.p();
            d0Var.f266622c = dVarP3 != null ? dVarP3.r() : null;
            fn4.d dVarP4 = cVar2.p();
            d0Var.f266625f = dVarP4 != null ? dVarP4.o() : null;
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(context, d0Var, new x(d0Var, cVar2, context));
        }
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingGameCardView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
