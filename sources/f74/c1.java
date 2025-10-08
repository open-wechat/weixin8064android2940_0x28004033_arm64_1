package f74;

import com.tencent.pigeon.ting.AsyncResult;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class c1 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f226634a;

    public c1(di5.l lVar) {
        this.f226634a = lVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "buyWCCoin onFailed, errorType = " + i16 + ", errorCode = " + i17 + ", errorMsg = " + str, null);
        Result.Companion companion = Result.INSTANCE;
        this.f226634a.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(-1L, "buyWCCoin fail!", new byte[0]))));
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        Result.Companion companion = Result.INSTANCE;
        this.f226634a.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(0L, "", new byte[0]))));
    }
}
