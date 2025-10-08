package nz1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;

/* loaded from: classes7.dex */
public class d implements DialogInterface.OnClickListener {
    public d(FaceDetectConfirmUI faceDetectConfirmUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
