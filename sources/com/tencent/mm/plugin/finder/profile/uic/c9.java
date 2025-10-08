package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class c9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116657d;

    public c9(lb lbVar) {
        this.f116657d = lbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleUserDesc$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lb lbVar = this.f116657d;
        if (lbVar.Q3().f123044q.getVisibility() == 0) {
            boolean z16 = lbVar.Q3().f123045r;
            fk2.p5 p5Var = fk2.p5.f230556a;
            if (z16) {
                Activity context = lbVar.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "description_fold", 1, null, false, 24, null);
            } else {
                Activity context2 = lbVar.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
                fk2.p5.e(p5Var, jzVar2 != null ? jzVar2.J3() : null, "description_unfold", 1, null, false, 24, null);
            }
            lbVar.Q3().setExpand(!lbVar.Q3().f123045r);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleUserDesc$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
