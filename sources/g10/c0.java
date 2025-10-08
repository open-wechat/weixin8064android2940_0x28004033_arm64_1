package g10;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import b45.u5;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.bc;
import com.tencent.mm.ui.chatting.dc;
import d90.k1;
import nt0.b2;
import p53.s1;

/* loaded from: classes7.dex */
public final class c0 extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new kz4.a();
    }

    @Override // i10.i
    public String K3() {
        return ((kz4.a) O3()).k();
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        rn0.q qVarN3 = N3();
        String textContent = qVarN3 != null ? qVarN3.f347423f : null;
        if (textContent == null) {
            textContent = P3();
        }
        k1 k1Var = (k1) n0.c(k1.class);
        AppCompatActivity context = getActivity();
        ((bc) k1Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(textContent, "textContent");
        dc.r(context, textContent, dc.d(action.f428831b));
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        rn0.q qVarN3 = N3();
        String strP3 = qVarN3 != null ? qVarN3.f347423f : null;
        if (strP3 == null) {
            strP3 = P3();
        }
        if (x8.K0(strP3)) {
            m2.e("MicroMsg.ForwardTextUIC", "processTextTransfer: msgContent empty", null);
        } else if (x8.K0(toUser)) {
            m2.e("MicroMsg.ForwardTextUIC", "processTextTransfer: toUser empty", null);
        } else {
            ((u5) s1.a()).Fa(toUser, strP3, b2.A(toUser), 0);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        rn0.q qVarN3 = N3();
        if (!(qVarN3 != null && qVarN3.f347435i == 53)) {
            rn0.q qVarN32 = N3();
            if (!(qVarN32 != null && qVarN32.f347435i == 57)) {
                rn0.q qVarN33 = N3();
                if (!(qVarN33 != null && qVarN33.f347435i == 1)) {
                    return;
                }
            }
        }
        kz4.a aVar = (kz4.a) O3();
        rn0.q qVarN34 = N3();
        String strP3 = qVarN34 != null ? qVarN34.f347423f : null;
        if (strP3 == null) {
            strP3 = P3();
        }
        aVar.m(strP3);
    }
}
