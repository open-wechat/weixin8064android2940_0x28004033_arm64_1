package g10;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.bc;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.contact.wa;
import d90.k1;
import java.util.List;
import ox0.t1;
import p53.s1;
import wk5.n0;

/* loaded from: classes7.dex */
public final class g extends i10.i {

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f234940p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f234940p = oh5.h.a(new e(this));
    }

    @Override // i10.i
    public cn.a J3() {
        return new ex4.a();
    }

    @Override // i10.i
    public String K3() {
        String xml;
        rn4.a aVarK = ((ex4.a) O3()).k();
        return (aVarK == null || (xml = aVarK.toXml()) == null) ? "" : xml;
    }

    @Override // i10.i
    public void L3(List usernameList) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        oh5.g gVar = this.f234940p;
        String str = (String) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(str, "<get-cardReceiveUsername>(...)");
        if (n0.K(str)) {
            super.L3(usernameList);
            return;
        }
        String str2 = (String) ph5.n0.X(usernameList);
        if (str2 == null) {
            str2 = "";
        }
        ex4.a aVar = new ex4.a();
        rn4.a aVar2 = new rn4.a();
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).getClass();
        String strA = wa.a(str2, null);
        kotlin.jvm.internal.o.f(strA, "getCardMsg(...)");
        aVar2.fromXml(strA);
        aVar.o(aVar2);
        List listC = ph5.b0.c((String) ((oh5.n) gVar).getValue());
        i10.i.f266183o.a(getContext(), aVar, listC, R3(), true, null, null, new f(this, listC, str2));
    }

    @Override // i10.i
    public boolean S3(y25.c action) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(action, "action");
        k1 k1Var = (k1) bv4.n0.c(k1.class);
        AppCompatActivity context = getActivity();
        String textContent = getString(R.string.ifb);
        ((bc) k1Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(textContent, "textContent");
        dc.r(context, textContent, dc.d(action.f428831b));
        return true;
    }

    public final void W3(String str, String str2) {
        if (!d3.g4(str2)) {
            ((u5) s1.a()).ga(str2, str, d3.E4(str), null);
        } else if (((t1) ((mx0.y) bv4.n0.c(mx0.y.class))).ma(str, str2)) {
            ((t1) ((mx0.y) bv4.n0.c(mx0.y.class))).getClass();
            sx0.f.e(str2, str);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        if (((ex4.a) O3()).k() == null) {
            ex4.a aVar = (ex4.a) O3();
            rn4.a aVar2 = new rn4.a();
            ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
            String strM = ((ex4.a) O3()).m();
            ((b45.d0) b0Var).getClass();
            String strA = wa.a(strM, null);
            if (strA == null) {
                strA = "";
            }
            aVar2.fromXml(strA);
            aVar.o(aVar2);
        }
        getActivity().getIntent().putExtra("Select_Send_Card", true);
        Intent intent = getActivity().getIntent();
        rn4.a aVarK = ((ex4.a) O3()).k();
        intent.putExtra("Select_Talker_Name", aVarK != null ? aVarK.getUsername() : null);
    }
}
