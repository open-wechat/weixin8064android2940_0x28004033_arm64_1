package cq2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class z0 implements dq2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fq2.b f205393a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1 f205394b;

    public z0(d1 d1Var, fq2.b bVar) {
        this.f205394b = d1Var;
        this.f205393a = bVar;
    }

    @Override // dq2.b
    public void a(dq2.c cVar) {
        m2.j("MicroMsg.HwFingerprintOpenDelegate", "result: %s", Integer.valueOf(cVar.f215465a));
        int i16 = cVar.f215465a;
        fq2.b bVar = this.f205393a;
        String string = "";
        if (i16 == 0) {
            m2.j("MicroMsg.HwFingerprintOpenDelegate", "identify success", null);
            this.f205394b.f205288g = cVar.f215466b;
            bVar.e(0, "");
            return;
        }
        if (i16 == 2005) {
            string = a3.f181960a.getString(R.string.jiz);
            i14.n.g(1000, -1000223, cVar.f215465a, "fingerprint error");
        } else if (i16 == 2007 || i16 == 10308) {
            m2.j("MicroMsg.HwFingerprintOpenDelegate", "hy: on error: %s", Integer.valueOf(i16));
            string = a3.f181960a.getString(R.string.jiv);
            int i17 = cVar.f215465a;
            if (i17 == 10308) {
                String string2 = a3.f181960a.getString(R.string.jix);
                i14.n.g(6, -1000223, -1, "too many trial");
                bVar.e(-3, string2);
                return;
            }
            i14.n.g(1000, -1000223, i17, "fingerprint error");
        } else if (i16 == 2001) {
            m2.j("MicroMsg.HwFingerprintOpenDelegate", "identify timeout", null);
        } else if (i16 == 2002) {
            m2.j("MicroMsg.HwFingerprintOpenDelegate", "identify FingerPrintConst.RESULT_NO_MATCH", null);
            bVar.e(-1, "");
            return;
        }
        bVar.e(-2, string);
    }
}
