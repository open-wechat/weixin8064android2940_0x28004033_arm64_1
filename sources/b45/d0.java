package b45;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tools.ShareImgUI;
import com.tencent.mm.ui.tools.ShareImgUI$$a;
import com.tencent.mm.ui.v9;
import e45.d1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import nt0.kc;

@cv4.b
/* loaded from: classes7.dex */
public final class d0 extends bv4.w implements ds2.b0 {
    public final void aa(Context context, cn.a aVar, Class cls, ds2.r rVar) {
        Intent intentSa = ((c90.r0) ((d90.e1) bv4.n0.c(d90.e1.class))).sa(context, rVar.f215823h, false, rVar.f215821f);
        d05.j0.a(intentSa, g10.b0.class);
        d05.j0.a(intentSa, g10.z.class);
        d05.j0.a(intentSa, d1.class);
        qq1.c cVar = qq1.c.MainUI;
        intentSa.putExtra("key_select_contact_report_page_id", 50096);
        if (aVar != null) {
            int i16 = aVar.f25376d;
            intentSa.putExtra("Retr_MsgTalker", aVar.getString(i16 + 1));
            intentSa.putExtra("Retr_Msg_Id", aVar.getLong(i16 + 0));
            intentSa.putExtra("Retr_Msg_Svr_Id", aVar.getLong(i16 + 2));
            intentSa.putExtra("msg_forward_sns_obj_id", aVar.getString(i16 + 4));
            intentSa.putExtra("msg_forward_exteral", aVar.getBoolean(i16 + 5));
            intentSa.putExtra("Retr_Msg_view_model", aVar.toXml());
        }
        if (cls == null) {
            d05.j0.a(intentSa, i10.k.class);
        } else {
            d05.j0.a(intentSa, cls);
        }
        intentSa.putExtra("ForwardParams_ForwardByUIC", rVar.f215816a);
        intentSa.putExtra("Select_block_List", ph5.n0.e0(rVar.f215822g, ",", null, null, 0, null, null, 62, null));
        intentSa.putExtra("ForwardParams_EnableContentClick", rVar.f215820e);
        intentSa.putExtra("ForwardParams_ReportFromScene", rVar.f215819d.f215830a);
        intentSa.putExtra("KEY_START_TIME", kc.c());
        ds2.c0 c0Var = rVar.f215824i;
        if (c0Var != null) {
            int i17 = ShareImgUI.f196908x;
            ((ShareImgUI$$a) c0Var).f196925a.d7(intentSa);
        }
        v9 v9Var = rVar.f215818c;
        int i18 = rVar.f215817b;
        if (i18 == -1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentSa);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/transmit/ForwardFeatureService", "openForwardPage", "(Landroid/content/Context;Lcom/tencent/mm/chatting/model/BaseChattingViewModel;Ljava/lang/Class;Lcom/tencent/mm/plugin/forward/ForwardActionInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/transmit/ForwardFeatureService", "openForwardPage", "(Landroid/content/Context;Lcom/tencent/mm/chatting/model/BaseChattingViewModel;Ljava/lang/Class;Lcom/tencent/mm/plugin/forward/ForwardActionInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (v9Var == null || !(context instanceof MMFragmentActivity)) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i18));
                arrayList2.add(intentSa);
                Collections.reverse(arrayList2);
                ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/ui/transmit/ForwardFeatureService", "openForwardPage", "(Landroid/content/Context;Lcom/tencent/mm/chatting/model/BaseChattingViewModel;Ljava/lang/Class;Lcom/tencent/mm/plugin/forward/ForwardActionInfo;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            }
        } else {
            ((MMFragmentActivity) context).mmStartActivityForResult(v9Var, intentSa, i18);
        }
        Activity activity2 = context instanceof Activity ? (Activity) context : null;
        if (activity2 != null) {
            activity2.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
        }
    }

    public void da(Context context, cn.a aVar, ds2.r forwardActionInfo) {
        c45.b bVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(forwardActionInfo, "forwardActionInfo");
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ForwardFeatureService", "viewmodel is null, can not forward", null);
            return;
        }
        List list = c45.g.f19560a;
        Iterator it = c45.g.f19560a.iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar = null;
                break;
            } else {
                bVar = (c45.b) it.next();
                if (kotlin.jvm.internal.o.b(aVar.getClass(), bVar.h())) {
                    break;
                }
            }
        }
        if (bVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ForwardFeatureService", "find no config, viewModel class: " + aVar.getClass() + ", please check newForward is open, or config is registered", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ForwardFeatureService", "start forward, viewModel:" + aVar + " config:" + bVar, null);
        aa(context, aVar, bVar.e(), forwardActionInfo);
    }
}
