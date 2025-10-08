package ls0;

import com.tencent.maas.MJMaasCore;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c3 implements MJMaasCore.OnBoolComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f299488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f299489b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f299490c;

    public c3(String str, long j16, Continuation continuation) {
        this.f299488a = str;
        this.f299489b = j16;
        this.f299490c = continuation;
    }

    @Override // com.tencent.maas.MJMaasCore.OnBoolComplete
    public final void onComplete(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "checkLocalTemplate: " + this.f299488a + ", " + this.f299489b + " -> " + z16, null);
        Result.Companion companion = Result.INSTANCE;
        this.f299490c.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
    }
}
