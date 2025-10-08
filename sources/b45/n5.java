package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class n5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12224d;

    public n5(SendAppMessageWrapperUI sendAppMessageWrapperUI) {
        this.f12224d = sendAppMessageWrapperUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SendAppMessageWrapperUI.M6(this.f12224d);
    }
}
