package rq2;

import android.os.SystemClock;
import com.tencent.mm.flutter.base.MMFlutterLog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import io.flutter.embedding.engine.FlutterJNI;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f348612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f348613e;

    public t(long j16, Continuation continuation) {
        this.f348612d = j16;
        this.f348613e = continuation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI.setLogHandler(MMFlutterLog.INSTANCE.getLogHandler());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.CachedFlutterEngines", "init FlutterLoader cost:" + (SystemClock.elapsedRealtime() - this.f348612d) + " ms", null);
        Result.Companion companion = Result.INSTANCE;
        this.f348613e.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
