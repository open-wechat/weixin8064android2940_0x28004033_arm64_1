package su4;

import android.os.Bundle;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class o implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f359255a;

    public o(com.tencent.mm.ipcinvoker.r rVar) {
        this.f359255a = rVar;
    }

    @Override // su4.c
    public void a(int i16, dw3 dw3Var) {
        Bundle bundle = new Bundle();
        bundle.putInt("err_type", i16);
        com.tencent.mm.ipcinvoker.r rVar = this.f359255a;
        if (dw3Var == null) {
            if (rVar != null) {
                rVar.a(bundle);
            }
        } else {
            bundle.putByteArray("result", dw3Var.toByteArray());
            if (rVar != null) {
                rVar.a(bundle);
            }
        }
    }
}
