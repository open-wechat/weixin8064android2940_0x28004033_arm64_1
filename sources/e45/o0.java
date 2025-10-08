package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.chatting.dc;

/* loaded from: classes7.dex */
public final class o0 extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new sx4.c();
    }

    @Override // i10.i
    public String K3() {
        String xml;
        qn4.c cVarM = ((sx4.c) O3()).m();
        return (cVarM == null || (xml = cVarM.toXml()) == null) ? "" : xml;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        n0 n0Var = (n0) d05.z.f207384a.a(activity).a(n0.class);
        String strP3 = P3();
        sx4.c cVar = (sx4.c) O3();
        long j16 = cVar.getLong(cVar.f25376d + 0);
        sx4.c cVar2 = (sx4.c) O3();
        n0Var.J3(strP3, j16, cVar2.getString(cVar2.f25376d + 1), ((sx4.c) O3()).getScene() == 1, dc.d(action.f428831b));
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        rn0.q qVarN3 = N3();
        if (qVarN3 != null) {
            ((ww.w0) rn0.d1.a()).aa(qVarN3, qVarN3.f347415d, qVarN3.G, toUser, "", null, true);
        }
    }
}
