package sh1;

import android.content.DialogInterface;
import java.util.concurrent.Future;

/* loaded from: classes3.dex */
public final class f1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f356215d;

    public f1(kotlin.jvm.internal.h0 h0Var) {
        this.f356215d = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "[getDeviceListAsync] user cancel current action", null);
        Future future = (Future) this.f356215d.f292782d;
        if (future != null) {
            future.cancel(true);
        }
    }
}
