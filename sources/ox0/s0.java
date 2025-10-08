package ox0;

import android.os.ResultReceiver;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;

/* loaded from: classes7.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f322959d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(c1 c1Var) {
        super(0);
        this.f322959d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        ResultReceiver resultReceiver;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = this.f322959d.f322838c;
        if (openIMKefuStartConversationRequest == null || (resultReceiver = openIMKefuStartConversationRequest.f68093o) == null) {
            return null;
        }
        return new i15.b(resultReceiver);
    }
}
