package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f145935d;

    public e(k kVar) {
        this.f145935d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/MallEditText$MobileHistoryAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hh3.e.da().ma(null);
        k kVar = this.f145935d;
        kVar.f145982i.setInput(null);
        MallEditText mallEditText = kVar.f145982i;
        k kVar2 = mallEditText.f145873m;
        kVar2.f145979f = new LinkedList();
        ((ArrayList) kVar2.f145977d).clear();
        kVar2.f145978e = false;
        mallEditText.f145873m.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/MallEditText$MobileHistoryAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
