package rs0;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import oh5.f0;
import rg0.j1;
import rs0.h;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f348888a;

    /* renamed from: b, reason: collision with root package name */
    public final long f348889b;

    /* renamed from: c, reason: collision with root package name */
    public final long f348890c;

    /* renamed from: d, reason: collision with root package name */
    public final IListener f348891d;

    /* renamed from: e, reason: collision with root package name */
    public ITPPlayer f348892e;

    /* renamed from: f, reason: collision with root package name */
    public final d f348893f;

    public h(String playUrl, long j16, long j17, int i16, kotlin.jvm.internal.i iVar) {
        j17 = (i16 & 4) != 0 ? -1L : j17;
        kotlin.jvm.internal.o.g(playUrl, "playUrl");
        this.f348888a = playUrl;
        this.f348889b = j16;
        this.f348890c = j17;
        final b0 b0Var = b0.f50648d;
        this.f348891d = new IListener<VoipCallingStatusEvent>(b0Var) { // from class: com.tencent.mm.mj_template.sns.MusicPlayer$voipCallEventListener$1
            {
                this.__eventId = 1965200980;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ITPPlayer iTPPlayer;
                VoipCallingStatusEvent event = (VoipCallingStatusEvent) iEvent;
                o.g(event, "event");
                if (!j1.a()) {
                    return false;
                }
                int i17 = event.f52283g.f214197d;
                h hVar = this.f65711d;
                if (i17 == 11) {
                    ITPPlayer iTPPlayer2 = hVar.f348892e;
                    if (iTPPlayer2 != null) {
                        iTPPlayer2.setAudioGainRatio(1.0f);
                    }
                } else if (i17 == 7 && (iTPPlayer = hVar.f348892e) != null) {
                    iTPPlayer.setAudioGainRatio(0.0f);
                }
                return true;
            }
        };
        this.f348893f = new d();
    }

    public final void a() {
        Object objM311constructorimpl;
        f0 f0Var = null;
        m2.j("MicroMsg.MusicPlayer", "pausePlay: " + this.f348892e, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            ITPPlayer iTPPlayer = this.f348892e;
            if (iTPPlayer != null) {
                iTPPlayer.pause();
                f0Var = f0.f319900a;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("MicroMsg.MusicPlayer", "pausePlay: error", thM314exceptionOrNullimpl);
        }
    }

    public final void b() {
        Object objM311constructorimpl;
        f0 f0Var = null;
        m2.j("MicroMsg.MusicPlayer", "resumePlay: " + this.f348892e, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            ITPPlayer iTPPlayer = this.f348892e;
            if (iTPPlayer != null) {
                iTPPlayer.start();
                f0Var = f0.f319900a;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("MicroMsg.MusicPlayer", "resumePlay: error", thM314exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof rs0.e
            if (r0 == 0) goto L13
            r0 = r7
            rs0.e r0 = (rs0.e) r0
            int r1 = r0.f348885g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f348885g = r1
            goto L18
        L13:
            rs0.e r0 = new rs0.e
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f348883e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f348885g
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7b
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L33:
            java.lang.Object r2 = r0.f348882d
            rs0.h r2 = (rs0.h) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "startPlay: "
            r7.<init>(r2)
            java.lang.String r2 = r6.f348888a
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            java.lang.String r2 = "MicroMsg.MusicPlayer"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r5)
            com.tencent.thumbplayer.api.ITPPlayer r7 = r6.f348892e
            if (r7 == 0) goto L63
            r0.f348882d = r6
            r0.f348885g = r4
            java.lang.Object r7 = r6.d(r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            r2 = r6
        L64:
            com.tencent.mm.sdk.event.IListener r7 = r2.f348891d
            r7.alive()
            kotlinx.coroutines.o0 r7 = kotlinx.coroutines.p1.f293216c
            rs0.f r4 = new rs0.f
            r4.<init>(r2, r5)
            r0.f348882d = r5
            r0.f348885g = r3
            java.lang.Object r7 = kotlinx.coroutines.l.g(r7, r4, r0)
            if (r7 != r1) goto L7b
            return r1
        L7b:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rs0.h.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object d(Continuation continuation) {
        m2.j("MicroMsg.MusicPlayer", "stopPlay: " + this.f348888a, null);
        this.f348891d.dead();
        Object objG = kotlinx.coroutines.l.g(p1.f293216c, new g(this, null), continuation);
        return objG == uh5.a.f373049d ? objG : f0.f319900a;
    }
}
