package k83;

import android.content.Context;
import com.tencent.mm.plugin.voip.floatcard.VoipFloatCardPermissionDialog;

/* loaded from: classes3.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final s0 f287607d = new s0();

    @Override // java.lang.Runnable
    public final void run() {
        bd4.d1 d1Var = VoipFloatCardPermissionDialog.f166230f;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d1Var.a(context);
    }
}
