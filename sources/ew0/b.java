package ew0;

import android.media.AudioTrack;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.j0;
import ho4.k0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b implements AudioTrack.OnPlaybackPositionUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ c f224300a;

    public b(c cVar) {
        this.f224300a = cVar;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack audioTrack) {
        Object objM311constructorimpl;
        m2.j("MicroMsg.MSP.AudioTrackAudioPlayer", "reach end", null);
        if (audioTrack != null) {
            c cVar = this.f224300a;
            try {
                Result.Companion companion = Result.INSTANCE;
                audioTrack.pause();
                audioTrack.flush();
                audioTrack.release();
                j0 j0Var = cVar.f224310j;
                if (j0Var != null) {
                    bv4.m mVarC = n0.c(k0.class);
                    o.f(mVarC, "getService(...)");
                    ((k0) mVarC).nh(j0Var);
                }
                cVar.f224310j = null;
                objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.e("MicroMsg.MSP.AudioTrackAudioPlayer", "stop audio track error", thM314exceptionOrNullimpl);
            }
            Result.m310boximpl(objM311constructorimpl);
        }
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onPeriodicNotification(AudioTrack audioTrack) {
    }
}
