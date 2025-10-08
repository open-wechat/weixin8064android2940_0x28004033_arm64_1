package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class bm implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f97453e;

    public bm(c75.s0 s0Var, sf2.r1 r1Var) {
        this.f97452d = s0Var;
        this.f97453e = r1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws JSONException, IOException {
        xm2.m7 playInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$onBindViewHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        c75.s0 s0Var = this.f97452d;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        oe2.p4 p4Var = (finderVideoLayout == null || (playInfo = finderVideoLayout.getPlayInfo()) == null) ? null : playInfo.f425063c;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        com.tencent.mm.plugin.finder.viewmodel.component.n9 n9Var = (com.tencent.mm.plugin.finder.viewmodel.component.n9) d05.z.f207384a.a((MMActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.n9.class);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        n9Var.C3(context2, this.f97453e, p4Var, s0Var);
        s0Var.l().requestLayout();
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$onBindViewHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
