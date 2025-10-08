package et1;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.BaseProxyObject;
import gf5.c6;
import urgen.ur_E2DE.UR_3301;

/* loaded from: classes12.dex */
public class q extends BaseProxyObject implements p {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f223831h = 0;

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f223832d;

    /* renamed from: e, reason: collision with root package name */
    public l f223833e;

    /* renamed from: f, reason: collision with root package name */
    public c6 f223834f;

    /* renamed from: g, reason: collision with root package name */
    public di5.p f223835g;

    public q() {
        boolean[] zArr = new boolean[3];
        for (int i16 = 0; i16 < 3; i16++) {
            zArr[i16] = false;
        }
        this.f223832d = zArr;
        this.f223834f = new c6();
    }

    public l g0() {
        synchronized (this) {
            if (this.f223832d[0]) {
                return this.f223833e;
            }
            BaseObjectDef baseObjectDefUR_FBA4 = UR_3301.UR_FBA4(getCppPointer());
            synchronized (this) {
                this.f223833e = (l) baseObjectDefUR_FBA4;
                this.f223832d[0] = true;
            }
            return (l) baseObjectDefUR_FBA4;
        }
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        synchronized (this) {
            this.f223832d[i16] = false;
        }
    }
}
