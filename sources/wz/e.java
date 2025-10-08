package wz;

import com.tencent.mm.autogen.events.UpdateChatRoomSpamStatusEvent;
import dl.pz;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.n8;
import oh5.f0;

/* loaded from: classes7.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ UpdateChatRoomSpamStatusEvent f418223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(UpdateChatRoomSpamStatusEvent updateChatRoomSpamStatusEvent) {
        super(0);
        this.f418223d = updateChatRoomSpamStatusEvent;
    }

    @Override // di5.a
    public Object invoke() {
        UpdateChatRoomSpamStatusEvent updateChatRoomSpamStatusEvent = this.f418223d;
        if ((updateChatRoomSpamStatusEvent.f52252g.f213886b & 1) != 1) {
            pt0.f fVarP = n8.b().p();
            pz pzVar = updateChatRoomSpamStatusEvent.f52252g;
            String str = pzVar.f213885a;
            if (str == null) {
                str = "";
            }
            if (o.b(fVarP.c(str, "showtype"), "2")) {
                pt0.f fVarP2 = n8.b().p();
                String str2 = pzVar.f213885a;
                fVarP2.b(str2 != null ? str2 : "");
            }
        }
        return f0.f319900a;
    }
}
