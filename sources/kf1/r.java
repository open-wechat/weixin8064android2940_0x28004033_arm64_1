package kf1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.AsyncResult;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class r implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f289070a;

    public r(di5.l lVar) {
        this.f289070a = lVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        m2.e("FlutterBizAudioInteractPlugin", "buyWCCoin onFailed, errorType = " + i16 + ", errorCode = " + i17 + ", errorMsg = " + str, null);
        Result.Companion companion = Result.INSTANCE;
        this.f289070a.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(-1L, "buyWCCoin fail!", new byte[0]))));
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        Result.Companion companion = Result.INSTANCE;
        this.f289070a.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(0L, "", new byte[0]))));
    }
}
