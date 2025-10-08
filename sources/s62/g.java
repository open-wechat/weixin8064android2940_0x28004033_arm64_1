package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlinx.coroutines.flow.g3;
import wq4.jb1;
import wq4.xa1;
import zd2.t4;

/* loaded from: classes.dex */
public final class g extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352196c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352196c = "LiveAudienceActionInfoInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        jb1 jb1Var = new jb1();
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                jb1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        m2.j(this.f352196c, "receive audience action msg:" + ah0.b0.g(jb1Var), null);
        ((g3) ((t4) this.f342852a.a(t4.class)).f444102z).i(jb1Var);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20084};
    }
}
