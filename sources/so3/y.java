package so3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import qr.c1;
import qr.d1;
import wq4.s30;

@cv4.b
/* loaded from: classes6.dex */
public final class y extends bv4.w implements d1 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f357767d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final wo3.f f357768e = new wo3.f(10000);

    /* renamed from: f, reason: collision with root package name */
    public final k2 f357769f = new u(this);

    /* renamed from: g, reason: collision with root package name */
    public final w f357770g = new w(this);

    public boolean aa(String id6, int i16, qo3.p recoveryDataCallback) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(recoveryDataCallback, "recoveryDataCallback");
        wo3.d dVar = wo3.d.f394115a;
        if (!wo3.d.f394116b) {
            m2.j("MicroMsg.SecRecoveryDataService", "registerRecoveryObserver, not enable recovery", null);
            return false;
        }
        HashMap map = this.f357767d;
        if (map.containsKey(id6)) {
            m2.j("MicroMsg.SecRecoveryDataService", "registerRecoveryObserver, id already exist", null);
            return false;
        }
        m2.j("MicroMsg.SecRecoveryDataService", "registerRecoveryObserver, id: " + id6 + ", type: " + i16, null);
        map.put(id6, new t(id6, i16, recoveryDataCallback));
        this.f357770g.a();
        this.f357768e.a();
        return true;
    }

    public final void da() {
        String strT = r4.H("recovery_storage").t("recovery_data_id", "");
        int iN = r4.H("recovery_storage").n("recovery_data_type", -1);
        kotlin.jvm.internal.o.d(strT);
        if ((strT.length() == 0) || iN == -1) {
            m2.j("MicroMsg.SecRecoveryDataService", "checkIsNeedRecovery id or type is empty", null);
        } else {
            ((r) ((c1) n0.c(c1.class))).da(iN, strT, s30.class, v.f357763a);
        }
    }

    public boolean fa(String id6, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        HashMap map = this.f357767d;
        map.remove(id6);
        if (map.isEmpty()) {
            wo3.f fVar = this.f357768e;
            fVar.f394121b.removeCallbacks(fVar.f394122c);
        }
        m2.j("MicroMsg.SecRecoveryDataService", "unregisterRecoveryObserver, id: " + id6 + ", type: " + i16, null);
        da();
        return true;
    }

    public boolean ga(String id6, int i16, s30 protoBuf) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(protoBuf, "protoBuf");
        ((r) ((c1) n0.c(c1.class))).sa(i16, id6, protoBuf, new x(id6, i16));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0177  */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAccountInitialized(android.content.Context r16) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: so3.y.onAccountInitialized(android.content.Context):void");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j("MicroMsg.SecRecoveryDataService", "onAccountReleased", null);
        if (wo3.d.f394116b) {
            this.f357769f.dead();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        m2.j("MicroMsg.SecRecoveryDataService", "onCreate", null);
    }
}
