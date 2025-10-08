package l32;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import sf2.v0;
import wq4.om2;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f295552d;

    public h(w wVar) {
        this.f295552d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$initViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f295552d;
        om2 om2VarB3 = w.B3(wVar);
        if (om2VarB3 != null) {
            v0 v0Var = v0.f355628a;
            ss0 ss0Var = wVar.f295591d;
            Activity context = wVar.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            v0.a(v0Var, ss0Var, om2VarB3, (AppCompatActivity) context, null, null, 24, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$initViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
