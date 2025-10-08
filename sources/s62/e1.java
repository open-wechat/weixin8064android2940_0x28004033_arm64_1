package s62;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import md2.j4;
import tw4.u7;
import wq4.nd1;
import wq4.xa1;
import zd2.c6;

/* loaded from: classes.dex */
public final class e1 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352193c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352193c = "LivePromoteStatusInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        nd1 nd1Var = new nd1();
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                nd1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        m2.j(this.f352193c, "recive promote msg: " + ah0.b0.g(nd1Var), null);
        if (j4.f304079a.E()) {
            u7.makeText(a3.f181960a, "\u6536\u5230\u7559\u8d44dimiss\u901a\u77e5", 0).show();
        }
        ((c6) this.f342852a.a(c6.class)).G.postValue(nd1Var);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20085};
    }
}
