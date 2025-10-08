package km;

import android.util.Pair;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import java.util.LinkedList;
import java.util.List;
import ox0.i2;
import rd5.t0;
import rg0.j1;
import wq4.c43;
import wq4.f04;

/* loaded from: classes7.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f291445d;

    /* renamed from: e */
    public final /* synthetic */ h7 f291446e;

    /* renamed from: f */
    public final /* synthetic */ e2 f291447f;

    /* renamed from: g */
    public final /* synthetic */ c43 f291448g;

    /* renamed from: h */
    public final /* synthetic */ List f291449h;

    /* renamed from: i */
    public final /* synthetic */ f04 f291450i;

    /* renamed from: m */
    public final /* synthetic */ w f291451m;

    public v(w wVar, LinkedList linkedList, h7 h7Var, e2 e2Var, c43 c43Var, List list, f04 f04Var) {
        this.f291451m = wVar;
        this.f291445d = linkedList;
        this.f291446e = h7Var;
        this.f291447f = e2Var;
        this.f291448g = c43Var;
        this.f291449h = list;
        this.f291450i = f04Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f291445d.size() < 25 ? this.f291445d.size() : 25;
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update ctg list size:%d, loopCount:%d", this.f291451m.f291454f, Integer.valueOf(this.f291445d.size()), Integer.valueOf(size));
        if (size == 0) {
            m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update ctg done loopCount is 0", this.f291451m.f291454f);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jB = j1.u().f345459f.b(Thread.currentThread().getId());
            for (int i16 = 0; i16 < size; i16++) {
                Pair pair = (Pair) this.f291445d.poll();
                Object obj = pair.second;
                if (obj == null || ((int) ((d3) obj).f61774x2) != 0) {
                    ((o3) this.f291446e).o0((String) pair.first, (d3) obj);
                } else {
                    ((i2) ((mx0.b0) n0.c(mx0.b0.class))).fa(((d3) pair.second).V0(), ((d3) pair.second).O0(), 0);
                    ((o3) this.f291446e).l0((d3) pair.second);
                }
            }
            j1.u().f345459f.h(jB);
            m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update ctg loopCount:%d, take time:%d(ms), img list size:%d", this.f291451m.f291454f, Integer.valueOf(size), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(this.f291445d.size()));
            if (!this.f291445d.isEmpty()) {
                ((t0) t0.f344539d).k(this, 100L, "chatroom_member_detail");
                return;
            }
        }
        w wVar = this.f291451m;
        e2 e2Var = this.f291447f;
        String str = wVar.f291454f;
        c43 c43Var = this.f291448g;
        w.K(wVar, e2Var, 2, str, c43Var.f396143e, this.f291449h, this.f291450i, wVar.L(c43Var.f396147i), this.f291451m.L(this.f291448g.f396149n));
        m2.j("MicroMsg.NetSceneGetChatroomMemberDetail", "summerChatRoom(%s) update ctg done updateList is empty", this.f291451m.f291454f);
    }
}
