package k82;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.gift.widget.FinderRandomAnimTextView;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f287154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRandomAnimTextView f287155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderRandomAnimTextView finderRandomAnimTextView, Continuation continuation) {
        super(2, continuation);
        this.f287155e = finderRandomAnimTextView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f287155e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f287154d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f287154d = 1;
            if (kotlinx.coroutines.j1.b(500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FinderRandomAnimTextView finderRandomAnimTextView = this.f287155e;
        q2 q2Var = finderRandomAnimTextView.X1;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16) {
            g gVar = new g(finderRandomAnimTextView.getContext());
            LinkedList linkedList = finderRandomAnimTextView.U1;
            if (linkedList.size() > 1) {
                gVar.f7684a = linkedList.size() - 1;
                RecyclerView.LayoutManager layoutManager = finderRandomAnimTextView.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.startSmoothScroll(gVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
