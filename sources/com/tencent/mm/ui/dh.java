package com.tencent.mm.ui;

import android.database.DataSetObserver;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class dh extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifySettingsUI f195409a;

    public dh(ServiceNotifySettingsUI serviceNotifySettingsUI) {
        this.f195409a = serviceNotifySettingsUI;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        ServiceNotifySettingsUI serviceNotifySettingsUI = this.f195409a;
        View viewFindViewById = serviceNotifySettingsUI.findViewById(R.id.i3_);
        int i16 = serviceNotifySettingsUI.f185469g.isEmpty() ? 4 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/ServiceNotifySettingsUI$3", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/ServiceNotifySettingsUI$3", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
