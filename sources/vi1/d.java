package vi1;

import android.view.View;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f382132d;

    public d(BizComSchIntermediateUI bizComSchIntermediateUI) {
        this.f382132d = bizComSchIntermediateUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI$go2UnknownPage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BizComSchIntermediateUI.f88453w;
        this.f382132d.R6();
        ie0.a.h(this, "com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI$go2UnknownPage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
