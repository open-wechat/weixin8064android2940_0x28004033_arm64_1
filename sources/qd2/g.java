package qd2;

import android.view.View;
import java.util.ArrayList;
import wq4.k91;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k91 f335581d;

    /* renamed from: e */
    public final /* synthetic */ int f335582e;

    /* renamed from: f */
    public final /* synthetic */ h f335583f;

    public g(k91 k91Var, int i16, h hVar) {
        this.f335581d = k91Var;
        this.f335582e = i16;
        this.f335583f = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/convert/FinderLiveSwitchRoleConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k91 k91Var = this.f335581d;
        if (k91Var.getInteger(2) != this.f335582e && (lVar = this.f335583f.f335585e) != null) {
            lVar.invoke(Integer.valueOf(k91Var.getInteger(2)));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/convert/FinderLiveSwitchRoleConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
