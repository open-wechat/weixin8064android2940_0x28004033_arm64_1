package com.tencent.mm.plugin.game.ui.chat_tab;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public long f132889d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameTabWidget2 f132890e;

    public x0(GameTabWidget2 gameTabWidget2) {
        this.f132890e = gameTabWidget2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String stringExtra;
        String str;
        Object tag;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/GameTabWidget2$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameTabData2.TabItem tabItem = (GameTabData2.TabItem) view.getTag();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            stringExtra = this.f132890e.f132747d.getIntent().getStringExtra("game_tab_key");
            str = tabItem.f132717d;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.GameTabWidget2", "selectTab err:%s", e16.getMessage());
        }
        if (str.equals(stringExtra)) {
            if (jCurrentTimeMillis - this.f132889d < 300) {
                ((zc.u0) com.tencent.mm.plugin.webview.luggage.u1.b().getLast()).f443451i.c(new v0(this));
            }
            this.f132889d = jCurrentTimeMillis;
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameTabWidget2$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = 0;
        m2.j("MicroMsg.GameTabWidget2", "currentTabKey:%s, nextTabKey:%s", stringExtra, tabItem.f132717d);
        GameTabWidget2 gameTabWidget2 = this.f132890e;
        if (gameTabWidget2.f132749f && !gameTabWidget2.f132750g) {
            int intExtra = gameTabWidget2.f132747d.getIntent().getIntExtra("game_tab_type", -1);
            long longExtra = this.f132890e.f132747d.getIntent().getLongExtra("turn_page_time", 0L);
            if (tabItem.f132727q != intExtra && System.currentTimeMillis() - longExtra < 500) {
                m2.j("MicroMsg.GameTabWidget2", "switch interval > %d", 500L);
                ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameTabWidget2$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (tabItem.f132727q != intExtra) {
                this.f132890e.f132751h = false;
                rd5.u0 u0Var = rd5.t0.f344539d;
                w0 w0Var = new w0(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(w0Var, 500L, false);
            }
            b1 b1Var = (b1) ((HashMap) this.f132890e.f132748e.f132814h).get(tabItem.f132717d);
            if (b1Var != null && (tag = b1Var.f132804d.getTag()) != null && (tag instanceof Integer)) {
                iIntValue = ((Integer) tag).intValue();
            }
            tabItem.B = iIntValue;
            Activity activity = this.f132890e.f132747d;
            GameTabWidget2.d(activity, null, tabItem, null, null, activity.getIntent(), false);
            if (x8.K0(this.f132890e.f132747d.getIntent().getStringExtra("game_red_dot_tab_key"))) {
                b1 b1Var2 = (b1) ((HashMap) this.f132890e.f132748e.f132814h).get(tabItem.f132717d);
                if (b1Var2 != null) {
                    b1Var2.f132803c.setVisibility(8);
                }
            }
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameTabWidget2$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("MicroMsg.GameTabWidget2", "tab switch disable", null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameTabWidget2$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
