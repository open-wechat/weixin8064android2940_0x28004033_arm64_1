package ce2;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import wq4.s62;

/* loaded from: classes.dex */
public final class h implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f23201a;

    public h(t tVar) {
        this.f23201a = tVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("KEY_PARAMS_CHOOSE_WHITE_LIST") : null;
        List list = serializableExtra instanceof List ? (List) serializableExtra : null;
        if (list != null) {
            LinkedList linkedList = new LinkedList();
            k4.f304092a.G2(list, linkedList);
            t tVar = this.f23201a;
            s62 s62Var = (s62) tVar.C.getCustom(2);
            if (s62Var != null) {
                s62Var.set(3, linkedList);
                tVar.G3();
                tVar.I3();
            }
            m2.j("FinderLiveChargeWhiteListUIC", "live_charge_step101 onSelectWebListActivityResult liveChargeInfo:" + qd2.a.f335566a.k(tVar.C), null);
            AppCompatActivity activity = tVar.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
            ((FinderLiveVisitorWhiteListUI) activity).V6();
        }
    }
}
