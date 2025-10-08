package h84;

import ah0.v;
import b94.g1;
import b94.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObject;
import com.tencent.unit_rc.WeakPtr;
import gf5.bc0;
import gf5.gc0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class l extends BaseObject implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public final g74.a f259917d;

    /* renamed from: e, reason: collision with root package name */
    public final g84.c f259918e;

    /* renamed from: f, reason: collision with root package name */
    public WeakPtr f259919f;

    /* renamed from: g, reason: collision with root package name */
    public a f259920g;

    /* renamed from: h, reason: collision with root package name */
    public q74.b f259921h;

    /* renamed from: i, reason: collision with root package name */
    public Boolean f259922i;

    public /* synthetic */ l(g74.a aVar, g84.c cVar, int i16, kotlin.jvm.internal.i iVar) {
        this(aVar, (i16 & 2) != 0 ? null : cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(n1 n1Var) {
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(n1Var != 0 ? n1Var.hashCode() : 0);
        m2.j("MicroMsg.TingMinimizeModule", "attachPlayApp playApp: %s", objArr);
        this.f259919f = new WeakPtr(n1Var);
        if (n1Var == 0 || ((do5.i) n1Var).getAppId() != bc0.TingChatRoom) {
            return;
        }
        j0();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j0() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "createFloatBallHelper type: "
            r0.<init>(r1)
            g74.a r1 = r4.f259917d
            r0.append(r1)
            java.lang.String r2 = ", playApp: "
            r0.append(r2)
            com.tencent.unit_rc.WeakPtr r2 = r4.f259919f
            r0.append(r2)
            java.lang.String r2 = ", hashCode: "
            r0.append(r2)
            int r2 = r4.hashCode()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MicroMsg.TingMinimizeModule"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            com.tencent.unit_rc.WeakPtr r0 = r4.f259919f
            if (r0 == 0) goto L97
            g84.c r0 = r4.f259918e
            if (r0 == 0) goto L41
            n84.h r1 = new n84.h
            r1.<init>(r0)
            com.tencent.unit_rc.WeakPtr r0 = r4.f259919f
            r1.o0(r0)
            r4.f259920g = r1
            return
        L41:
            java.lang.String r0 = "bizType"
            kotlin.jvm.internal.o.g(r1, r0)
            int r0 = r1.ordinal()
            r1 = 1
            if (r0 == 0) goto L71
            if (r0 == r1) goto L6b
            r2 = 2
            if (r0 == r2) goto L65
            r2 = 4
            if (r0 == r2) goto L5f
            r2 = 6
            if (r0 == r2) goto L59
            goto L71
        L59:
            u84.b r0 = new u84.b
            r0.<init>()
            goto L72
        L5f:
            o84.e r0 = new o84.e
            r0.<init>()
            goto L72
        L65:
            m84.l r0 = new m84.l
            r0.<init>()
            goto L72
        L6b:
            q84.e r0 = new q84.e
            r0.<init>()
            goto L72
        L71:
            r0 = r3
        L72:
            if (r0 == 0) goto L7a
            com.tencent.unit_rc.WeakPtr r2 = r4.f259919f
            r0.o0(r2)
            r3 = r0
        L7a:
            r4.f259920g = r3
            boolean r0 = r3 instanceof u84.b
            if (r0 == 0) goto L97
            java.lang.Class<wt.z> r0 = wt.z.class
            bv4.m r0 = bv4.n0.c(r0)
            wt.z r0 = (wt.z) r0
            h84.a r2 = r4.f259920g
            java.lang.String r3 = "null cannot be cast to non-null type com.tencent.mm.plugin.ting.playapp.tingmusic.TingMusicFloatBallHelper"
            kotlin.jvm.internal.o.e(r2, r3)
            u84.b r2 = (u84.b) r2
            vt.b r0 = (vt.b) r0
            r0.da(r1, r2)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h84.l.j0():void");
    }

    @Override // b94.g1
    public void n(gc0 playingInfo) {
        o.g(playingInfo, "playingInfo");
        v.V(new k(this, playingInfo));
    }

    @Override // b94.g1
    public void n1() {
        v.V(new i(this));
    }

    @Override // b94.g1
    public void p() {
        v.V(new j(this));
    }

    public l(g74.a tingBizType, g84.c cVar) {
        o.g(tingBizType, "tingBizType");
        this.f259917d = tingBizType;
        this.f259918e = cVar;
    }
}
