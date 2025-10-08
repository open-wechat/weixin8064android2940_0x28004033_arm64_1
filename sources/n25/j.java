package n25;

import android.content.Context;
import android.view.View;
import b32.a1;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import pp2.f5;
import wq4.om2;

/* loaded from: classes4.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ om2 f308467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ux4.b f308468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rn0.q f308469f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f308470g;

    public j(om2 om2Var, ux4.b bVar, rn0.q qVar, Context context) {
        this.f308467d = om2Var;
        this.f308468e = bVar;
        this.f308469f = qVar;
        this.f308470g = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingFinderCollectionView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        om2 om2Var = this.f308467d;
        if (om2Var.getLong(0) != 0) {
            ux4.b bVar = this.f308468e;
            int i16 = d3.E4(bVar.getString(bVar.f25376d + 1)) ? 3 : 2;
            int i17 = this.f308469f.f347435i;
            Context context = this.f308470g;
            a1 a1Var = a1.f11528a;
            if (i17 == 119) {
                ((f5) bv4.n0.c(f5.class)).getClass();
                kotlin.jvm.internal.o.f(context, "$context");
                a1Var.r(context, om2Var, i16);
            } else {
                ((f5) bv4.n0.c(f5.class)).getClass();
                kotlin.jvm.internal.o.f(context, "$context");
                a1Var.l(context, om2Var, i16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFinderCollectionView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
