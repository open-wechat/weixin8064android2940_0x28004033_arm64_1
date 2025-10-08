package vi1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;

/* loaded from: classes4.dex */
public final class n implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f382161d;

    public n(BizComSchIntermediateUI bizComSchIntermediateUI) {
        this.f382161d = bizComSchIntermediateUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i16 = BizComSchIntermediateUI.f88453w;
        this.f382161d.R6();
    }
}
