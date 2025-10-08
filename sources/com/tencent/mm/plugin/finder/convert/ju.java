package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class ju implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f98154d;

    /* renamed from: e */
    public final /* synthetic */ tu f98155e;

    public ju(c75.s0 s0Var, tu tuVar) {
        this.f98154d = s0Var;
        this.f98155e = tuVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f98154d;
        if (!((com.tencent.mm.plugin.finder.feed.kr) s0Var.f20435i).f101354f.isEmpty()) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tu.o(this.f98155e, context, 4, s0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
