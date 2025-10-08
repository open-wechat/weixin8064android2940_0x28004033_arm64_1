package qb2;

import android.os.Message;

/* loaded from: classes3.dex */
public final class r4 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public static final r4 f334858d = new r4();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        t4 t4Var = t4.f334939a;
        if (i16 == 1) {
            Object obj = it.obj;
            Long l16 = obj instanceof Long ? (Long) obj : null;
            if (l16 != null) {
                long jLongValue = l16.longValue();
                t4 t4Var2 = t4.f334939a;
                com.tencent.mm.sdk.platformtools.m2.j("Micro.FinderLiveCommentTemporaryStorage", "[delete] liveId=" + jLongValue, null);
                synchronized (t4Var2.b()) {
                }
            }
        }
        return true;
    }
}
