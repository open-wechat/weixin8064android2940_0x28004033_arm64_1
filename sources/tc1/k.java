package tc1;

import com.tencent.mm.modelbase.c3;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.ae4;
import wq4.o07;
import wq4.p07;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a */
    public static final k f363518a = new k();

    public final Object a(ae4 ae4Var, Continuation continuation) {
        List listC = ph5.b0.c(ae4Var);
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp_moduseuserinfo";
        lVar.f66577d = 4891;
        o07 o07Var = new o07();
        o07Var.f406178d.addAll(listC);
        lVar.f66574a = o07Var;
        lVar.f66575b = new p07();
        c3.d(lVar.a(), new j(nVar), false);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (objA != aVar) {
            objA = f0Var;
        }
        return objA == aVar ? objA : f0Var;
    }
}
