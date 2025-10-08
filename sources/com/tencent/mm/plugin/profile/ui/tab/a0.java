package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f145166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f145167e;

    public a0(v vVar, String str) {
        this.f145167e = vVar;
        this.f145166d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, InstantiationException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderController$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f145166d;
        v vVar = this.f145167e;
        vVar.getClass();
        int i16 = com.tencent.mm.storage.i1.f183472b;
        int i17 = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).i(vVar.f145378q);
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).r(vVar.f145371g, vVar.f145378q, str, 8, i17, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23044, 2, vVar.f145378q, Integer.valueOf(vVar.f145383v), Integer.valueOf(i16), str, Integer.valueOf(i17), 1, "");
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderController$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
