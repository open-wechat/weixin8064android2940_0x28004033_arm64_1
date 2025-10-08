package k72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.eq1;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286889e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f286888d = hVar;
        this.f286889e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f286888d, continuation, this.f286889e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = (w) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        eq1 eq1Var = (eq1) ((m82.i) this.f286888d).f303345b;
        StringBuilder sb6 = new StringBuilder("FinderLiveKtvGetSongSungListRequest success, songHasSung ");
        LinkedList<sq1> song_sung_list = eq1Var.f398395d;
        kotlin.jvm.internal.o.f(song_sung_list, "song_sung_list");
        ArrayList arrayList = new ArrayList(ph5.d0.q(song_sung_list, 10));
        for (sq1 sq1Var : song_sung_list) {
            arrayList.add(sq1Var.f410092d + ": " + sq1Var.f410100o.f412736d.f411871e + ", status " + sq1Var.f410098m);
        }
        sb6.append(arrayList);
        m2.j("FinderLiveRequestSongController", sb6.toString(), null);
        this.f286889e.f292782d = eq1Var;
        return oh5.f0.f319900a;
    }
}
