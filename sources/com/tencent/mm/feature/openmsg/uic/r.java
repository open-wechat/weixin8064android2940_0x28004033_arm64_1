package com.tencent.mm.feature.openmsg.uic;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f63421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f63422e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f63423f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f63424g;

    public r(v vVar, int i16, WxRecyclerAdapter wxRecyclerAdapter, ArrayList arrayList) {
        this.f63421d = vVar;
        this.f63422e = i16;
        this.f63423f = wxRecyclerAdapter;
        this.f63424g = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openmsg/uic/OpenMsgByAppBrandUIC$onCreate$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f63421d;
        vVar.J3().a().setVisibility(8);
        v.I3(vVar, this.f63422e);
        ArrayList arrayList2 = this.f63424g;
        WxRecyclerAdapter wxRecyclerAdapter = this.f63423f;
        wxRecyclerAdapter.A0(arrayList2);
        wxRecyclerAdapter.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/feature/openmsg/uic/OpenMsgByAppBrandUIC$onCreate$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
