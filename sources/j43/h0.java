package j43;

import android.view.View;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import nt0.n8;
import tw4.u7;

/* loaded from: classes7.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final String f276685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f276686e;

    public h0(k0 k0Var, String str) {
        this.f276686e = k0Var;
        this.f276685d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnVoiceClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f276686e;
        i0 i0Var = k0Var.f276713u;
        if (i0Var != null) {
            boolean zF = n8.b().F();
            String str = "";
            MassSendHistoryUI massSendHistoryUI = ((u0) i0Var).f276780a;
            if (zF) {
                boolean z16 = x8.f182599a;
                String str2 = this.f276685d;
                if (str2 == null) {
                    str2 = "";
                }
                if (massSendHistoryUI.f139754i.b() && str2.equals(massSendHistoryUI.f139752g.f276709q)) {
                    MassSendHistoryUI.f139749r.a();
                    massSendHistoryUI.f139750e.setKeepScreenOn(false);
                    massSendHistoryUI.f139754i.g(false);
                } else if (massSendHistoryUI.K6(str2)) {
                    str = str2;
                }
            } else {
                u7.k(massSendHistoryUI, null);
            }
            k0Var.f276709q = str;
            k0Var.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnVoiceClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
