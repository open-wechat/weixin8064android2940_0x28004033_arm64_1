package sr2;

import android.content.Context;
import bd4.d1;
import com.tencent.mm.plugin.voip.floatcard.VoipFloatCardPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final n f358330d = new n();

    @Override // java.lang.Runnable
    public final void run() {
        d1 d1Var = VoipFloatCardPermissionDialog.f166230f;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d1Var.a(context);
    }
}
