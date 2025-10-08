package wg3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes.dex */
public class l implements com.tencent.mm.ipcinvoker.j, u0 {

    /* renamed from: d, reason: collision with root package name */
    public String f391908d;

    /* renamed from: e, reason: collision with root package name */
    public r f391909e;

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        this.f391908d = bundle.getString("mail_id");
        int i16 = bundle.getInt("mail_status");
        this.f391909e = rVar;
        j1.d().g(new zg3.g(this.f391908d, i16));
        j1.d().a(11480, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.UpdateMailStatusTask", "read mail, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (!((zg3.g) n1Var).f444718f.equals(this.f391908d)) {
            m2.s("MicroMsg.UpdateMailStatusTask", "not my scene, ignore", null);
            return;
        }
        j1.d().s(11480, this);
        if (this.f391909e != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("err_type", i16);
            bundle.putInt("err_code", i17);
            bundle.putString("err_msg", str);
            bundle.putString("mail_id", this.f391908d);
            this.f391909e.a(bundle);
        }
    }
}
