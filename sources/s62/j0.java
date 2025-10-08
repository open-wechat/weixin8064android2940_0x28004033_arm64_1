package s62;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import md2.k4;
import wq4.th1;
import wq4.xa1;
import zd2.t4;

/* loaded from: classes.dex */
public final class j0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352204c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352204c = "LiveHighLightCheerAppMsgInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        tb2.e eVar = this.f342852a;
        ((t4) eVar.a(t4.class)).f444089m.clear();
        ((t4) eVar.a(t4.class)).f444089m.addAll(msgList);
        m2.j(this.f352204c, "handleHighLightCheerMsg roomData.business(LiveCommonSlice::class.java).highLightCheerList:" + ((t4) eVar.a(t4.class)).f444089m.size(), null);
    }

    @Override // r62.s
    public boolean e() {
        return true;
    }

    @Override // r62.s
    public boolean f(xa1 appMsg) {
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        k4 k4Var = k4.f304092a;
        th1 th1Var = (th1) appMsg.getCustom(13);
        return !k4Var.d2((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername());
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20006};
    }
}
