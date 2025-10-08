package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class fj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ List f195507d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f195508e;

    /* renamed from: f */
    public final /* synthetic */ String f195509f;

    /* renamed from: g */
    public final /* synthetic */ TipUseDuplicateGroupUI f195510g;

    public fj(List list, ArrayList arrayList, String str, TipUseDuplicateGroupUI tipUseDuplicateGroupUI) {
        this.f195507d = list;
        this.f195508e = arrayList;
        this.f195509f = str;
        this.f195510g = tipUseDuplicateGroupUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/TipUseDuplicateGroupUI$onCreate$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        List list = this.f195507d;
        int size = list.size();
        int size2 = this.f195508e.size();
        StringBuilder sb6 = new StringBuilder("selectedContactCount: ");
        sb6.append(size);
        sb6.append(", alreadyExistedGroupCount: ");
        sb6.append(size2);
        sb6.append(", createGroupSessionId: ");
        String str = this.f195509f;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TipUseDuplicateGroupUI", sb6.toString(), null);
        ah0.v.J(null, new ej(size2, size, str));
        TipUseDuplicateGroupUI activity = this.f195510g;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((i45.s0) d05.z.f207384a.a(activity).a(i45.s0.class)).I3(list);
        ie0.a.h(this, "com/tencent/mm/ui/TipUseDuplicateGroupUI$onCreate$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
