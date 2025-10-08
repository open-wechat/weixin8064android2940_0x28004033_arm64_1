package com.tencent.mm.plugin.setting.ui.setting;

import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class oj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsPersonalInfoPreviewUI f151881d;

    public oj(SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI) {
        this.f151881d = settingsPersonalInfoPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$initView$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI = this.f151881d;
        List<q01.b> list = settingsPersonalInfoPreviewUI.f151192f;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            for (q01.b bVar : list) {
                StringBuilder sb6 = new StringBuilder();
                if (!TextUtils.isEmpty(bVar.f332030f)) {
                    sb6.append(bVar.f332030f);
                }
                if (!TextUtils.isEmpty(bVar.f332031g)) {
                    sb6.append(" ");
                    sb6.append(bVar.f332031g);
                }
                if (!TextUtils.isEmpty(bVar.f332032h)) {
                    sb6.append(" ");
                    sb6.append(bVar.f332032h);
                }
                if (!TextUtils.isEmpty(bVar.f332038q)) {
                    sb6.append(" ");
                    sb6.append(bVar.f332038q);
                }
                if (!TextUtils.isEmpty(bVar.f332034m)) {
                    sb6.append(" ");
                    sb6.append(bVar.f332034m);
                }
                String str = bVar.f332035n + '\uff0c' + bVar.f332036o;
                String string = sb6.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                arrayList2.add(new lj(settingsPersonalInfoPreviewUI, str, string, ""));
            }
            AppCompatActivity context = settingsPersonalInfoPreviewUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string2 = settingsPersonalInfoPreviewUI.getString(R.string.ipa);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = settingsPersonalInfoPreviewUI.getString(R.string.iwc);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            new kj(settingsPersonalInfoPreviewUI, context, string2, string3, new ArrayList(arrayList2)).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$initView$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
