package k72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.tp1;

/* loaded from: classes9.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286752e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f286751d = hVar;
        this.f286752e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f286751d, continuation, this.f286752e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList linkedList;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        tp1 tp1Var = (tp1) ((m82.i) this.f286751d).f303345b;
        StringBuilder sb6 = new StringBuilder("FinderLiveKtvGetMusicBoardRequest success, tab song list ");
        sb6.append((tp1Var == null || (linkedList = tp1Var.f410911d) == null) ? null : ph5.n0.e0(linkedList, null, null, null, 0, null, e0.f286760d, 31, null));
        m2.j("FinderLiveRequestSongController", sb6.toString(), null);
        this.f286752e.f292782d = tp1Var;
        return oh5.f0.f319900a;
    }
}
