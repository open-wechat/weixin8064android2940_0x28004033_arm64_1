package su4;

import android.os.Bundle;
import wq4.r83;

/* loaded from: classes10.dex */
public final class q implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f359256a;

    public q(com.tencent.mm.ipcinvoker.r rVar) {
        this.f359256a = rVar;
    }

    @Override // su4.j
    public void a(int i16, int i17, r83 r83Var) {
        byte[] byteArray;
        Bundle bundle = new Bundle();
        bundle.putInt("err_type", i16);
        bundle.putInt("err_code", i17);
        if (r83Var != null && (byteArray = r83Var.toByteArray()) != null) {
            bundle.putByteArray("response", byteArray);
        }
        com.tencent.mm.ipcinvoker.r rVar = this.f359256a;
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
