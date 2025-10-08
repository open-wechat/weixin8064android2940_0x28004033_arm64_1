package u01;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.ru;
import gf5.uu;
import urgen.ur_C563.UR_A284;

/* loaded from: classes9.dex */
public class h0 extends BaseProxyObject implements g0 {

    /* renamed from: d */
    public final boolean[] f368713d = {false};

    /* renamed from: e */
    public uu f368714e = new uu();

    @Override // u01.g0
    public uu B0() {
        synchronized (this) {
            if (this.f368713d[0]) {
                return this.f368714e;
            }
            uu uuVar = (uu) l.b(UR_A284.UR_727F(getCppPointer()), new uu());
            synchronized (this) {
                this.f368714e = uuVar;
                this.f368713d[0] = true;
            }
            return uuVar;
        }
    }

    @Override // u01.g0
    public ru D0() {
        return (ru) l.b(UR_A284.UR_F3EE(getCppPointer()), new ru());
    }

    @Override // u01.g0
    public String i() {
        return UR_A284.UR_907B(getCppPointer());
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        synchronized (this) {
            this.f368713d[i16] = false;
        }
    }

    @Override // u01.g0
    public void u0(uu openParams) {
        kotlin.jvm.internal.o.g(openParams, "openParams");
        byte[] byteArray = openParams.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_A284.UR_B8F6(cppPointer, byteArray);
    }
}
