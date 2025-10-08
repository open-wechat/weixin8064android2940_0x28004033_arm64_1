package h43;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import nt0.w1;
import xp4.l3;

/* loaded from: classes.dex */
public class u extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ String f259040e;

    /* renamed from: f */
    public final /* synthetic */ WeakReference f259041f;

    /* renamed from: g */
    public final /* synthetic */ long f259042g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, int i16, l3 l3Var, String str, WeakReference weakReference, long j16) {
        super(i16, l3Var);
        this.f259040e = str;
        this.f259041f = weakReference;
        this.f259042g = j16;
    }

    @Override // p53.a
    public void a(View view) {
        HashMap map = new HashMap();
        map.put("chat_name", this.f259040e);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("mass_send_sys_msg_tips", "view_clk", map, 31081);
        boolean zY = w1.y();
        WeakReference weakReference = this.f259041f;
        if (zY) {
            Context context = (Context) weakReference.get();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = ((Context) weakReference.get()).getString(R.string.m6f);
            b4Var.c();
            return;
        }
        Intent intent = new Intent((Context) weakReference.get(), (Class<?>) MassSendHistoryUI.class);
        long j16 = this.f259042g;
        intent.putExtra("INTENT_POSITION_MASS_INFO", String.valueOf(j16));
        Context context2 = (Context) weakReference.get();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/masssend/model/HandleMasSendTipClickListener$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/masssend/model/HandleMasSendTipClickListener$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.HandleMasSendTipClickListener", "onClickImp:" + j16, null);
    }
}
