package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class zb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ac f164490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f164491e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.w f164492f;

    public zb(ac acVar, WxRecyclerAdapter wxRecyclerAdapter, c75.w wVar) {
        this.f164490d = acVar;
        this.f164491e = wxRecyclerAdapter;
        this.f164492f = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment$NotificationMsgLoader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ac acVar = this.f164490d;
        ArrayList arrayList2 = acVar.f163779c;
        int size = arrayList2.size();
        ArrayList arrayList3 = acVar.f163780d;
        int size2 = arrayList3.size();
        arrayList2.clear();
        r44.f0 f0Var = r44.f0.f341985a;
        arrayList2.addAll(f0Var.m());
        arrayList3.clear();
        arrayList3.addAll(f0Var.n());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusLikeListActivity", "reInit: old=[" + size + ',' + size2 + "], new=[" + arrayList2.size() + ',' + arrayList3.size() + ']', null);
        acVar.f163781e = size;
        acVar.f163782f = size2;
        acVar.f163783g = null;
        acVar.f163784h = null;
        c75.n0.d0(this.f164491e, this.f164492f.getItemId(), false, 2, null);
        acVar.b();
        f64.o oVar = f64.o.f226133a;
        int i16 = TextStatusLikeListFragment.f163706y;
        b64.f fVarE = f0Var.E();
        String str = fVarE != null ? fVarE.field_StatusID : null;
        f64.o.f(oVar, 11L, null, null, 0L, str == null ? "" : str, 0L, 46, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment$NotificationMsgLoader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
