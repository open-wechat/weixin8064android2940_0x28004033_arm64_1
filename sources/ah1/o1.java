package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f3438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t1 f3439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(long j16, boolean z16, t1 t1Var) {
        super(2);
        this.f3437d = j16;
        this.f3438e = z16;
        this.f3439f = t1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.wechat.aff.affroam.b0 b0Var;
        int iIntValue = ((Number) obj).intValue();
        List enc = (List) obj2;
        kotlin.jvm.internal.o.g(enc, "enc");
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "getRoamFileEncKeyAsync error=" + iIntValue + " enc.size=" + enc.size(), null);
        if (iIntValue == 0) {
            b0Var = new com.tencent.wechat.aff.affroam.b0();
            ArrayList arrayList = new ArrayList();
            Iterator it = enc.iterator();
            while (it.hasNext()) {
                com.tencent.wechat.aff.affroam.a0 from = new com.tencent.wechat.aff.affroam.a0().parseFrom(((ug1.c) it.next()).toByteArray());
                if (from != null) {
                    arrayList.add(from);
                }
            }
            b0Var.f202404d.addAll(arrayList);
        } else {
            b0Var = com.tencent.wechat.aff.affroam.b0.f202403e;
        }
        com.tencent.wechat.aff.affroam.b0 b0Var2 = b0Var;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "onGetRoamFileEncKeyComplete, taskId = " + this.f3437d + ", error = " + iIntValue + ", createNew = " + this.f3438e + ", encList = " + b0Var2, null);
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3439f.f3487a;
        if (i0Var == null) {
            return null;
        }
        i0Var.e(this.f3437d, iIntValue, this.f3438e, b0Var2);
        return oh5.f0.f319900a;
    }
}
