package s85;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final /* synthetic */ class u extends kotlin.jvm.internal.m implements di5.a {
    public u(Object obj) {
        super(0, obj, p0.class, "quickConnectTTSComplete", "quickConnectTTSComplete()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        p0 p0Var = (p0) this.receiver;
        if (p0Var.C0()) {
            StringBuilder sb6 = new StringBuilder("startRingAfterQuickConnectTTS() called with: username = ");
            de4.a0 a0Var = p0Var.f353944d;
            sb6.append(a0Var != null ? a0Var.b() : null);
            sb6.append(", roomRole = ");
            sb6.append(p0Var.f353943c);
            sb6.append(", roomType = ");
            sb6.append(p0Var.f353942b);
            m2.j("MicroMsg.VoIPMP.CoreV2", sb6.toString(), null);
            de4.a0 a0Var2 = p0Var.f353944d;
            if (a0Var2 != null) {
                p95.e eVar = p0Var.f353947g;
                String strB = a0Var2.b();
                kotlin.jvm.internal.o.f(strB, "getName(...)");
                de4.t tVar = p0Var.f353942b;
                de4.t tVar2 = de4.t.MP_ROOM_TYPE_VIDEO;
                boolean z16 = tVar == tVar2;
                de4.s sVar = p0Var.f353943c;
                de4.s sVar2 = de4.s.MP_ROOM_ROLE_CALLER;
                eVar.a(strB, z16, sVar == sVar2, z85.b.f442854e, p0Var.f353946f.a(tVar == tVar2, sVar == sVar2));
            }
        }
        return oh5.f0.f319900a;
    }
}
