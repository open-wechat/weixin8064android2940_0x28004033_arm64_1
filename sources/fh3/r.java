package fh3;

import com.tencent.mm.modelbase.i1;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import nt0.ba;

/* loaded from: classes7.dex */
public class r implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public long f229367d = 0;

    @Override // com.tencent.mm.modelbase.t0
    public void S6(r0 r0Var) {
        String str = (String) r0Var.f66659b;
        m2.j("MicroMsg.ReaderAppMsgExtension", "[onPreDelMessage] functionId:%s", str);
        try {
            d0.ga().q0(str, 20, true, true);
        } catch (Exception e16) {
            m2.e("MicroMsg.ReaderAppMsgExtension", "[onPreDelMessage] Exception:%s", e16);
        }
    }

    public final i8 b(String str, int i16) {
        i8 i8Var = new i8();
        i8Var.g1(str);
        i8Var.G1(ba.e(i16));
        i8Var.setType(1);
        i8Var.setMsgId(7377812L);
        return i8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0532 A[ADDED_TO_REGION] */
    @Override // com.tencent.mm.modelbase.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 r30) {
        /*
            Method dump skipped, instructions count: 1937
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fh3.r.v5(com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }
}
