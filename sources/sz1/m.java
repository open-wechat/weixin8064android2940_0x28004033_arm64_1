package sz1;

import android.view.View;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FaceActionUI f359810d;

    public m(FaceActionUI faceActionUI) {
        this.f359810d = faceActionUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/facedetectaction/ui/FaceActionUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FaceActionUI faceActionUI = this.f359810d;
        if (faceActionUI.f94637J == 3) {
            faceActionUI.K6("fail", faceActionUI.C, "", faceActionUI.I);
        } else {
            rz1.u.B.a();
        }
        faceActionUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/facedetectaction/ui/FaceActionUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
