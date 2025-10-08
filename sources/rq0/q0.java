package rq0;

import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.segments.Segment;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f348268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f348269f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ no0.e f348270g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Segment f348271h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PlaybackSession f348272i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(boolean z16, u0 u0Var, no0.e eVar, Segment segment, PlaybackSession playbackSession, Continuation continuation) {
        super(2, continuation);
        this.f348268e = z16;
        this.f348269f = u0Var;
        this.f348270g = eVar;
        this.f348271h = segment;
        this.f348272i = playbackSession;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f348268e, this.f348269f, this.f348270g, this.f348271h, this.f348272i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
