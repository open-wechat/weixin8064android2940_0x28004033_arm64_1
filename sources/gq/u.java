package gq;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;

/* loaded from: classes10.dex */
public final class u extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, View itemView) {
        super(wVar, itemView, wVar.f255278g, new GridLayoutManager(itemView.getContext(), wVar.f255278g.f255235b));
        kotlin.jvm.internal.o.g(itemView, "itemView");
    }

    @Override // gq.t
    public void i(dq.t0 groupModel) {
        kotlin.jvm.internal.o.g(groupModel, "groupModel");
        super.i(groupModel);
    }
}
