package g32;

import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import dl.kc;
import gl.dd;
import java.util.Vector;
import wq4.al2;
import wq4.gy0;
import wq4.hy0;
import wq4.kd;

/* loaded from: classes2.dex */
public final class b5 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final dd f235376g;

    /* renamed from: h, reason: collision with root package name */
    public final int f235377h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235378i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235379m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(dd mention, int i16, al2 contextObj, int i17) {
        super(contextObj);
        kotlin.jvm.internal.o.g(mention, "mention");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f235376g = mention;
        this.f235377h = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6618;
        hy0 hy0Var = new hy0();
        hy0Var.set(1, Long.valueOf(mention.field_followId));
        hy0Var.set(2, Integer.valueOf(i16));
        hy0Var.set(3, i4.f235504a.b(6618, contextObj));
        hy0Var.set(4, np2.c.f(contextObj));
        lVar.f66574a = hy0Var;
        gy0 gy0Var = new gy0();
        gy0Var.set(0, new kd());
        lVar.f66575b = gy0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderfollowverify";
        this.f235378i = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderFollowVerify", "init id:" + mention.field_id + ", " + hy0Var.getLong(1) + " opType " + i16, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        StringBuilder sb6 = new StringBuilder("id:");
        dd ddVar = this.f235376g;
        sb6.append(ddVar.field_id);
        sb6.append(", errType ");
        sb6.append(i17);
        sb6.append(", errCode ");
        sb6.append(i18);
        sb6.append(", errMsg ");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderFollowVerify", sb6.toString(), null);
        int i19 = this.f235377h;
        dl2.x xVar = dl2.y.f214881a;
        if (i17 == 0 && i18 == 0) {
            ddVar.field_extFlag |= 4;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderFollowVerify", "succ, id:" + ddVar.field_id + ", modify extFlag:" + ddVar.field_extFlag + ", updateDb ret:" + xVar.l(ddVar, i19), null);
        } else {
            if (i18 == -4043) {
                ddVar.field_extFlag |= 8;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderFollowVerify", "failed revoke, id:" + ddVar.field_id + ", modify extFlag:" + ddVar.field_extFlag + ", updateDb ret:" + xVar.l(ddVar, i19), null);
            } else if (i18 == -4042) {
                ddVar.field_followExpireTime = 0L;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderFollowVerify", "failed expire, id:" + ddVar.field_id + ", modify extFlag:" + ddVar.field_extFlag + ", updateDb ret:" + xVar.l(ddVar, i19), null);
            }
            Vector vector = dl2.z.f214882a;
            dl2.z.f214882a.remove(Long.valueOf(ddVar.field_id));
            FinderMentionUpdateEvent finderMentionUpdateEvent = new FinderMentionUpdateEvent();
            long j16 = ddVar.field_id;
            kc kcVar = finderMentionUpdateEvent.f51651g;
            kcVar.f213407a = j16;
            kcVar.f213410d = 0;
            finderMentionUpdateEvent.e();
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235379m;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235379m = u0Var;
        return dispatch(sVar, this.f235378i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6618;
    }

    @Override // qp2.u, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }
}
