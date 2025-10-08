package ou1;

import android.view.View;
import cu1.m;
import java.util.ArrayList;
import wq4.gg0;

/* loaded from: classes10.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f322486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gg0 f322487e;

    public f(g gVar, gg0 gg0Var) {
        this.f322486d = gVar;
        this.f322487e = gg0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog$updateEmotionRelativeInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f322486d;
        nu1.a.b(gVar.f322489e, 4, gVar.f322507z, gVar.A, gVar.f322492h);
        m.e(gVar.f322488d, this.f322487e, false, 0, -1, -1, "", 0, false);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog$updateEmotionRelativeInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
