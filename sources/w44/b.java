package w44;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import e64.d2;
import e64.e2;
import e64.v0;
import e64.w0;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f388905d;

    /* renamed from: e, reason: collision with root package name */
    public final o f388906e;

    /* renamed from: f, reason: collision with root package name */
    public e2 f388907f;

    public b(LinkedList cmds) {
        kotlin.jvm.internal.o.g(cmds, "cmds");
        l lVar = new l();
        lVar.f66577d = 5907;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusoplog";
        lVar.f66574a = new d2();
        lVar.f66575b = new e2();
        o oVarA = lVar.a();
        this.f388906e = oVarA;
        f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusOplogReq");
        ((d2) fVar).f219067d = cmds;
        StringBuilder sb6 = new StringBuilder("req cmds:");
        StringBuilder sb7 = new StringBuilder("items:");
        Iterator it = cmds.iterator();
        while (it.hasNext()) {
            v0 v0Var = (v0) it.next();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(v0Var);
            sb8.append('-');
            sb8.append(v0Var.f219358d);
            sb8.append(',');
            sb7.append(sb8.toString());
        }
        String string = sb7.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusOplog", sb6.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f388905d = callback;
        return dispatch(dispatcher, this.f388906e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5907;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 rr5, byte[] bArr) {
        String string;
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusOplog", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            f fVar = this.f388906e.f66621b.f66604a;
            this.f388907f = fVar instanceof e2 ? (e2) fVar : null;
            StringBuilder sb6 = new StringBuilder("rsp:");
            e2 e2Var = this.f388907f;
            if (e2Var != null) {
                StringBuilder sb7 = new StringBuilder("items:");
                LinkedList<w0> linkedList = e2Var.f219078d;
                if (linkedList != null) {
                    for (w0 w0Var : linkedList) {
                        sb7.append(w0Var + '-' + w0Var.f219367d + '-' + w0Var.f219368e + '-' + w0Var.f219369f);
                    }
                }
                string = sb7.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            } else {
                string = null;
            }
            sb6.append(string);
            m2.j("MicroMsg.TextStatus.NetSceneTextStatusOplog", sb6.toString(), null);
        }
        u0 u0Var = this.f388905d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
