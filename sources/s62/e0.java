package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class e0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352192c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352192c = "LiveGiftMsgInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        vk5.l lVarH = vk5.d0.h(ph5.n0.H(msgList), new d0(this));
        m2.j(this.f352192c, "#dealWithMsgList after filter self giftMsgList.size=" + vk5.d0.f(lVarH), null);
        ((rd5.t0) rd5.t0.f344539d).h(new c0(this.f342852a.f363005i, lVarH, this), "LiveGiftMsgInterceptor");
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20009};
    }
}
