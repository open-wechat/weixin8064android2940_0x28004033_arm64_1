package rs2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;
import wq4.gk0;

/* loaded from: classes9.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f349192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f349193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gk0 f349194f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f349195g;

    public y0(View view, b1 b1Var, gk0 gk0Var, int i16) {
        this.f349192d = view;
        this.f349193e = b1Var;
        this.f349194f = gk0Var;
        this.f349195g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ft4.f stateCenter;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem$updateRelevantSearchBar$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f349192d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BaseMvvmActivity baseMvvmActivityA = lb3.a.a(context);
        if (baseMvvmActivityA != null && (stateCenter = baseMvvmActivityA.getStateCenter()) != null) {
            b1 b1Var = this.f349193e;
            String strG = b1Var.g();
            kotlin.jvm.internal.o.f(strG, "getQuery(...)");
            b1Var.getClass();
            stateCenter.v(new tc0.f(strG, es2.p.f223688d, b1Var.f283911i, this.f349194f, this.f349195g, 32, b1Var.f283918p, false, 128, null));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem$updateRelevantSearchBar$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
