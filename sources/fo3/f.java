package fo3;

import android.view.View;
import com.tencent.mm.plugin.scanner.ui.widget.BaseScrollTabView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseScrollTabView f232387d;

    /* renamed from: e */
    public final /* synthetic */ int f232388e;

    /* renamed from: f */
    public final /* synthetic */ View f232389f;

    public f(BaseScrollTabView baseScrollTabView, int i16, View view) {
        this.f232387d = baseScrollTabView;
        this.f232388e = i16;
        this.f232389f = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/widget/BaseScrollTabView$initTabClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseScrollTabView baseScrollTabView = this.f232387d;
        if (!baseScrollTabView.f150329f) {
            m2.s("MicroMsg.BaseScrollTabView", "onTabClick not enableSwitchTab", null);
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/widget/BaseScrollTabView$initTabClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        baseScrollTabView.setCanVibrate(true);
        int i16 = this.f232388e;
        m2.j("MicroMsg.BaseScrollTabView", "onTabClick index: %d", Integer.valueOf(i16));
        g gVar = (g) ph5.n0.Y(baseScrollTabView.f150330g, i16);
        if (gVar != null) {
            gVar.getF150436e();
            baseScrollTabView.getClass();
        }
        baseScrollTabView.j(i16, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/widget/BaseScrollTabView$initTabClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
