package km;

import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelavatar.r0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.e2;
import java.util.LinkedList;
import java.util.List;
import rd5.t0;
import rg0.j1;
import wq4.c43;
import wq4.f04;

/* loaded from: classes7.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f291438d;

    /* renamed from: e */
    public final /* synthetic */ rt.j0 f291439e;

    /* renamed from: f */
    public final /* synthetic */ e2 f291440f;

    /* renamed from: g */
    public final /* synthetic */ c43 f291441g;

    /* renamed from: h */
    public final /* synthetic */ List f291442h;

    /* renamed from: i */
    public final /* synthetic */ f04 f291443i;

    /* renamed from: m */
    public final /* synthetic */ w f291444m;

    public u(w wVar, LinkedList linkedList, rt.j0 j0Var, e2 e2Var, c43 c43Var, List list, f04 f04Var) {
        this.f291444m = wVar;
        this.f291438d = linkedList;
        this.f291439e = j0Var;
        this.f291440f = e2Var;
        this.f291441g = c43Var;
        this.f291442h = list;
        this.f291443i = f04Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f291438d.size() < 25 ? this.f291438d.size() : 25;
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update img list size:%d, loopCount:%d", this.f291444m.f291454f, Integer.valueOf(this.f291438d.size()), Integer.valueOf(size));
        if (size == 0) {
            m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update img done loopCount is 0", this.f291444m.f291454f);
        } else if (this.f291438d.isEmpty()) {
            m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update img done newImgFlagList is empty", this.f291444m.f291454f);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jB = j1.u().f345459f.b(Thread.currentThread().getId());
            for (int i16 = 0; i16 < size; i16++) {
                q0 q0Var = (q0) this.f291438d.poll();
                if (q0Var == null) {
                    break;
                }
                ((r0) this.f291439e).x0(q0Var);
            }
            j1.u().f345459f.h(jB);
            m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update img loopCount:%d, take time:%d(ms), img list size:%d", this.f291444m.f291454f, Integer.valueOf(size), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(this.f291438d.size()));
            if (!this.f291438d.isEmpty()) {
                ((t0) t0.f344539d).k(this, 100L, "chatroom_member_detail");
                return;
            }
        }
        w wVar = this.f291444m;
        e2 e2Var = this.f291440f;
        String str = wVar.f291454f;
        c43 c43Var = this.f291441g;
        w.K(wVar, e2Var, 1, str, c43Var.f396143e, this.f291442h, this.f291443i, wVar.L(c43Var.f396147i), this.f291444m.L(this.f291441g.f396149n));
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update img done newImgFlagList is empty", this.f291444m.f291454f);
    }
}
