package b45;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.model.q2;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class f5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12092e;

    public f5(SendAppMessageWrapperUI sendAppMessageWrapperUI, Object obj) {
        this.f12092e = sendAppMessageWrapperUI;
        this.f12091d = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        q2 q2Var = (q2) this.f12091d;
        q2Var.f179136t = true;
        q2Var.interrupt();
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12092e;
        sendAppMessageWrapperUI.setResult(-1);
        sendAppMessageWrapperUI.finish();
    }
}
