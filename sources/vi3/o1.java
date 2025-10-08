package vi3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382658d;

    public o1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout) {
        this.f382658d = professionalCameraKitPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/ProfessionalCameraKitPluginLayout$updateRecordTipByAudioPermission$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "updateRecordTipByAudioPermission: recordPlugin click event invoke", null);
        int i16 = ProfessionalCameraKitPluginLayout.f146637p1;
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382658d;
        professionalCameraKitPluginLayout.setCheckAudioPermission(true);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = professionalCameraKitPluginLayout.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((g70.f) jVar).getClass();
        pp4.u.g((Activity) context);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/ProfessionalCameraKitPluginLayout$updateRecordTipByAudioPermission$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
