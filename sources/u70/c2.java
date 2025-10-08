package u70;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes3.dex */
public final class c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f370446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f370448f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d5 f370449g;

    public c2(di5.l lVar, String str, k2 k2Var, d5 d5Var) {
        this.f370446d = lVar;
        this.f370447e = str;
        this.f370448f = k2Var;
        this.f370449g = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/profile/remark/RecommendRemarkUIC$popupImage$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f370446d;
        String str = this.f370447e;
        if (((Boolean) lVar.invoke(str)).booleanValue()) {
            k2 k2Var = this.f370448f;
            k2Var.getClass();
            kotlin.jvm.internal.o.g(str, "<set-?>");
            k2Var.f370525q = str;
            this.f370449g.dismiss();
            k2Var.f370516e = a2.f370423d;
            k2Var.f370515d = b2.f370436d;
        }
        ie0.a.h(this, "com/tencent/mm/feature/profile/remark/RecommendRemarkUIC$popupImage$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
