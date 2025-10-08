package nz1;

import android.view.View;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectUI f315570d;

    public q(FaceDetectUI faceDetectUI) {
        this.f315570d = faceDetectUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/facedetect/ui/FaceDetectUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.FaceDetectUI", "hy: user cancelled with left button", null);
        int i16 = FaceDetectUI.A;
        FaceDetectUI faceDetectUI = this.f315570d;
        faceDetectUI.getClass();
        m2.j("MicroMsg.FaceDetectUI", "onUserCancel", null);
        lz1.h currentMotionCancelInfo = faceDetectUI.f94544r.getCurrentMotionCancelInfo();
        faceDetectUI.K6(1, currentMotionCancelInfo.f301490a, currentMotionCancelInfo.f301491b, null);
        a.h(this, "com/tencent/mm/plugin/facedetect/ui/FaceDetectUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
