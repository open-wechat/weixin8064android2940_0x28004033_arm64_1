package ix3;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.storage.n2;
import com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import nz3.p;
import oz3.b0;
import pw3.x0;
import wq4.sy5;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f274979a = new b();

    public final void a(Context context, p pVar, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("jumpToFoldPage", "com.tencent.mm.plugin.sns.router.SnsRouter");
        o.g(context, "context");
        m2.j("MicroMsg.SnsRouter", "jumpToFoldPage v3:" + z16, null);
        if (pVar == null) {
            m2.e("MicroMsg.SnsRouter", "jumpToFoldPage fail with null info", null);
            SnsMethodCalculate.markEndTimeMs("jumpToFoldPage", "com.tencent.mm.plugin.sns.router.SnsRouter");
            return;
        }
        if (pVar.r1() == null) {
            m2.e("MicroMsg.SnsRouter", "jumpToFoldPage fail with null wsGroupStruct", null);
            SnsMethodCalculate.markEndTimeMs("jumpToFoldPage", "com.tencent.mm.plugin.sns.router.SnsRouter");
            return;
        }
        if (pVar.p1() == null) {
            m2.e("MicroMsg.SnsRouter", "jumpToFoldPage fail with null wsFoldDetail", null);
            SnsMethodCalculate.markEndTimeMs("jumpToFoldPage", "com.tencent.mm.plugin.sns.router.SnsRouter");
            return;
        }
        sy5 sy5VarR1 = pVar.r1();
        if (sy5VarR1 == null) {
            SnsMethodCalculate.markEndTimeMs("jumpToFoldPage", "com.tencent.mm.plugin.sns.router.SnsRouter");
            return;
        }
        n2 n2VarP1 = pVar.p1();
        if (n2VarP1 == null) {
            SnsMethodCalculate.markEndTimeMs("jumpToFoldPage", "com.tencent.mm.plugin.sns.router.SnsRouter");
            return;
        }
        LinkedList<Long> snsIds = sy5VarR1.f410291d;
        if (snsIds.isEmpty()) {
            m2.e("MicroMsg.SnsRouter", "jumpToFoldPage fail with empty snsIds", null);
            SnsMethodCalculate.markEndTimeMs("jumpToFoldPage", "com.tencent.mm.plugin.sns.router.SnsRouter");
            return;
        }
        o.f(snsIds, "snsIds");
        for (Long l16 : snsIds) {
            b0 b0Var = b0.f323496a;
            o.d(l16);
            b0Var.d(x0.t0(l16.longValue()));
        }
        Intent intent = new Intent();
        if (z16) {
            intent.setClass(context, SnsWsFoldDetailUIV3.class);
            intent.putExtra("key_ws_include_feed_id", z17);
            intent.putExtra("key_ws_feed_id", pVar.G0());
            intent.putExtra("key_ws_detail_username", pVar.m1().UserName);
            ArrayList arrayList = new ArrayList(snsIds);
            v.a0(arrayList, new a(pVar));
            intent.putExtra("key_ws_feed_count", arrayList.size());
        } else {
            intent.setClass(context, SnsWsFoldDetailUI.class);
            intent.putExtra("key_ws_group_id", n2VarP1.field_groupId);
            Object obj = snsIds.get(0);
            o.f(obj, "get(...)");
            intent.putExtra("key_ws_detail_max_id", ((Number) obj).longValue());
            Object obj2 = snsIds.get(snsIds.size() - 1);
            o.f(obj2, "get(...)");
            intent.putExtra("key_ws_detail_min_id", ((Number) obj2).longValue());
            intent.putExtra("key_ws_detail_username", pVar.m1().UserName);
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator it = snsIds.iterator();
        while (it.hasNext()) {
            Long l17 = (Long) it.next();
            o.d(l17);
            arrayList2.add(x0.s0(l17.longValue()));
        }
        intent.putStringArrayListExtra("key_ws_str_sns_id_list", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/plugin/sns/router/SnsRouter", "jumpToFoldPage", "(Landroid/content/Context;Lcom/tencent/mm/plugin/sns/ui/improve/model/ImproveSnsInfo;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList3.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/router/SnsRouter", "jumpToFoldPage", "(Landroid/content/Context;Lcom/tencent/mm/plugin/sns/ui/improve/model/ImproveSnsInfo;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        l0 l0Var = l0.f155111l0;
        l0Var.l(snsIds, n2VarP1.field_groupId, pVar.m1().UserName);
        l0Var.c0(n2VarP1.field_groupId, true);
        SnsMethodCalculate.markEndTimeMs("jumpToFoldPage", "com.tencent.mm.plugin.sns.router.SnsRouter");
    }
}
