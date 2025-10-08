package ox0;

import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;

/* loaded from: classes7.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f322994d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(c1 c1Var) {
        super(0);
        this.f322994d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = this.f322994d.f322838c;
        return Boolean.valueOf(openIMKefuStartConversationRequest != null ? openIMKefuStartConversationRequest.f68094p : false);
    }
}
