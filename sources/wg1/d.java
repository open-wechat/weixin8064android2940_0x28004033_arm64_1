package wg1;

import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh3.g2;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f391895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f391896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ an4.a f391897f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i8 i8Var, long j16, an4.a aVar) {
        super(1);
        this.f391895d = i8Var;
        this.f391896e = j16;
        this.f391897f = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xn4.h item = (xn4.h) obj;
        o.g(item, "item");
        zk0 zk0Var = new zk0();
        int i16 = item.f329097d;
        zk0Var.h0(item.getString(i16 + 3));
        zk0Var.k0(item.getInteger(i16 + 2));
        zk0Var.R0(item.getString(i16 + 0));
        zk0Var.l0(item.p());
        i8 i8Var = this.f391895d;
        String strH = g2.H(zk0Var, i8Var.V0(), i8Var.getMsgId(), 1);
        long jM = w6.m(strH);
        long j16 = this.f391896e;
        an4.a aVar = this.f391897f;
        if (jM >= j16) {
            Integer numValueOf = Integer.valueOf(aVar.getInteger(aVar.f437858d + 6));
            o.d(strH);
            vg1.i.b("MicroMsg.RoamBackupItemAppMsg", i8Var, numValueOf, strH);
            return Boolean.TRUE;
        }
        String strT = g2.t(zk0Var, i8Var.V0(), i8Var.getMsgId(), 1);
        if (w6.m(strT) < j16) {
            return Boolean.FALSE;
        }
        Integer numValueOf2 = Integer.valueOf(aVar.getInteger(aVar.f437858d + 6));
        o.d(strT);
        vg1.i.b("MicroMsg.RoamBackupItemAppMsg", i8Var, numValueOf2, strT);
        return Boolean.TRUE;
    }
}
