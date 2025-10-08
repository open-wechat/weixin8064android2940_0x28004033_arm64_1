package j14;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import e65.u;
import i14.a0;
import i14.e0;
import i14.g0;

/* loaded from: classes10.dex */
public class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public e65.b f276063a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f276064b = -1;

    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        qd5.h hVar = new qd5.h(null);
        hVar.f335726a = g0.b();
        hVar.f335730e = "WechatASK";
        hVar.f335727b = new int[]{1, 2, 3};
        hVar.f335729d = new e0();
        hVar.f335728c = new a0();
        m mVar = new m(a3.f181960a, hVar);
        e65.b bVarB = u.b();
        this.f276063a = bVarB;
        bVarB.b();
        mVar.f335722a = new a(this);
        if (qd5.m.c().a(mVar, new ld5.d())) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 1);
        } else {
            m2.e("MicroMsg.SoterInitFunc", "add soterTaskInitForWX failed.", null);
        }
        System.currentTimeMillis();
        return bVar;
    }
}
