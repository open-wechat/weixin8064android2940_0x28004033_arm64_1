package iz2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegRebindUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegRebindUI f275231d;

    public y(KidsWatchRegRebindUI kidsWatchRegRebindUI) {
        this.f275231d = kidsWatchRegRebindUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = KidsWatchRegRebindUI.f134691r;
        KidsWatchRegRebindUI kidsWatchRegRebindUI = this.f275231d;
        kidsWatchRegRebindUI.getClass();
        Intent intent = new Intent(kidsWatchRegRebindUI, (Class<?>) KidsWatchRegGetInfoUI.class);
        String str = kidsWatchRegRebindUI.f134692e;
        if (str == null) {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
        intent.putExtra("intent.key.login.url", str);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(kidsWatchRegRebindUI, arrayList2.toArray(), "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI", "goBackRegUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        kidsWatchRegRebindUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(kidsWatchRegRebindUI, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI", "goBackRegUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
