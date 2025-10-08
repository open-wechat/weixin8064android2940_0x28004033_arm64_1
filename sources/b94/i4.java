package b94;

import com.tencent.unit_rc.BaseProxyObject;
import urgen.ur_0025.UR_6F99;

/* loaded from: classes9.dex */
public class i4 extends BaseProxyObject implements h4 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f13467f = 0;

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f13468d = {false};

    /* renamed from: e, reason: collision with root package name */
    public boolean f13469e;

    public boolean g0() {
        synchronized (this) {
            if (this.f13468d[0]) {
                return this.f13469e;
            }
            boolean zUR_5008 = UR_6F99.UR_5008(getCppPointer());
            synchronized (this) {
                this.f13469e = zUR_5008;
                this.f13468d[0] = true;
            }
            return zUR_5008;
        }
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        synchronized (this) {
            this.f13468d[i16] = false;
        }
    }
}
