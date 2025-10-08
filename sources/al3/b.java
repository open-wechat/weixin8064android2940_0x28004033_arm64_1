package al3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.remittance.mobile.cgi.NetSceneMobileRemitGetRecvInfo$DelayOptionParcel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import oq4.l;
import wq4.l90;
import wq4.yb6;
import zk3.h;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: a */
    public static int f4143a;

    public static void a(Context context, yb6 yb6Var) {
        ArrayList arrayList;
        m2.j("MicroMsg.mobileRemit.MobileRemitHelper", "goMobileRemitUI()", null);
        Intent intent = new Intent();
        intent.putExtra("key_rcvr_openid", yb6Var.f415090h);
        intent.putExtra("key_rcvr_token", yb6Var.f415091i);
        intent.putExtra("key_wx_name", yb6Var.f415092m);
        intent.putExtra("key_real_name", yb6Var.f415093n);
        intent.putExtra("key_phone", yb6Var.f415094o);
        intent.putExtra("key_img_url", yb6Var.f415095p);
        intent.putExtra("key_amount_remind_bit", yb6Var.f415096q);
        LinkedList linkedList = yb6Var.f415097r;
        int i16 = h.f445913w;
        if (linkedList == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(new NetSceneMobileRemitGetRecvInfo$DelayOptionParcel((l90) it.next()));
            }
        }
        intent.putExtra("key_delay_options", arrayList);
        intent.putExtra("key_check_name_wording", yb6Var.f415098s);
        intent.putExtra("key_check_name_mask", yb6Var.f415099t);
        intent.putExtra("key_get_rcvr_ext", yb6Var.f415100u);
        intent.putExtra("key_timestamp_ms", yb6Var.f415101v);
        l.j(context, "remittance", ".mobile.ui.MobileRemittanceUI", intent, null);
    }
}
