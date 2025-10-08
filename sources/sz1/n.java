package sz1;

import android.view.View;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FaceActionUI f359811d;

    public n(FaceActionUI faceActionUI) {
        this.f359811d = faceActionUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/facedetectaction/ui/FaceActionUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.FaceActionUI", "click mUploadFailedConfig", null);
        FaceActionUI faceActionUI = this.f359811d;
        faceActionUI.f94654x = true;
        faceActionUI.K6("fail", faceActionUI.C, "", faceActionUI.I);
        ie0.a.h(this, "com/tencent/mm/plugin/facedetectaction/ui/FaceActionUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
