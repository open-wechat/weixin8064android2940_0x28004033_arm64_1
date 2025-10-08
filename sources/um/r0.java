package um;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.RecordMsgNetSceneEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.gq;
import g73.a;
import kotlin.jvm.internal.o;
import um.w0;

/* loaded from: classes7.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f374213d;

    /* renamed from: e */
    public final /* synthetic */ w0 f374214e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity appCompatActivity, w0 w0Var) {
        super(0);
        this.f374213d = appCompatActivity;
        this.f374214e = w0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new IListener<RecordMsgNetSceneEvent>(this.f374213d) { // from class: com.tencent.mm.chatroom.ui.uic.SelectWxChatRoomAddMemberUIC$recordMsgNetSceneEventIListener$2$1

            /* renamed from: d */
            public final /* synthetic */ w0 f61567d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectWxChatRoomAddMemberUIC$recordMsgNetSceneEventIListener$2$1(AppCompatActivity appCompatActivity, w0 w0Var) {
                super(appCompatActivity);
                w0Var = w0Var;
                this.__eventId = 1734631819;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecordMsgNetSceneEvent event = (RecordMsgNetSceneEvent) iEvent;
                o.g(event, "event");
                gq gqVar = event.f52011g;
                long j16 = gqVar.f212952a;
                if (j16 != 0) {
                    Long lValueOf = Long.valueOf(j16);
                    w0 w0Var = w0Var;
                    m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "RecordMsgNetSceneEvent msgId:%s netSceneMsgId:%s isSucc:%s", lValueOf, Long.valueOf(((a) w0Var.f374233n.first).f236580a), Boolean.valueOf(gqVar.f212953b));
                    if (gqVar.f212952a == ((a) w0Var.f374233n.first).f236580a) {
                        if (gqVar.f212953b) {
                            w0Var.N3();
                        } else {
                            String errMsg = gqVar.f212954c;
                            o.f(errMsg, "errMsg");
                            w0Var.L3(0, "send record error", errMsg);
                        }
                    }
                }
                return false;
            }
        };
    }
}
