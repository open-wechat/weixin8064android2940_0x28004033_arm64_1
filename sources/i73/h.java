package i73;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ h f268044a = new h();

    public final void a(g73.a msgIdTalker) {
        kotlin.jvm.internal.o.g(msgIdTalker, "msgIdTalker");
        ((ll.o) ((i) n0.c(i.class))).getClass();
        jl.j jVarA = jl.j.f280842g.a();
        long j16 = msgIdTalker.f236580a;
        if (j16 <= 0 || !(!wk5.n0.K(msgIdTalker.a()))) {
            m2.j("MicroMsg.MsgSend.MsgSendingFSC", "invalid msgIdTalker " + msgIdTalker, null);
            return;
        }
        String str = j16 + ';' + msgIdTalker.a();
        m2.j("MicroMsg.MsgSend.MsgSendingFSC", "addSendingMsgIdTalker " + str, null);
        if (jVarA.I3().f(str)) {
            return;
        }
        jVarA.I3().x(str, 1);
    }

    public final boolean b(g73.a msgIdTalker) {
        kotlin.jvm.internal.o.g(msgIdTalker, "msgIdTalker");
        ((ll.o) ((i) n0.c(i.class))).getClass();
        jl.j jVarA = jl.j.f280842g.a();
        long j16 = msgIdTalker.f236580a;
        if (j16 <= 0 || !(!wk5.n0.K(msgIdTalker.a()))) {
            return false;
        }
        return jVarA.I3().f(j16 + ';' + msgIdTalker.a());
    }

    public final void c(g73.a msgIdTalker) {
        kotlin.jvm.internal.o.g(msgIdTalker, "msgIdTalker");
        ((ll.o) ((i) n0.c(i.class))).getClass();
        jl.j jVarA = jl.j.f280842g.a();
        String str = msgIdTalker.f236580a + ';' + msgIdTalker.a();
        m2.j("MicroMsg.MsgSend.MsgSendingFSC", "removeSendingMsgIdTalker " + str, null);
        jVarA.I3().remove(str);
    }
}
