package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.jp1;
import wq4.rd1;
import wq4.uz1;
import wq4.vz1;
import wq4.wz1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class e extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352191c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352191c = "LiveAppMsgReplayTransitionInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.X(msgList);
        rd1 rd1Var = new rd1();
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                rd1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        StringBuilder sb6 = new StringBuilder("receive replay transition info = ");
        qd2.a aVar = qd2.a.f335566a;
        sb6.append(aVar.n((vz1) rd1Var.getCustom(0)));
        sb6.append(',');
        sb6.append(aVar.o((wz1) rd1Var.getCustom(1)));
        m2.j(this.f352191c, sb6.toString(), null);
        tb2.e eVar = this.f342852a;
        jp1 jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q;
        uz1 uz1Var = (uz1) ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getCustom(44);
        if (uz1Var == null) {
            uz1Var = new uz1();
        }
        jp1Var.set(44, uz1Var);
        uz1 uz1Var2 = (uz1) ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getCustom(44);
        if (uz1Var2 != null) {
            uz1Var2.set(5, (vz1) rd1Var.getCustom(0));
            uz1Var2.set(6, (wz1) rd1Var.getCustom(1));
        }
        ((zd2.x0) eVar.a(zd2.x0.class)).A3();
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20079};
    }
}
