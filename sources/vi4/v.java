package vi4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.sc6;
import wq4.tf3;

/* loaded from: classes6.dex */
public final class v implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ x f382906a;

    /* renamed from: b */
    public final /* synthetic */ a0 f382907b;

    /* renamed from: c */
    public final /* synthetic */ int f382908c;

    public v(x xVar, a0 a0Var, int i16) {
        this.f382906a = xVar;
        this.f382907b = a0Var;
        this.f382908c = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        x xVar = this.f382906a;
        LinkedList linkedList = xVar.f382917h;
        a0 a0Var = this.f382907b;
        linkedList.remove(a0Var);
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.WebTransCgiLogic", "translate: onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        HashSet hashSet = xVar.f382915f;
        int i18 = this.f382908c;
        if (!hashSet.contains(Integer.valueOf(i18))) {
            m2.s("MicroMsg.WebTransCgiLogic", "translate: hashCode has been erased, lifecycle is end!", null);
            xVar.f382915f.remove(Integer.valueOf(i18));
            return;
        }
        kotlin.jvm.internal.o.d(oVar);
        xVar.getClass();
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetTransTextResponse");
        tf3 tf3Var = (tf3) fVar;
        Iterator it = a0Var.f382816a.iterator();
        int i19 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i26 = i19 + 1;
            if (i19 < 0) {
                ph5.c0.p();
                throw null;
            }
            z zVar = (z) next;
            sc6 sc6Var = (sc6) tf3Var.f410730e.get(i19);
            zVar.f382931c = sc6Var != null ? sc6Var.f409800e : null;
            sc6 sc6Var2 = (sc6) tf3Var.f410730e.get(i19);
            zVar.f382932d = sc6Var2 != null ? sc6Var2.f409802g : null;
            i19 = i26;
        }
        xVar.a();
        ah0.v.V(new w(xVar, a0Var));
    }
}
