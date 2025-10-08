package ue1;

import android.content.Context;
import android.os.PowerManager;
import android.view.View;
import com.tencent.mm.app.l2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class c implements l2 {

    /* renamed from: d */
    public final /* synthetic */ m f372561d;

    public c(m mVar) {
        this.f372561d = mVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        Context context;
        m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInPopupWindow", "onAppBackground: ", null);
        m mVar = this.f372561d;
        View view = mVar.f372578c;
        Object systemService = (view == null || (context = view.getContext()) == null) ? null : context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager != null ? powerManager.isInteractive() : true) {
            m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInPopupWindow", "onAppBackground: hideCard", null);
            h2 h2Var = h2.f293122d;
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(h2Var, b0.f293133a, null, new b(mVar, null), 2, null);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        m mVar = this.f372561d;
        if (mVar.f372586k) {
            mVar.f372586k = false;
            mVar.b(true);
        }
    }
}
