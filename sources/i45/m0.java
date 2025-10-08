package i45;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class m0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f266921d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f266922e;

    public m0(s0 s0Var, kotlin.jvm.internal.h0 h0Var) {
        this.f266921d = s0Var;
        this.f266922e = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f266921d.f266939d = false;
        ((com.tencent.mm.roomsdk.model.factory.a) this.f266922e.f292782d).a();
    }
}
