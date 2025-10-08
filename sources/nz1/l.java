package nz1;

import android.view.View;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectConfirmUI f315564d;

    public l(FaceDetectConfirmUI faceDetectConfirmUI) {
        this.f315564d = faceDetectConfirmUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FaceDetectConfirmUI.T;
        this.f315564d.L6();
        a.h(this, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
