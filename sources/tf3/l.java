package tf3;

import android.content.Intent;
import b45.u5;
import bv4.n0;
import bw.f0;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.HashMap;
import ox0.t1;
import p53.s1;

/* loaded from: classes7.dex */
public class l implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f364274d;

    public l(a0 a0Var) {
        this.f364274d = a0Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 != -1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("be_send_card_name");
        String stringExtra2 = intent.getStringExtra("received_card_name");
        boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
        String stringExtra3 = intent.getStringExtra("custom_send_text");
        if (!d3.g4(stringExtra)) {
            ((u5) s1.a()).ga(stringExtra, stringExtra2, booleanExtra, null);
        } else if (((t1) ((mx0.y) n0.c(mx0.y.class))).ma(stringExtra2, stringExtra)) {
            sx0.f.e(stringExtra, stringExtra2);
        }
        ((u5) s1.a()).ma(stringExtra3, stringExtra2);
        a0 a0Var = this.f364274d;
        MMActivity mMActivity = a0Var.f364243d;
        com.tencent.mm.ui.widget.snackbar.j.b(mMActivity.getString(R.string.f_p), null, mMActivity, null, null);
        if (d3.G3(a0Var.f364244e.h1())) {
            boolean zA4 = d3.A4(stringExtra2);
            int intExtra = a0Var.f364243d.getIntent().getIntExtra("chat_from_scene", 0);
            HashMap map = new HashMap();
            map.put("chat_name", a0Var.f364244e.h1());
            map.put("enter_type", Integer.valueOf(f0.a(intExtra)));
            map.put("view_id", "yuanbao_recom_friend_suc");
            map.put("recom_type", Integer.valueOf(zA4 ? 1 : 0));
            map.put("recom_chat", stringExtra);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", map, 34004);
        }
    }
}
