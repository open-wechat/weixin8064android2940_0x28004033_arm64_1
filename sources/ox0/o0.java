package ox0;

import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;

/* loaded from: classes7.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f322933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(c1 c1Var) {
        super(0);
        this.f322933d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = this.f322933d.f322838c;
        String str = openIMKefuStartConversationRequest != null ? openIMKefuStartConversationRequest.f68095q : null;
        return str == null ? "" : str;
    }
}
