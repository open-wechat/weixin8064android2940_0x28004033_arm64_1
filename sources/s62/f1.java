package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.xa1;
import wq4.zd1;
import zd2.e6;

/* loaded from: classes3.dex */
public final class f1 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352195c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352195c = "LiveSingSongMsgInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        zd1 zd1Var = new zd1();
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                zd1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        m2.j(this.f352195c, "from msg SingingSongName: " + zd1Var.getString(0), null);
        tb2.e eVar = this.f342852a;
        ((e6) eVar.a(e6.class)).f443755m = zd1Var.getBoolean(1);
        ((e6) eVar.a(e6.class)).f443752g.postValue(zd1Var.getString(0));
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20066};
    }
}
