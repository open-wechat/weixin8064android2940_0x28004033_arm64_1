package nz1;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;

/* loaded from: classes.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectConfirmUI f315556d;

    public c(FaceDetectConfirmUI faceDetectConfirmUI) {
        this.f315556d = faceDetectConfirmUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        AppCompatActivity context = this.f315556d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
