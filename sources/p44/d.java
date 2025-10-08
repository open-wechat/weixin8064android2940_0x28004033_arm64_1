package p44;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsSettingUI;
import com.tencent.mm.plugin.test.ExMainSettings;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExMainSettings f324395d;

    public d(ExMainSettings exMainSettings) {
        this.f324395d = exMainSettings;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/test/ExMainSettings$initList$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsSettingUI.h;
        Intent intent = new Intent(this.f324395d, (Class<?>) SnsSettingUI.class);
        ExMainSettings exMainSettings = this.f324395d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(exMainSettings, arrayList2.toArray(), "com/tencent/mm/plugin/test/ExMainSettings$initList$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        exMainSettings.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(exMainSettings, "com/tencent/mm/plugin/test/ExMainSettings$initList$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/test/ExMainSettings$initList$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
