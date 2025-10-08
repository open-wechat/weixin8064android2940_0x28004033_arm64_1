package su4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.r83;

/* loaded from: classes10.dex */
public final class m implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ n f359253d;

    public m(n nVar) {
        this.f359253d = nVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("err_type");
        int i17 = bundle.getInt("err_code");
        r83 r83Var = new r83();
        byte[] byteArray = bundle.getByteArray("response");
        if (byteArray != null) {
            r83Var.parseFrom(byteArray);
        }
        m2.j("MicroMsg.GetLensListTask", "ipc callback: " + i16 + ' ' + i17, null);
        j jVar = this.f359253d.f359254d;
        if (jVar != null) {
            jVar.a(i16, i17, r83Var);
        }
    }
}
