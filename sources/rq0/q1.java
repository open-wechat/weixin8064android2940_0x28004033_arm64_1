package rq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f348274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(c5 c5Var, AudioCacheInfo audioCacheInfo, Continuation continuation) {
        super(2, continuation);
        this.f348273d = c5Var;
        this.f348274e = audioCacheInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f348273d, this.f348274e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q1 q1Var = (q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        w6 w6VarF3 = this.f348273d.F3();
        w6VarF3.getClass();
        AudioCacheInfo followAudioInfo = this.f348274e;
        kotlin.jvm.internal.o.g(followAudioInfo, "followAudioInfo");
        w6VarF3.O3();
        w6VarF3.U3(followAudioInfo);
        pq0.a0 a0Var = w6VarF3.L3().f348262w;
        if (a0Var != null && (str = followAudioInfo.f146500i) != null) {
            String str2 = w6VarF3.D3().f348179y.f29674b;
            if (a0Var.L(followAudioInfo, str, 1.0f, false)) {
                pq0.o oVarO = a0Var.o();
                if (oVarO != null) {
                    kotlin.jvm.internal.o.d(str2);
                    oVarO.F(str2);
                }
                MusicSegment musicSegmentM = a0Var.f329772b.f29855a.m();
                if (musicSegmentM != null) {
                    MJID mjid = musicSegmentM.f29972a;
                    kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
                    w6VarF3.S3(mjid);
                }
            }
        }
        po0.l lVar = w6VarF3.C;
        if (lVar != null) {
            lVar.f329146a.setLocalAudioList(ph5.b0.c(followAudioInfo));
        }
        po0.l lVar2 = w6VarF3.C;
        if (lVar2 != null) {
            lVar2.f329146a.onSelectMusic(followAudioInfo);
        }
        return oh5.f0.f319900a;
    }
}
