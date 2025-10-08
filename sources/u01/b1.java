package u01;

import com.tencent.unit_rc.BaseProxyObject;

/* loaded from: classes9.dex */
public class b1 extends BaseProxyObject implements a1 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f368707d = {false};

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        synchronized (this) {
            this.f368707d[i16] = false;
        }
    }
}
