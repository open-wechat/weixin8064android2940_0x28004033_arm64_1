package r75;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class r0 extends k2 {

    /* renamed from: d */
    public final /* synthetic */ t0 f343080d;

    public r0(t0 t0Var) {
        this.f343080d = t0Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        s75.l lVar;
        a3.q();
        if (m2.k()) {
            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
            Context context = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
            MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
            if (mMFragmentActivity != null && (lVar = mMFragmentActivity.inflateXMLInfo) != null) {
                lVar.b();
            }
        }
        t0.aa(this.f343080d);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }
}
