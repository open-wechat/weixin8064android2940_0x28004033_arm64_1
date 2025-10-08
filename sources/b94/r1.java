package b94;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.bc0;
import urgen.ur_0025.UR_F591;

/* loaded from: classes9.dex */
public class r1 extends BaseProxyObject implements q1 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f13492d;

    /* renamed from: e, reason: collision with root package name */
    public bc0 f13493e;

    /* renamed from: f, reason: collision with root package name */
    public String f13494f;

    /* renamed from: g, reason: collision with root package name */
    public t2 f13495g;

    public r1() {
        boolean[] zArr = new boolean[3];
        for (int i16 = 0; i16 < 3; i16++) {
            zArr[i16] = false;
        }
        this.f13492d = zArr;
        this.f13493e = bc0.values()[0];
        this.f13494f = "";
        this.f13495g = t2.f13509n;
    }

    @Override // b94.q1
    public void J0(t2 playTaskType) {
        kotlin.jvm.internal.o.g(playTaskType, "playTaskType");
        UR_F591.UR_633D(getCppPointer(), playTaskType.f13511d);
    }

    @Override // b94.q1
    public t2 V() {
        synchronized (this) {
            if (this.f13492d[2]) {
                return this.f13495g;
            }
            t2 t2VarA = t2.f13503e.a(UR_F591.UR_4AB1(getCppPointer()));
            synchronized (this) {
                this.f13495g = t2VarA;
                this.f13492d[2] = true;
            }
            return t2VarA;
        }
    }

    @Override // b94.q1
    public void a1(String appName) {
        kotlin.jvm.internal.o.g(appName, "appName");
        UR_F591.UR_18DB(getCppPointer(), appName);
    }

    @Override // b94.q1
    public String c0() {
        synchronized (this) {
            if (this.f13492d[1]) {
                return this.f13494f;
            }
            String strUR_030E = UR_F591.UR_030E(getCppPointer());
            synchronized (this) {
                this.f13494f = strUR_030E;
                this.f13492d[1] = true;
            }
            return strUR_030E;
        }
    }

    @Override // b94.q1
    public bc0 getAppId() {
        synchronized (this) {
            if (this.f13492d[0]) {
                return this.f13493e;
            }
            bc0 bc0VarA = bc0.a(UR_F591.UR_D5ED(getCppPointer()));
            synchronized (this) {
                kotlin.jvm.internal.o.d(bc0VarA);
                this.f13493e = bc0VarA;
                this.f13492d[0] = true;
            }
            return bc0VarA;
        }
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        synchronized (this) {
            this.f13492d[i16] = false;
        }
    }

    @Override // b94.q1
    public void q(bc0 appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        UR_F591.UR_2E33(getCppPointer(), appId.f238585d);
    }
}
