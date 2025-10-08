package uw0;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class y1 implements pw0.a {

    /* renamed from: a */
    public final /* synthetic */ SubscribeMsgRequestProxyUI f376412a;

    public y1(SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI) {
        this.f376412a = subscribeMsgRequestProxyUI;
    }

    public void a(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        int i18 = SubscribeMsgRequestProxyUI.f67752v;
        SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI = this.f376412a;
        m2.e("MicroMsg.SubscribeMsgRequestProxyUI", "subscribeMsgRequest onError bizUsername: %s, action: %d, errCode: %d, errMsg: %s", subscribeMsgRequestProxyUI.M6(), Integer.valueOf(i16), Integer.valueOf(i17), errMsg);
        r3 r3Var = subscribeMsgRequestProxyUI.f67754f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        SubscribeMsgRequestProxyUI.K6(this.f376412a, i17, errMsg, true, null, 8, null);
    }

    public void b(boolean z16, SubscribeMsgRequestResult result) {
        kotlin.jvm.internal.o.g(result, "result");
        int i16 = SubscribeMsgRequestProxyUI.f67752v;
        SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI = this.f376412a;
        m2.j("MicroMsg.SubscribeMsgRequestProxyUI", "onGetSubscribeListSuccess bizUsername: %s, %d, showDialog: %b", subscribeMsgRequestProxyUI.M6(), Integer.valueOf(result.f67665h.size()), Boolean.valueOf(z16));
        r3 r3Var = subscribeMsgRequestProxyUI.f67754f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        subscribeMsgRequestProxyUI.f67756h = pw0.s.b(subscribeMsgRequestProxyUI.f67756h);
        if (subscribeMsgRequestProxyUI.L6() == 1 || !z16) {
            SubscribeMsgRequestProxyUI.K6(this.f376412a, 0, "", false, null, 12, null);
        }
    }

    public void c(SubscribeMsgRequestResult result) {
        kotlin.jvm.internal.o.g(result, "result");
        int i16 = SubscribeMsgRequestProxyUI.f67752v;
        SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI = this.f376412a;
        String strM6 = subscribeMsgRequestProxyUI.M6();
        ArrayList<? extends Parcelable> arrayList = result.f67665h;
        m2.j("MicroMsg.SubscribeMsgRequestProxyUI", "onSubscribeMsgSuccess bizUsername: %s, %d", strM6, Integer.valueOf(arrayList.size()));
        subscribeMsgRequestProxyUI.f67756h = pw0.s.b(subscribeMsgRequestProxyUI.f67756h);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_result_data", arrayList);
        bundle.putString("key_result_ext_data", result.f67680z);
        SubscribeMsgRequestProxyUI.K6(this.f376412a, 0, "", false, bundle, 4, null);
    }
}
