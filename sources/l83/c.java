package l83;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.a2;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.u0;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f296599d;

    public c(h hVar) {
        this.f296599d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        boolean zBooleanValue;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/avatar_view/MultiTalkAvatarControlLayout$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f296599d;
        com.tencent.mm.plugin.multitalk.ui.b0 viewModel = hVar.getViewModel();
        if (kotlin.jvm.internal.o.b(viewModel.f141454n.getValue(), Boolean.TRUE)) {
            m2.j("MicroMsg.MT.MultiTalkUIViewModel", "onSwitchCameraClick: switchCam", null);
            e3.aa().a();
            boolean zE = e3.aa().e();
            androidx.lifecycle.j0 j0Var = viewModel.f141461u;
            androidx.lifecycle.g0 g0Var = viewModel.f141462v;
            if (zE) {
                StringBuilder sb6 = new StringBuilder("onSwitchCameraClick: backCamVBState ");
                sb6.append(viewModel.f141460t);
                sb6.append(", ");
                Boolean bool = (Boolean) g0Var.getValue();
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                sb6.append(bool.booleanValue());
                m2.j("MicroMsg.MT.MultiTalkUIViewModel", sb6.toString(), null);
                Boolean bool2 = (Boolean) g0Var.getValue();
                zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                viewModel.f141460t = zBooleanValue;
                Map miniInfoHolder = e3.sa().V;
                kotlin.jvm.internal.o.f(miniInfoHolder, "miniInfoHolder");
                ((HashMap) miniInfoHolder).put("back_cam_vb", Boolean.valueOf(zBooleanValue));
                j0Var.postValue(Boolean.valueOf(viewModel.f141459s));
                a2 a2VarN = e3.sa().n();
                if (a2VarN != null) {
                    a2VarN.i(viewModel.f141459s);
                }
            } else {
                StringBuilder sb7 = new StringBuilder("onSwitchCameraClick: frontCamVBState ");
                sb7.append(viewModel.f141459s);
                sb7.append(", ");
                Boolean bool3 = (Boolean) g0Var.getValue();
                if (bool3 == null) {
                    bool3 = Boolean.FALSE;
                }
                sb7.append(bool3.booleanValue());
                m2.j("MicroMsg.MT.MultiTalkUIViewModel", sb7.toString(), null);
                Boolean bool4 = (Boolean) g0Var.getValue();
                zBooleanValue = bool4 != null ? bool4.booleanValue() : false;
                viewModel.f141459s = zBooleanValue;
                Map miniInfoHolder2 = e3.sa().V;
                kotlin.jvm.internal.o.f(miniInfoHolder2, "miniInfoHolder");
                ((HashMap) miniInfoHolder2).put("front_cam_vb", Boolean.valueOf(zBooleanValue));
                j0Var.postValue(Boolean.valueOf(viewModel.f141460t));
                a2 a2VarN2 = e3.sa().n();
                if (a2VarN2 != null) {
                    a2VarN2.i(viewModel.f141460t);
                }
            }
            u0.a(7);
        } else {
            m2.s("MicroMsg.MT.MultiTalkUIViewModel", "onSwitchCameraClick: cam not open", null);
        }
        if (e3.aa().e()) {
            MultiTalkSmallControlIconLayout cameraSwitcher = hVar.getCameraSwitcher();
            Context context = hVar.getContext();
            cameraSwitcher.setContentDescription(context != null ? context.getString(R.string.h1s) : null);
        } else {
            MultiTalkSmallControlIconLayout cameraSwitcher2 = hVar.getCameraSwitcher();
            Context context2 = hVar.getContext();
            cameraSwitcher2.setContentDescription(context2 != null ? context2.getString(R.string.f48394h11) : null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/avatar_view/MultiTalkAvatarControlLayout$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
