package ho1;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.autogen.events.CleanJumpChatEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.b3;

/* loaded from: classes6.dex */
public final class g extends com.tencent.mm.sdk.event.n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CleanJumpChatEvent event = (CleanJumpChatEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        w wVar = f0.f263649e;
        b3 b3Var = event.f51409g;
        Context context = b3Var.f212366a;
        kotlin.jvm.internal.o.f(context, "context");
        Bundle args = b3Var.f212367b;
        kotlin.jvm.internal.o.f(args, "args");
        wVar.a(context, args);
        return true;
    }
}
