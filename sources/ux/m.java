package ux;

import com.tencent.pigeon.ecs.EcsAppPayResult;
import gf5.k6;
import kotlin.Result;

/* loaded from: classes4.dex */
public final class m implements gc0.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f376611a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f376612b;

    public m(String str, di5.l lVar) {
        this.f376611a = str;
        this.f376612b = lVar;
    }

    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "callAppPay resultCode:" + i16 + ", resultMsg:" + str, null);
        int i17 = i16 != 0 ? i16 != 2 ? 2 : 3 : 1;
        k6 k6Var = new k6();
        String str2 = this.f376611a;
        k6Var.f241541d = str2;
        boolean[] zArr = k6Var.f241543f;
        zArr[1] = true;
        k6Var.f241542e = i17;
        zArr[2] = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "handleAppPayResp, orderId:" + str2 + ", paymentAction:" + i17, null);
        Result.Companion companion = Result.INSTANCE;
        this.f376612b.invoke(Result.m310boximpl(Result.m311constructorimpl(new EcsAppPayResult(0L, "", k6Var.toByteArray()))));
    }
}
