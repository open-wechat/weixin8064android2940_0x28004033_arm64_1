package ki3;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.tencent.mm.plugin.xlabeffect.XLabEffectSettingView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class c3 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ d3 f289990d;

    public c3(d3 d3Var) {
        this.f289990d = d3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/RecordBeautifyPlugin$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        d3 d3Var = this.f289990d;
        o9.i iVar = new o9.i(d3Var.f290002d.getContext(), 0);
        Window window = iVar.getWindow();
        if (window != null) {
            window.clearFlags(2);
        }
        Context context = d3Var.f290002d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        XLabEffectSettingView xLabEffectSettingView = new XLabEffectSettingView(context);
        xLabEffectSettingView.setCameraView(d3Var.f290004f);
        iVar.setContentView(xLabEffectSettingView);
        iVar.show();
        ie0.a.i(true, this, "com/tencent/mm/plugin/recordvideo/plugin/RecordBeautifyPlugin$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
