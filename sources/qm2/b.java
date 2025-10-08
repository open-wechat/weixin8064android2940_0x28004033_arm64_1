package qm2;

import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.c0;
import oh5.f0;
import wq4.q04;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ q04 f338078d;

    /* renamed from: e */
    public final /* synthetic */ o f338079e;

    /* renamed from: f */
    public final /* synthetic */ Object f338080f;

    /* renamed from: g */
    public final /* synthetic */ c0 f338081g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(q04 q04Var, o oVar, Object obj, c0 c0Var) {
        super(1);
        this.f338078d = q04Var;
        this.f338079e = oVar;
        this.f338080f = obj;
        this.f338081g = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z result = (z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("LogPost.FinderMediaProcessManager", "[processComposition] success:" + result.f165721a + " isCancel:" + result.f165723c, null);
        e.f338091e.remove(e.f338087a.j(this.f338078d));
        o oVar = this.f338079e;
        oVar.getClass();
        oVar.f338114b = result;
        this.f338079e.f338116d = result.f165721a ? 0 : -1;
        Object obj2 = this.f338080f;
        c0 c0Var = this.f338081g;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notifyAll();
        }
        return f0.f319900a;
    }
}
