package r54;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b64.f f342522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f342523e;

    public h0(b64.f fVar, e1 e1Var) {
        this.f342522d = fVar;
        this.f342523e = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$handleErrorLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d64.j.f208434a.d(this.f342522d);
        this.f342523e.S(false);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$handleErrorLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
