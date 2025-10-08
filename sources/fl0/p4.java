package fl0;

import com.tencent.mm.plugin.performance.watchdogs.ThreadWatchDog;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes11.dex */
public final class p4 extends sg.i {

    /* renamed from: a, reason: collision with root package name */
    public static final p4 f231141a = new p4();

    @Override // sg.i, sg.j
    public void c(long j16) {
        ((a5) ((com.tencent.mm.feature.performance.api.a) bv4.n0.c(com.tencent.mm.feature.performance.api.a.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadAccWatchDog", "onReport: " + ThreadWatchDog.getDog().sampling(j16) + ", duration=" + (j16 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL), null);
    }
}
