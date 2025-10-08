package oz2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class j4 implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ l4 f323347a;

    public j4(l4 l4Var) {
        this.f323347a = l4Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a2h, viewGroup, false);
        l4 l4Var = this.f323347a;
        h4 h4Var = l4Var.D;
        kotlin.jvm.internal.o.e(h4Var, "null cannot be cast to non-null type com.tencent.mm.plugin.label.ui.HeaderAddDataItem.HeaderAddViewHolder");
        kotlin.jvm.internal.o.d(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.hs1);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((LinearLayout) viewFindViewById).setOnClickListener(new i4(l4Var));
        viewInflate.setTag(h4Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) {
    }
}
