package wi3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kn0.s;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f392246d;

    /* renamed from: e */
    public final /* synthetic */ long f392247e;

    /* renamed from: f */
    public final /* synthetic */ Continuation f392248f;

    public k(l lVar, long j16, Continuation continuation) {
        this.f392246d = lVar;
        this.f392247e = j16;
        this.f392248f = continuation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("media recorder stop file exist:");
        l lVar = this.f392246d;
        s sVar = lVar.f392251o;
        sb6.append(w6.k(sVar != null ? sVar.f291692c : null));
        sb6.append(" cost:");
        sb6.append(System.currentTimeMillis() - this.f392247e);
        m2.j("MicroMsg.CameraKitRecorder", sb6.toString(), null);
        s sVar2 = lVar.f392251o;
        boolean zK = w6.k(sVar2 != null ? sVar2.f291692c : null);
        Continuation continuation = this.f392248f;
        if (!zK) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(-2, null)));
            return;
        }
        s sVar3 = lVar.f392251o;
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(sVar3 != null ? sVar3.f291692c : null, true);
        m2.j("MicroMsg.CameraKitRecorder", "media result info:" + bVarC, null);
        if (bVarC == null) {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(-3, null)));
            return;
        }
        fn0.b bVar = new fn0.b(null, null, false, 0, 0, null, null, 0, 0, null, null, null, false, null, null, 0, 65535, null);
        bVar.f231925c = true;
        s sVar4 = lVar.f392251o;
        o.d(sVar4);
        String str = sVar4.f291692c;
        o.f(str, "getFilePath(...)");
        bVar.f231923a = str;
        s sVar5 = lVar.f392251o;
        String str2 = sVar5 != null ? sVar5.f291709t : null;
        if (str2 == null) {
            str2 = "";
        }
        bVar.f231924b = str2;
        bVar.f231926d = 0;
        bVar.f231927e = bVarC.f152630a;
        Result.Companion companion3 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(new oh5.l(0, bVar)));
    }
}
