package ox0;

import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;

/* loaded from: classes7.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f322928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(c1 c1Var) {
        super(0);
        this.f322928d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = this.f322928d.f322838c;
        return Integer.valueOf(openIMKefuStartConversationRequest != null ? openIMKefuStartConversationRequest.f68089h : 3);
    }
}
