package ch3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.m0;
import nt0.b2;
import ph5.n0;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f23827a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f23828b;

    public f(m mVar, String str, long j16) {
        this.f23827a = mVar;
        this.f23828b = j16;
    }

    @Override // ch3.d
    public void a(boolean z16, boolean z17, String str, String str2) {
        m mVar = this.f23827a;
        if (z16) {
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
            if (((int) d3VarN.f61774x2) > 0) {
                b2.k0(d3VarN);
            }
            m.b(mVar, str, 1);
            if (n0.M(mVar.f23850f, str)) {
                m0.a(mVar.f23850f).remove(str);
            }
        } else if (z17) {
            if (str != null && !mVar.f23850f.contains(str)) {
                mVar.f23850f.add(str);
            }
            m.b(mVar, str, 2);
        }
        mVar.f23854m.post(new h(mVar, z16, z17, str2, str, this.f23828b));
    }
}
