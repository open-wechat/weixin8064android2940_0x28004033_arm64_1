package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import wq4.xa1;
import wq4.xd1;

/* loaded from: classes3.dex */
public final class g1 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352198c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352198c = "LiveSpamDropStickerInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        Iterator it = msgList.iterator();
        while (it.hasNext()) {
            xa1 xa1Var = (xa1) it.next();
            xd1 xd1Var = null;
            m2.j(this.f352198c, "msgType = " + xa1Var.getInteger(1), null);
            if (xa1Var.getInteger(1) == 20103) {
                xd1 xd1Var2 = new xd1();
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG != null) {
                    try {
                        xd1Var2.parseFrom(bArrG);
                        xd1Var = xd1Var2;
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                if (xd1Var != null) {
                    h2 h2Var = ((h62.g) this.f342852a.a(h62.g.class)).f259270t;
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(xd1Var);
                    ((p2) h2Var).e(linkedList);
                }
            }
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20103};
    }
}
