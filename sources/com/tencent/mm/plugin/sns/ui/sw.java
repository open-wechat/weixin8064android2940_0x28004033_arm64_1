package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class sw implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rw f160627d;

    public sw(rw rwVar) {
        this.f160627d = rwVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        wy wyVar;
        com.tencent.mm.plugin.sns.model.k8 k8Var;
        com.tencent.mm.sdk.platformtools.r4 r4Var;
        wy wyVar2;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$10");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof wy) || (wyVar = (wy) view.getTag()) == null) {
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$10";
        } else {
            com.tencent.mm.plugin.sns.model.q7 q7Var = com.tencent.mm.plugin.sns.model.q7.f154857a;
            SnsMethodCalculate.markStartTimeMs("clickWsFriendFeed", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
            String str3 = wyVar.f161601a;
            long j16 = wyVar.f161602b;
            if (TextUtils.isEmpty(str3)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsWsFoldManager", "[clickWsFriendFeed] userName empty and return function", null);
                SnsMethodCalculate.markEndTimeMs("clickWsFriendFeed", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
                wyVar2 = wyVar;
                str = "onClick";
                str2 = "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$10";
            } else {
                kotlin.jvm.internal.o.d(str3);
                String strD = q7Var.d(str3);
                com.tencent.mm.sdk.platformtools.r4 r4Var2 = com.tencent.mm.plugin.sns.model.q7.f154858b;
                String string = r4Var2.getString(strD, "");
                if (TextUtils.isEmpty(string)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "userName=" + str3 + ", first clickWsFriendFeed and record, now = " + jCurrentTimeMillis, null);
                    long j17 = wyVar.f161602b;
                    SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    r4Var2.A(strD, str3 + ",-1," + jCurrentTimeMillis + ",1," + j17 + ",1");
                    wyVar2 = wyVar;
                    str = "onClick";
                    str2 = "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$10";
                } else {
                    com.tencent.mm.plugin.sns.model.k8 k8VarA = com.tencent.mm.plugin.sns.model.k8.f154608g.a(string);
                    str = "onClick";
                    str2 = "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$10";
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    StringBuilder sb6 = new StringBuilder("userName=");
                    sb6.append(str3);
                    sb6.append(", second clickWsFriendFeed and record, now = ");
                    sb6.append(jCurrentTimeMillis2);
                    sb6.append(", lastClickFeedTime = ");
                    SnsMethodCalculate.markStartTimeMs("getLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    long j18 = k8VarA.f154611c;
                    SnsMethodCalculate.markEndTimeMs("getLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    sb6.append(j18);
                    sb6.append(" , secondClickWsFriendFeedTimeInterval = ");
                    sb6.append(com.tencent.mm.plugin.sns.model.q7.f154860d);
                    sb6.append(" ,origin clickFeedCount = ");
                    sb6.append(k8VarA.a());
                    sb6.append(", lastUnFoldTime = ");
                    sb6.append(k8VarA.b());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", sb6.toString(), null);
                    if (k8VarA.a() == com.tencent.mm.plugin.sns.model.q7.f154859c) {
                        SnsMethodCalculate.markStartTimeMs("getLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                        long j19 = k8VarA.f154611c;
                        SnsMethodCalculate.markEndTimeMs("getLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                        if (jCurrentTimeMillis2 - j19 < com.tencent.mm.plugin.sns.model.q7.f154860d) {
                            SnsMethodCalculate.markEndTimeMs("clickWsFriendFeed", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
                            wyVar2 = wyVar;
                        }
                    }
                    SnsMethodCalculate.markStartTimeMs("getLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    long j26 = k8VarA.f154611c;
                    SnsMethodCalculate.markEndTimeMs("getLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    if (jCurrentTimeMillis2 - j26 > com.tencent.mm.plugin.sns.model.q7.f154860d) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "now - lastClickFeedTime timeout, reset clickFeedCount = 1", null);
                        SnsMethodCalculate.markStartTimeMs("setClickFeedCount", "com.tencent.mm.plugin.sns.model.WsFoldData");
                        k8VarA.f154612d = 1;
                        SnsMethodCalculate.markEndTimeMs("setClickFeedCount", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "clickFeedCount++ and record, current clickFeedCount = " + k8VarA.a(), null);
                        int iA = k8VarA.a() + 1;
                        SnsMethodCalculate.markStartTimeMs("setClickFeedCount", "com.tencent.mm.plugin.sns.model.WsFoldData");
                        k8VarA.f154612d = iA;
                        SnsMethodCalculate.markEndTimeMs("setClickFeedCount", "com.tencent.mm.plugin.sns.model.WsFoldData");
                        if (k8VarA.a() == com.tencent.mm.plugin.sns.model.q7.f154859c) {
                            k8VarA.c(jCurrentTimeMillis2);
                            String strH = pw3.x0.h(nt0.kc.c());
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "[clickWsFriendFeed] report27795 groupId = " + j16 + ", userName = " + str3 + ", session = " + strH, null);
                            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            Long lValueOf = Long.valueOf(j16);
                            k8Var = k8VarA;
                            r4Var = r4Var2;
                            g0Var.c(27795, 1, lValueOf, str3, strH, 1, 1);
                        }
                        SnsMethodCalculate.markStartTimeMs("setLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                        k8Var.f154611c = jCurrentTimeMillis2;
                        SnsMethodCalculate.markEndTimeMs("setLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                        wyVar2 = wyVar;
                        k8Var.e(wyVar2.f161602b);
                        k8Var.d(1);
                        r4Var.A(strD, k8Var.toString());
                    }
                    k8Var = k8VarA;
                    r4Var = r4Var2;
                    SnsMethodCalculate.markStartTimeMs("setLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    k8Var.f154611c = jCurrentTimeMillis2;
                    SnsMethodCalculate.markEndTimeMs("setLastClickFeedTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
                    wyVar2 = wyVar;
                    k8Var.e(wyVar2.f161602b);
                    k8Var.d(1);
                    r4Var.A(strD, k8Var.toString());
                }
                SnsMethodCalculate.markEndTimeMs("clickWsFriendFeed", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
            }
            rw rwVar = this.f160627d;
            Intent intent = new Intent(rw.b(rwVar), (Class<?>) SnsWsFoldDetailUI.class);
            intent.putExtra("key_ws_group_id", wyVar2.f161602b);
            intent.putExtra("key_ws_detail_max_id", wyVar2.f161603c);
            intent.putExtra("key_ws_detail_min_id", wyVar2.f161604d);
            intent.putExtra("key_ws_detail_username", wyVar2.f161601a);
            ArrayList<String> arrayList2 = new ArrayList<>();
            List list = wyVar2.f161605e;
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList2.add(pw3.x0.s0(((Long) it.next()).longValue()));
            }
            intent.putStringArrayListExtra("key_ws_str_sns_id_list", arrayList2);
            Context contextB = rw.b(rwVar);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent);
            Collections.reverse(arrayList3);
            ie0.a.d(contextB, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$10", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contextB.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(contextB, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$10", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.l(list, wyVar2.f161602b, wyVar2.f161601a);
            l0Var.c0(wyVar2.f161602b, true);
        }
        String str4 = str;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$10", "android/view/View$OnClickListener", str4, "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs(str4, str2);
    }
}
