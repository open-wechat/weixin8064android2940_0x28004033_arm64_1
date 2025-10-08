package vi3;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;

/* loaded from: classes.dex */
public final class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382535d;

    public f1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout) {
        this.f382535d = professionalCameraKitPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        Context context = this.f382535d.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finish();
        }
    }
}
