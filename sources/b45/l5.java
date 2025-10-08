package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class l5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12190d;

    public l5(SendAppMessageWrapperUI sendAppMessageWrapperUI) {
        this.f12190d = sendAppMessageWrapperUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SendAppMessageWrapperUI.M6(this.f12190d);
    }
}
