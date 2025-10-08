package nz1;

import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;
import com.tencent.mm.sdk.platformtools.m2;
import eo.r0;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectConfirmUI f315554d;

    public b(FaceDetectConfirmUI faceDetectConfirmUI) {
        this.f315554d = faceDetectConfirmUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FaceDetectConfirmUI faceDetectConfirmUI = this.f315554d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            Object[] objArr = new Object[1];
            String str = faceDetectConfirmUI.f94526s;
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            String str2 = faceDetectConfirmUI.f94524q + "?customInfo=" + r0.b(String.format("appid=%s", objArr), rv.f32703b);
            m2.j("MicroMsg.FaceDetectConfirmUI", "jump realUrl: %s", str2);
            FaceDetectConfirmUI.K6(faceDetectConfirmUI, str2);
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceDetectConfirmUI", e16, "jumpToWebView exception", new Object[0]);
        }
        a.h(this, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
