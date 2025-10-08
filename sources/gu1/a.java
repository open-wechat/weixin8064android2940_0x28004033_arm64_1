package gu1;

import android.view.View;
import com.tencent.mm.plugin.emoji.ui.p0;
import dq.u0;
import gq.j0;
import gq.r0;
import kotlin.jvm.internal.o;
import s65.x;

/* loaded from: classes10.dex */
public final class a extends r0 {

    /* renamed from: f */
    public final /* synthetic */ e f256099f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, View itemView, j0 j0Var) {
        super(itemView, j0Var);
        o.g(itemView, "itemView");
        this.f256099f = eVar;
    }

    @Override // gq.r0
    public void h(u0 item) {
        o.g(item, "item");
        super.h(item);
        View view = this.itemView;
        e eVar = this.f256099f;
        view.setEnabled(eVar.f256105g != p0.EDIT);
        int iA = eVar.f256105g == p0.DRAGGING ? x.a(this.itemView.getContext(), 7.0f) : 0;
        this.itemView.setPadding(iA, iA, iA, iA);
    }
}
