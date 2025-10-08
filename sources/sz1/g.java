package sz1;

import android.view.View;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f359800d;

    public g(i iVar) {
        this.f359800d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/facedetectaction/ui/FaceActionUI$2$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.FaceActionUI", "click retry", null);
        FaceActionUI faceActionUI = this.f359800d.f359806h.f359807a;
        int i16 = FaceActionUI.K;
        faceActionUI.getClass();
        rz1.u.B.b(false);
        uz1.q qVar = faceActionUI.A;
        if (qVar != null) {
            qVar.c();
        }
        faceActionUI.f94639f.setVisibility(8);
        faceActionUI.f94641h.setVisibility(8);
        faceActionUI.f94638e.setVisibility(0);
        faceActionUI.M6();
        rz1.u.B.c(faceActionUI);
        ie0.a.h(this, "com/tencent/mm/plugin/facedetectaction/ui/FaceActionUI$2$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
