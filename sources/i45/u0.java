package i45;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class u0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f266946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f266947e;

    public u0(z0 z0Var, kotlin.jvm.internal.h0 h0Var) {
        this.f266946d = z0Var;
        this.f266947e = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f266946d.f266962d = false;
        ((com.tencent.mm.roomsdk.model.factory.a) this.f266947e.f292782d).a();
    }
}
