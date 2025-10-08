package l83;

import android.view.View;
import com.tencent.mm.plugin.multitalk.model.a2;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f296601d;

    public d(h hVar) {
        this.f296601d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/avatar_view/MultiTalkAvatarControlLayout$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.multitalk.ui.b0 viewModel = this.f296601d.getViewModel();
        StringBuilder sb6 = new StringBuilder("onVirtualBackgroundClick: cut state: ");
        androidx.lifecycle.g0 g0Var = viewModel.f141462v;
        sb6.append(g0Var.getValue());
        m2.j("MicroMsg.MT.MultiTalkUIViewModel", sb6.toString(), null);
        Boolean bool = (Boolean) g0Var.getValue();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue = bool.booleanValue();
        a2 a2VarN = e3.sa().n();
        if (a2VarN != null) {
            a2VarN.i(!zBooleanValue);
        }
        boolean z16 = !zBooleanValue;
        viewModel.f141461u.postValue(Boolean.valueOf(z16));
        if (e3.aa().e()) {
            viewModel.f141459s = z16;
            Map miniInfoHolder = e3.sa().V;
            kotlin.jvm.internal.o.f(miniInfoHolder, "miniInfoHolder");
            ((HashMap) miniInfoHolder).put("front_cam_vb", Boolean.valueOf(z16));
        } else {
            viewModel.f141460t = z16;
            Map miniInfoHolder2 = e3.sa().V;
            kotlin.jvm.internal.o.f(miniInfoHolder2, "miniInfoHolder");
            ((HashMap) miniInfoHolder2).put("back_cam_vb", Boolean.valueOf(z16));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/avatar_view/MultiTalkAvatarControlLayout$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
