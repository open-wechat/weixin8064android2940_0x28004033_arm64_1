package xm2;

import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes14.dex */
public final class y8 {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentSkipListMap f425305a = new ConcurrentSkipListMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentSkipListMap f425306b = new ConcurrentSkipListMap();

    /* renamed from: c, reason: collision with root package name */
    public final x8 f425307c = new x8(this);

    public final boolean a(y64.c cVar) {
        int i16 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().f445052y * 1000;
        y64.f0 f0Var = (y64.f0) cVar;
        long playerBufferedDurationMs = f0Var.getPlayerBufferedDurationMs() - f0Var.getCurrentPositionMs();
        return playerBufferedDurationMs < ((long) i16) && playerBufferedDurationMs < f0Var.getDurationMs();
    }

    public final void b(String mediaId, y64.c player) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(player, "player");
        v8 v8Var = (v8) this.f425305a.get(mediaId);
        if (v8Var == null || !a(player)) {
            return;
        }
        v8Var.f425240c++;
    }
}
