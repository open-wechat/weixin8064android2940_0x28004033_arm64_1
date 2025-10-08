package j43;

import android.view.View;
import com.tencent.mm.plugin.masssend.ui.RepairerMassSendTipUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class r2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMassSendTipUI f276755d;

    public r2(RepairerMassSendTipUI repairerMassSendTipUI) {
        this.f276755d = repairerMassSendTipUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View p06) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p06);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/RepairerMassSendTipUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(p06, "p0");
        int i16 = RepairerMassSendTipUI.e;
        this.f276755d.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/RepairerMassSendTipUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
