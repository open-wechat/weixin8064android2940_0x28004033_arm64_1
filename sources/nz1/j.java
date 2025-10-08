package nz1;

import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;
import com.tencent.mm.plugin.flash.FaceFlashUI;
import com.tencent.mm.plugin.flash.view.FaceFlashReflectMask;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectConfirmUI f315563d;

    public j(FaceDetectConfirmUI faceDetectConfirmUI) {
        this.f315563d = faceDetectConfirmUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object[] objArr;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FaceDetectConfirmUI faceDetectConfirmUI = this.f315563d;
        m2.j("MicroMsg.FaceDetectConfirmUI", "check_alive_type is %s", Integer.valueOf(faceDetectConfirmUI.f94531x));
        if (!s0.a(faceDetectConfirmUI)) {
            m2.e("MicroMsg.FaceDetectConfirmUI", "no camera permission. request permission", null);
            a.h(this, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i16 = faceDetectConfirmUI.f94531x;
        if (i16 == 0 || i16 == 2) {
            h70.j jVar = (h70.j) n0.c(h70.j.class);
            String string = faceDetectConfirmUI.getString(R.string.c6h);
            g70.f fVar = (g70.f) jVar;
            fVar.getClass();
            boolean zD = pp4.u.d(faceDetectConfirmUI, "android.permission.RECORD_AUDIO", true);
            if (zD) {
                objArr = null;
            } else {
                objArr = null;
                pp4.u.k(faceDetectConfirmUI, 80, new g70.e(fVar, faceDetectConfirmUI), new String[]{"android.permission.RECORD_AUDIO"}, "", "", string, null);
            }
            Boolean boolValueOf = Boolean.valueOf(zD);
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.FaceUtils", "summerper checkPermission checkAudio[%b], stack[%s], activity[%s]", boolValueOf, new c4(), faceDetectConfirmUI);
            if (!zD) {
                m2.e("MicroMsg.FaceDetectConfirmUI", "no audio permission. request permission", objArr);
                a.h(this, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        } else {
            objArr = null;
        }
        Bundle extras = faceDetectConfirmUI.getIntent().getExtras();
        if (extras != null) {
            extras.putInt("check_alive_type", faceDetectConfirmUI.f94531x);
            extras.putString("appId", faceDetectConfirmUI.f94526s);
            extras.putString("feedbackUrl", faceDetectConfirmUI.f94523p);
            extras.putString("business_tips", faceDetectConfirmUI.f94532y);
            extras.putString("business_tips_color", faceDetectConfirmUI.f94533z);
            extras.putFloat("mLight_threshold", faceDetectConfirmUI.f94525r);
            extras.putLong("confirm_page_timestamp", faceDetectConfirmUI.f94514J);
            float f16 = faceDetectConfirmUI.I;
            double d16 = f16;
            if (d16 >= 0.2d && d16 <= 0.9d) {
                FaceFlashReflectMask.f129059q = f16 / 2.0f;
            }
            m2.j("MicroMsg.FaceDetectConfirmUI", "carson check_alive_type_response is " + faceDetectConfirmUI.f94531x, objArr);
            FaceFlashUI.O6(faceDetectConfirmUI, extras, 1);
        } else {
            m2.e("MicroMsg.FaceDetectConfirmUI", "extras is null when start FaceDetectPrepareUI", objArr);
        }
        a.h(this, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
