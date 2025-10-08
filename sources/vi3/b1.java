package vi3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382478d;

    public b1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout) {
        this.f382478d = professionalCameraKitPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/ProfessionalCameraKitPluginLayout$reset$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = this.f382478d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((g70.f) jVar).getClass();
        pp4.u.g((Activity) context);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/ProfessionalCameraKitPluginLayout$reset$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
