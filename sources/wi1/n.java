package wi1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;

/* loaded from: classes4.dex */
public final class n implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o60.a f392196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f392197e;

    public n(o60.a aVar, BizComSchIntermediateUI bizComSchIntermediateUI) {
        this.f392196d = aVar;
        this.f392197e = bizComSchIntermediateUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ((q60.d) this.f392196d).a();
        this.f392197e.finish();
    }
}
