package ke;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f288679d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(z1 z1Var) {
        super(1);
        this.f288679d = z1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList arrayList;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z16 = this.f288679d.f288754o.get();
        m2.j("SkylineView", "waitFlutterReady isSuccess:" + zBooleanValue + ", isDestroyed:" + z16, null);
        if (!z16) {
            z1 z1Var = this.f288679d;
            synchronized (z1Var) {
                z1Var.f288751i = true;
                arrayList = new ArrayList(z1Var.f288752m);
                z1Var.f288752m.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((di5.a) it.next()).invoke();
            }
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        return oh5.f0.f319900a;
    }
}
