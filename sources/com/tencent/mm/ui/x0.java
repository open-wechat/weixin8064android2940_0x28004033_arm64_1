package com.tencent.mm.ui;

import android.database.DataSetObserver;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class x0 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandNotifySettingsUI f199130a;

    public x0(AppBrandNotifySettingsUI appBrandNotifySettingsUI) {
        this.f199130a = appBrandNotifySettingsUI;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        AppBrandNotifySettingsUI appBrandNotifySettingsUI = this.f199130a;
        View viewFindViewById = appBrandNotifySettingsUI.findViewById(R.id.i3_);
        int i16 = appBrandNotifySettingsUI.f184985f.isEmpty() ? 4 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/AppBrandNotifySettingsUI$4", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/AppBrandNotifySettingsUI$4", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
