package iz2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes12.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275214d;

    public j(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI) {
        this.f275214d = kidsWatchRegGetInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegGetInfoUI$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "click reg button", null);
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275214d;
        String string = kidsWatchRegGetInfoUI.getString(R.string.yv);
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI2 = this.f275214d;
        kidsWatchRegGetInfoUI.f134675r = e1.P(kidsWatchRegGetInfoUI, string, kidsWatchRegGetInfoUI2.getString(R.string.zq), true, true, null);
        a45.f fVarB = a45.f.b(kidsWatchRegGetInfoUI2.K6().f234347n);
        fVarB.f1004f = 1;
        fVarB.f1003e = 32;
        fVarB.f999a = true;
        fVarB.d(new i(kidsWatchRegGetInfoUI2));
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegGetInfoUI$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
