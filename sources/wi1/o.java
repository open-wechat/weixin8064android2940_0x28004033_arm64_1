package wi1;

import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import o60.f0;

/* loaded from: classes4.dex */
public final class o implements f0 {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f392198a;

    /* renamed from: b */
    public final /* synthetic */ p f392199b;

    public o(WeakReference weakReference, p pVar) {
        this.f392198a = weakReference;
        this.f392199b = pVar;
    }

    @Override // o60.f0
    public final void onResult(boolean z16, String str, String str2) {
        r3 r3Var;
        WeakReference weakReference = this.f392198a;
        BizComSchIntermediateUI bizComSchIntermediateUI = (BizComSchIntermediateUI) weakReference.get();
        if (bizComSchIntermediateUI != null && (r3Var = bizComSchIntermediateUI.f88458i) != null) {
            r3Var.dismiss();
        }
        if (z16) {
            this.f392199b.getClass();
            m2.j("MicroMsg.BizSchemeWWProfile", "jumpToProfile success!", null);
        } else {
            BizComSchIntermediateUI bizComSchIntermediateUI2 = (BizComSchIntermediateUI) weakReference.get();
            if (bizComSchIntermediateUI2 != null) {
                bizComSchIntermediateUI2.Q6();
            }
        }
    }
}
