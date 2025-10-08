package ce2;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import wq4.s62;

/* loaded from: classes.dex */
public final class g implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f23200a;

    public g(t tVar) {
        this.f23200a = tVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        byte[] byteArrayExtra;
        if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("KEY_PARAMS_WHITE_LIST")) == null) {
            return;
        }
        s62 s62Var = new s62();
        s62Var.parseFrom(byteArrayExtra);
        t tVar = this.f23200a;
        s62 s62Var2 = (s62) tVar.C.getCustom(2);
        if (s62Var2 != null) {
            s62Var2.set(2, s62Var.getList(2));
            s62Var2.set(0, s62Var.getList(0));
            s62Var2.set(1, s62Var.getList(1));
        }
        tVar.G3();
        tVar.I3();
        m2.j("FinderLiveChargeWhiteListUIC", "live_charge_step100 onActivityResult liveChargeInfo:" + qd2.a.f335566a.k(tVar.C), null);
        AppCompatActivity activity = tVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
        ((FinderLiveVisitorWhiteListUI) activity).V6();
    }
}
