package iz2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import java.util.ArrayList;
import vr.v1;

/* loaded from: classes4.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275205d;

    public c(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI) {
        this.f275205d = kidsWatchRegGetInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegGetInfoUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = KidsWatchRegGetInfoUI.f134664u;
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275205d;
        kidsWatchRegGetInfoUI.getClass();
        ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).ya(kidsWatchRegGetInfoUI);
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegGetInfoUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
