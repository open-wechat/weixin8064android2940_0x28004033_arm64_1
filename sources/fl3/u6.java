package fl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerXmlToJSONDemoUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerXmlToJSONDemoUI f231495d;

    public u6(RepairerXmlToJSONDemoUI repairerXmlToJSONDemoUI) {
        this.f231495d = repairerXmlToJSONDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerXmlToJSONDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerXmlToJSONDemoUI repairerXmlToJSONDemoUI = this.f231495d;
        us4.i.d(repairerXmlToJSONDemoUI.getUICScope(), null, new t6(((MMEditText) repairerXmlToJSONDemoUI.findViewById(R.id.psp)).getText().toString(), null), 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerXmlToJSONDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
