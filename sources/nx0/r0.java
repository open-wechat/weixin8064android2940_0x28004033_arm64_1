package nx0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.l7;

/* loaded from: classes7.dex */
public final class r0 implements l7 {
    @Override // com.tencent.mm.storage.l7
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (i16 == 5 && (obj instanceof String) && d3.f4((String) obj)) {
            m2.j("MicroMsg.OpenIMKefuConversationChangeListener", "openImKfConversationChangedListener onNotifyChange delete %s", obj);
            ((rd5.t0) rd5.t0.f344539d).b(y0.f315090d, "kefu_conversation_logic_thread");
        }
    }
}
