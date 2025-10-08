package cc4;

import com.tencent.mm.plugin.vlog.ui.thumb.EditFrameListView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f22877d;

    /* renamed from: e */
    public final /* synthetic */ EditFrameListView f22878e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(EditFrameListView editFrameListView, Continuation continuation) {
        super(2, continuation);
        this.f22878e = editFrameListView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f22878e, continuation);
        lVar.f22877d = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f22877d;
        m2.j("MicroMsg.EditFrameListView", x0Var.hashCode() + " setTrackInfo launch", null);
        EditFrameListView editFrameListView = this.f22878e;
        c1 c1Var = editFrameListView.f165926e;
        if (c1Var != null) {
            m2.j("MicroMsg.EditFrameListView", x0Var.hashCode() + " setTrackInfo init thumb fetcher", null);
            l65.k kVar = editFrameListView.f165940v;
            if (kVar != null) {
                kVar.destroy();
            }
            l65.h hVarA = l65.h.f296176h.a(c1Var.f22853n.f165556l);
            editFrameListView.f165940v = hVarA;
            hVarA.setSize(c1Var.f22827a, c1Var.f22828b);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(x0Var.hashCode());
            sb6.append(" setTrackInfo finish init thumb fetcher, frames.size:");
            LinkedList linkedList = c1Var.f22833g;
            sb6.append(linkedList.size());
            m2.j("MicroMsg.EditFrameListView", sb6.toString(), null);
            l65.k kVar2 = editFrameListView.f165940v;
            if (kVar2 != null) {
                kVar2.a(ph5.b0.c(new Long(0L)), new j(editFrameListView));
            }
            l65.k kVar3 = editFrameListView.f165940v;
            if (kVar3 != null) {
                ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Long(((m) it.next()).f22880a));
                }
                kVar3.a(arrayList, new k(editFrameListView, c1Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
