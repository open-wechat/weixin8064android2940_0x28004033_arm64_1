package ti1;

import com.tencent.mm.autogen.events.NetSceneGetChatroomMemberDetailEvent;
import com.tencent.mm.storage.e2;
import dl.uk;
import nt0.y7;

/* loaded from: classes7.dex */
public class s0 implements y7 {

    /* renamed from: a */
    public final /* synthetic */ e2 f364739a;

    /* renamed from: b */
    public final /* synthetic */ String f364740b;

    public s0(t0 t0Var, e2 e2Var, String str) {
        this.f364739a = e2Var;
        this.f364740b = str;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        e2 e2Var = this.f364739a;
        if (e2Var == null || !e2Var.V0()) {
            return;
        }
        NetSceneGetChatroomMemberDetailEvent netSceneGetChatroomMemberDetailEvent = new NetSceneGetChatroomMemberDetailEvent();
        String str2 = this.f364740b;
        uk ukVar = netSceneGetChatroomMemberDetailEvent.f51869g;
        ukVar.f214257a = str2;
        ukVar.f214258b = e2Var.K0();
        netSceneGetChatroomMemberDetailEvent.e();
    }
}
