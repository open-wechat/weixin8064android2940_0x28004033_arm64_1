package cc4;

import com.tencent.mm.plugin.vlog.ui.thumb.FrameListView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes10.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f22905d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f22906e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameListView f22907f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(FrameListView frameListView, Continuation continuation) {
        super(2, continuation);
        this.f22907f = frameListView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f22907f, continuation);
        vVar.f22906e = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22905d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f22906e;
            FrameListView frameListView = this.f22907f;
            m2.j(frameListView.f165945d, x0Var.hashCode() + " setTrackInfo launch", null);
            a aVar2 = frameListView.f165947f;
            if (aVar2 != null) {
                m2.j(frameListView.f165945d, x0Var.hashCode() + " setTrackInfo init thumb fetcher", null);
                l65.k kVar = frameListView.f165962x;
                if (kVar != null) {
                    kVar.destroy();
                }
                l65.k kVarA = frameListView.f165963y.a(aVar2, frameListView.f165964z);
                frameListView.f165962x = kVarA;
                if (kVarA != null) {
                    kVarA.setSize(aVar2.f22827a, aVar2.f22828b);
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(x0Var.hashCode());
                sb6.append(" setTrackInfo finish init thumb fetcher, frames.size:");
                LinkedList linkedList = aVar2.f22833g;
                sb6.append(linkedList.size());
                String string = sb6.toString();
                String str = frameListView.f165945d;
                m2.j(str, string, null);
                l65.k kVar2 = frameListView.f165962x;
                if (kVar2 != null) {
                    kVar2.a(ph5.b0.c(new Long(0L)), new s(frameListView));
                }
                l65.k kVar3 = frameListView.f165962x;
                if (kVar3 != null) {
                    ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Long(((m) it.next()).f22880a));
                    }
                    kVar3.a(arrayList, new t(frameListView, aVar2));
                }
                m2.j(str, x0Var.hashCode() + " setTrackInfo request layout", null);
                if (!frameListView.isInLayout() || aVar2.f22834h) {
                    kotlinx.coroutines.o0 o0Var = p1.f293214a;
                    f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                    u uVar = new u(frameListView, null);
                    this.f22905d = 1;
                    if (kotlinx.coroutines.l.g(f3Var, uVar, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
