package et1;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.f6;
import urgen.ur_E2DE.UR_49D9;

/* loaded from: classes12.dex */
public class m extends BaseProxyObject implements l {

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f223826d;

    /* renamed from: e, reason: collision with root package name */
    public f6 f223827e;

    /* renamed from: f, reason: collision with root package name */
    public String f223828f;

    /* renamed from: g, reason: collision with root package name */
    public n f223829g;

    public m() {
        boolean[] zArr = new boolean[6];
        for (int i16 = 0; i16 < 6; i16++) {
            zArr[i16] = false;
        }
        this.f223826d = zArr;
        this.f223827e = f6.values()[0];
        this.f223828f = "";
    }

    public f6 g0() {
        synchronized (this) {
            if (this.f223826d[0]) {
                return this.f223827e;
            }
            f6 f6VarA = f6.a(UR_49D9.UR_CC5C(getCppPointer()));
            synchronized (this) {
                kotlin.jvm.internal.o.d(f6VarA);
                this.f223827e = f6VarA;
                this.f223826d[0] = true;
            }
            return f6VarA;
        }
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        synchronized (this) {
            this.f223826d[i16] = false;
        }
    }
}
