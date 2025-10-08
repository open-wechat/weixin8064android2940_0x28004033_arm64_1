package s65;

import android.app.Application;
import android.content.Context;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* loaded from: classes14.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final k0 f352541d = new k0();

    public k0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r0.b(r0.f352606a, TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Application");
        ((Application) context).registerActivityLifecycleCallbacks(new j0());
        return oh5.f0.f319900a;
    }
}
