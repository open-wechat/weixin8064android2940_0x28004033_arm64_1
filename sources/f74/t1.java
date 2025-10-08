package f74;

import com.tencent.pigeon.ting.AsyncResult;
import gf5.ib0;
import kotlin.Result;
import wq4.oi3;

/* loaded from: classes8.dex */
public final class t1 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f226976a;

    public t1(di5.l lVar) {
        this.f226976a = lVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "getWeCoinBalance onFailed, errorType: " + i16 + ", errorCode: " + i17 + ", msg: " + str, null);
        Result.Companion companion = Result.INSTANCE;
        this.f226976a.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(-1L, "getWCCoinBalance fail!", new byte[0]))));
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        oi3 data = (oi3) obj;
        kotlin.jvm.internal.o.g(data, "data");
        ib0 ib0Var = new ib0();
        ib0Var.f240957d = data.f406582d;
        ib0Var.f240958e[1] = true;
        Result.Companion companion = Result.INSTANCE;
        this.f226976a.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(0L, "", ib0Var.toByteArray()))));
    }
}
