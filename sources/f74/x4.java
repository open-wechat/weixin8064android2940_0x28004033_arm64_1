package f74;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.plugin.ting.TingMembershipTransparentUI;
import com.tencent.pigeon.ting.TingWecoinSubscribeResult;

/* loaded from: classes12.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMembershipTransparentUI f227098d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(TingMembershipTransparentUI tingMembershipTransparentUI) {
        super(1);
        this.f227098d = tingMembershipTransparentUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TingWecoinSubscribeResult it = (TingWecoinSubscribeResult) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("startMembershipSubscribe callback status: ");
        sb6.append(it.getStatus());
        sb6.append(", cancelled: ");
        TingMembershipTransparentUI tingMembershipTransparentUI = this.f227098d;
        sb6.append(tingMembershipTransparentUI.f164630f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingMembershipTransparentUI", sb6.toString(), null);
        if (!tingMembershipTransparentUI.f164630f) {
            ResultReceiver resultReceiver = (ResultReceiver) ((oh5.n) tingMembershipTransparentUI.f164629e).getValue();
            if (resultReceiver != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("key_result_status", (int) it.getStatus());
                resultReceiver.send(0, bundle);
            }
            tingMembershipTransparentUI.finish();
        }
        return oh5.f0.f319900a;
    }
}
