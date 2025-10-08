package j72;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ws1;
import y62.ok;
import y62.wk;

/* loaded from: classes3.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f278152d;

    /* renamed from: e */
    public final /* synthetic */ f f278153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f278153e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f278153e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        View view;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278152d;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar = this.f278153e;
            View view2 = fVar.f278169h;
            View view3 = fVar.f278168g;
            if (view2 == null || view3 == null) {
                f0Var = null;
            } else {
                String str = fVar.f278167f;
                StringBuilder sb6 = new StringBuilder("on vote_desc back click, before animation,winnerContainner:");
                wk wkVar = fVar.f278166e;
                q qVar = wkVar.f432078o;
                sb6.append((qVar == null || (viewGroup2 = qVar.f278309h) == null) ? null : new Integer(viewGroup2.getVisibility()));
                sb6.append(",participantContainner:");
                a aVar2 = wkVar.f432079p;
                sb6.append((aVar2 == null || (viewGroup = aVar2.f278091g) == null) ? null : new Integer(viewGroup.getVisibility()));
                sb6.append(",voteDescContainer:");
                f fVar2 = wkVar.f432080q;
                sb6.append((fVar2 == null || (view = fVar2.f278169h) == null) ? null : new Integer(view.getVisibility()));
                m2.j(str, sb6.toString(), null);
                t.b(t.f278342a, fVar.f278167f, view2, view3, false, new d(fVar, view2, view3), null, 32, null);
                f0Var = f0Var2;
            }
            if (f0Var == null) {
                m2.j(fVar.f278167f, "on vote_desc back click without animation!", null);
                wk wkVar2 = fVar.f278166e;
                ws1 ws1Var = wkVar2.f432085v;
                if (ws1Var != null) {
                    ok okVar = wkVar2.f432088y;
                    di5.l lVar = wkVar2.f432087x;
                    this.f278152d = 1;
                    if (wkVar2.P3(okVar, ws1Var, false, false, lVar, this) == aVar) {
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
        return f0Var2;
    }
}
