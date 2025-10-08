package vl3;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.ringtone.uic.o0;
import com.tencent.mm.plugin.ringtone.uic.t0;
import com.tencent.mm.plugin.ringtone.uic.u0;
import com.tencent.mm.plugin.ringtone.uic.v0;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f384309d;

    /* renamed from: e */
    public final /* synthetic */ a f384310e;

    /* renamed from: f */
    public final /* synthetic */ c f384311f;

    public d(e eVar, a aVar, c cVar) {
        this.f384309d = eVar;
        this.f384310e = aVar;
        this.f384311f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/data/ExclusiveConverter$initUserLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f384309d.f384314e;
        if (bVar != null) {
            a ringback = this.f384310e;
            kotlin.jvm.internal.o.g(ringback, "ringback");
            c holder = this.f384311f;
            kotlin.jvm.internal.o.g(holder, "holder");
            c2 c2Var = holder.f20432f;
            kotlin.jvm.internal.o.e(c2Var, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerAdapter<com.tencent.mm.plugin.ringtone.data.ExclusiveConvertData>");
            a aVar = (a) ((WxRecyclerAdapter) c2Var).getData().get(holder.getLayoutPosition());
            v0 v0Var = ((o0) bVar).f149119a;
            v0Var.getClass();
            String str = aVar.f384297d.f438757d;
            if (str != null) {
                i1 i1Var = new i1((Context) v0Var.getContext(), 1, true);
                i1Var.f198461i = new t0(v0Var);
                i1Var.f198469q = new u0(str, v0Var, aVar);
                i1Var.s(false);
                i1Var.e(false);
                i1Var.u();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/data/ExclusiveConverter$initUserLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
