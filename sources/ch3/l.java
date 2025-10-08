package ch3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h8;
import nt0.b2;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class l implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f23845a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f23846b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f23847c;

    public l(String str, m mVar, long j16) {
        this.f23845a = str;
        this.f23846b = mVar;
        this.f23847c = j16;
    }

    @Override // ch3.d
    public void a(boolean z16, boolean z17, String str, String str2) {
        m mVar = this.f23846b;
        if (z16) {
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                d3 d3VarA = m.a(mVar, h8.f(this.f23845a));
                if (!(((u1) ((i3) j1.s(i3.class))).fa().i0(d3VarA) > 0)) {
                    m2.e("MicroMsg.RadarAddContact", "canAddContact fail, insert fail", null);
                    z16 = false;
                }
                d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(d3VarA.h1(), true);
            }
            b2.k0(d3VarN);
            m.b(mVar, str, 1);
        }
        mVar.f23854m.post(new k(mVar, z16, str2, str, this.f23847c));
    }
}
