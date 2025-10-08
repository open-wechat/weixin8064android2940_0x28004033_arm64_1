package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlinx.coroutines.flow.g3;
import qb2.u8;
import wq4.xa1;
import wq4.zc1;

/* loaded from: classes3.dex */
public final class k extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352207c;

    /* renamed from: d, reason: collision with root package name */
    public String f352208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352207c = "LiveSingSongMsgInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        zc1 zc1Var = new zc1();
        if (xa1Var != null) {
            xa1 xa1Var2 = xa1Var.getByteString(4) != null ? xa1Var : null;
            if (xa1Var2 != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var2.getByteString(4);
                zc1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        StringBuilder sb6 = new StringBuilder("from msg syncRoomManagaerInfo modType: ");
        sb6.append(zc1Var.getInteger(0));
        sb6.append(", msgId: ");
        sb6.append(xa1Var != null ? xa1Var.getString(2) : null);
        m2.j(this.f352207c, sb6.toString(), null);
        String str = this.f352208d;
        if (str != null) {
            if (kotlin.jvm.internal.o.b(str, xa1Var != null ? xa1Var.getString(2) : null)) {
                return;
            }
        }
        int integer = zc1Var.getInteger(0);
        tb2.e eVar = this.f342852a;
        if (integer == 2) {
            u8.f334992a.d(eVar, 2, false);
            ((g3) ((zd2.v0) eVar.a(zd2.v0.class)).R).i(Boolean.FALSE);
        } else {
            u8.f334992a.d(eVar, 1, true);
            ((g3) ((zd2.v0) eVar.a(zd2.v0.class)).R).i(Boolean.TRUE);
        }
        this.f352208d = xa1Var != null ? xa1Var.getString(2) : null;
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20069};
    }
}
