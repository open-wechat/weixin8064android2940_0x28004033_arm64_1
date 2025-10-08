package hh2;

import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f261687e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f261687e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f261687e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261686d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f261686d = 1;
            if (j1.b(50L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        z zVar = this.f261687e;
        if (zVar.f261714x) {
            FinderChildRecyclerView finderChildRecyclerView = zVar.f261700j;
            if (finderChildRecyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            boolean z17 = finderChildRecyclerView.f1();
            FinderParentRecyclerView finderParentRecyclerViewC = ((fh2.j) zVar.f261693c.f270045g).f229341g.c();
            boolean z18 = finderParentRecyclerViewC != null && finderParentRecyclerViewC.g1();
            m2.j(zVar.f261695e, "onUserVisibleFocused isScrollTop: " + z17 + " isParentScrollBottom: " + z18, null);
            if (z17 || z18) {
                z16 = z17;
            } else {
                FinderChildRecyclerView finderChildRecyclerView2 = zVar.f261700j;
                if (finderChildRecyclerView2 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(finderChildRecyclerView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/fragment/LiveStreamTabFragmentViewCallback$onUserVisibleFocused$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "scrollToPosition", "(I)V");
                finderChildRecyclerView2.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(finderChildRecyclerView2, "com/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/fragment/LiveStreamTabFragmentViewCallback$onUserVisibleFocused$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "scrollToPosition", "(I)V");
            }
            ((fh2.j) zVar.f261693c.f270045g).f229341g.j(z16);
        }
        return f0.f319900a;
    }
}
