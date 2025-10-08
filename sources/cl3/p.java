package cl3;

import android.os.Looper;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f24916d;

    public p(RepairerBlockDetectUI repairerBlockDetectUI) {
        this.f24916d = repairerBlockDetectUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerBlockDetectUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pl3.f fVar = pl3.i.f328217j;
        pl3.i iVarB = fVar.b();
        iVarB.getClass();
        fVar.a().clear();
        Looper.getMainLooper().setMessageLogging(iVarB.f328228i);
        iVarB.f328227h = true;
        boolean z16 = fVar.b().f328227h;
        int i16 = RepairerBlockDetectUI.f;
        this.f24916d.M6(z16);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerBlockDetectUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
