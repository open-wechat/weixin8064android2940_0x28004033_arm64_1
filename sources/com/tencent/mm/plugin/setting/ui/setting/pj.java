package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class pj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsPersonalInfoPreviewUI f151912d;

    public pj(SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI) {
        this.f151912d = settingsPersonalInfoPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$initView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        List listX0 = d01.k.aa().x0();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listX0, 10));
        Iterator it = listX0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI = this.f151912d;
            if (!zHasNext) {
                AppCompatActivity context = settingsPersonalInfoPreviewUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                String string = settingsPersonalInfoPreviewUI.getString(R.string.isk);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String string2 = settingsPersonalInfoPreviewUI.getString(R.string.iwd);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                new kj(settingsPersonalInfoPreviewUI, context, string, string2, new ArrayList(arrayList2)).show();
                ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$initView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            d01.h hVar = (d01.h) it.next();
            String field_name = hVar.field_name;
            kotlin.jvm.internal.o.f(field_name, "field_name");
            String field_devicetype = hVar.field_devicetype;
            kotlin.jvm.internal.o.f(field_devicetype, "field_devicetype");
            arrayList2.add(new lj(settingsPersonalInfoPreviewUI, field_name, field_devicetype, qp4.m1.f(settingsPersonalInfoPreviewUI.getContext(), hVar.field_createtime * 1000, true).toString()));
        }
    }
}
