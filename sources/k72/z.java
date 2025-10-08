package k72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.aq1;
import wq4.sq1;
import wq4.tq1;

/* loaded from: classes3.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286897e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f286896d = hVar;
        this.f286897e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f286896d, continuation, this.f286897e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        LinkedList<sq1> linkedList;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        aq1 aq1Var = (aq1) ((m82.i) this.f286896d).f303345b;
        StringBuilder sb6 = new StringBuilder("FinderLiveKtvGetSongListRequest success, songToSing ");
        tq1 tq1Var = aq1Var.f394995d;
        if (tq1Var == null || (linkedList = tq1Var.f410945d) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (sq1 sq1Var : linkedList) {
                arrayList.add(sq1Var.f410092d + ": " + sq1Var.f410100o.f412736d.f411871e + ", status " + sq1Var.f410098m);
            }
        }
        sb6.append(arrayList);
        m2.j("FinderLiveRequestSongController", sb6.toString(), null);
        this.f286897e.f292782d = aq1Var;
        return oh5.f0.f319900a;
    }
}
