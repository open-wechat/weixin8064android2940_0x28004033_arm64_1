package vg1;

import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import s53.e0;
import yg1.n;
import zf1.r;

/* loaded from: classes7.dex */
public final class f extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f381514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f381515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f381516f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e0 e0Var, long j16, String str) {
        super(2);
        this.f381514d = e0Var;
        this.f381515e = j16;
        this.f381516f = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i8 msgInfo = (i8) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        o.g(msgInfo, "msgInfo");
        k8 k8Var = (k8) this.f381514d;
        long jPa = zBooleanValue ? k8Var.Pa(msgInfo) : k8Var.Na(msgInfo);
        if (jPa < 0) {
            StringBuilder sb6 = new StringBuilder("InsertFailed: pkgId=");
            sb6.append(this.f381515e);
            sb6.append(", convId=");
            sb6.append(this.f381516f);
            sb6.append(", err=");
            sb6.append(jPa);
            sb6.append(", ");
            n nVar = n.f436613a;
            sb6.append(nVar.d(msgInfo));
            String string = sb6.toString();
            nVar.c("Restore", string, new Object[0]);
            r.b((10 & 1) != 0 ? zf1.n.f444563e : zf1.n.f444571p, (10 & 2) != 0 ? zf1.p.f444580e : null, (10 & 4) != 0 ? "" : string, (10 & 8) != 0 ? 0L : 0L, (10 & 16) != 0 ? 0L : this.f381515e, (10 & 32) != 0 ? 0L : jPa, (10 & 64) == 0 ? msgInfo.getType() : 0L);
        }
        return Long.valueOf(jPa);
    }
}
