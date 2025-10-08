package qb2;

import android.os.Message;

/* loaded from: classes3.dex */
public final class t4 {

    /* renamed from: a */
    public static final t4 f334939a = new t4();

    /* renamed from: b */
    public static final oh5.g f334940b = oh5.h.a(q4.f334813d);

    /* renamed from: c */
    public static final oh5.g f334941c = oh5.h.a(s4.f334897d);

    /* renamed from: d */
    public static long f334942d;

    public static final void a(t4 t4Var, long j16) {
        t4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Micro.FinderLiveCommentTemporaryStorage", "[notifyDeleteTask] liveId:" + j16, null);
        oh5.g gVar = f334941c;
        Message messageObtainMessage = ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) gVar).getValue()).obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = Long.valueOf(j16);
        ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) gVar).getValue()).removeMessages(1, Long.valueOf(j16));
        ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) gVar).getValue()).sendMessageDelayed(messageObtainMessage, 30000L);
    }

    public final rj.l b() {
        return (rj.l) ((oh5.n) f334940b).getValue();
    }
}
