package kl0;

import android.content.Context;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nb;
import ur.b1;

/* loaded from: classes9.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f291277d = new n0();

    @Override // java.lang.Runnable
    public final void run() {
        if (AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            m2.s("MicroMsg.SdcardRemountingHandler", "do relaunching for external cache dir changing", null);
            qp4.o oVar = qp4.p.f338844a;
            Context context = a3.f181960a;
            ((b1) oVar).getClass();
            nb.d(context, false, 2);
        }
    }
}
