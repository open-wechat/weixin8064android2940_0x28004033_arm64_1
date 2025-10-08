package nz1;

import android.content.Intent;
import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;
import com.tencent.mm.sdk.platformtools.m2;
import eo.r0;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f315565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceDetectConfirmUI f315566e;

    public m(FaceDetectConfirmUI faceDetectConfirmUI, int i16) {
        this.f315566e = faceDetectConfirmUI;
        this.f315565d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FaceDetectConfirmUI faceDetectConfirmUI = this.f315566e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            String str = faceDetectConfirmUI.f94523p + "?customInfo=" + r0.b(String.format("appid=%s;errcode=%d", faceDetectConfirmUI.f94526s, Integer.valueOf(this.f315565d)), rv.f32703b);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(faceDetectConfirmUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceDetectConfirmUI", e16, "face start feedback webview exception", new Object[0]);
        }
        a.h(this, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
