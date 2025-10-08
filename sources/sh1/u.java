package sh1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ph1.a1 f356396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f356397e;

    public u(ph1.a1 a1Var, w wVar) {
        this.f356396d = a1Var;
        this.f356397e = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$ConversationAdapter$onCreateViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f356396d.getAdapterPosition();
        if (adapterPosition != -1) {
            w wVar = this.f356397e;
            s sVar = (s) wVar.f356420e.get(adapterPosition);
            boolean z16 = !sVar.f356380c;
            sVar.f356380c = z16;
            wVar.f356421f += z16 ? 1 : -1;
            wVar.notifyItemChanged(adapterPosition);
            di5.a aVar = wVar.f356422g;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$ConversationAdapter$onCreateViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
