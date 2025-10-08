package com.tencent.mm.plugin.game.ui.chat_tab;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetGameTabEvent;
import com.tencent.mm.autogen.mmdata.rpt.GameLifeSessionStruct;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.oj;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class GameTabWidget2 extends LinearLayout {

    /* renamed from: p */
    public static final String f132746p;

    /* renamed from: d */
    public Activity f132747d;

    /* renamed from: e */
    public c1 f132748e;

    /* renamed from: f */
    public boolean f132749f;

    /* renamed from: g */
    public boolean f132750g;

    /* renamed from: h */
    public boolean f132751h;

    /* renamed from: i */
    public GameTabData2.TabItem f132752i;

    /* renamed from: m */
    public boolean f132753m;

    /* renamed from: n */
    public final List f132754n;

    /* renamed from: o */
    public final IListener f132755o;

    /* renamed from: com.tencent.mm.plugin.game.ui.chat_tab.GameTabWidget2$3 */
    public class AnonymousClass3 extends IListener<SetGameTabEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1046892393;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject(((SetGameTabEvent) iEvent).f52107g.f214780a);
                if (jSONObject.has("isShowTab")) {
                    int iOptInt = jSONObject.optInt("isShowTab", -1);
                    m2.j("MicroMsg.GameTabWidget2", "isShowTab:%d", Integer.valueOf(iOptInt));
                    ((rd5.t0) rd5.t0.f344539d).B(new t0(this, iOptInt));
                }
                if (jSONObject.has("isSwitchEnable")) {
                    int iOptInt2 = jSONObject.optInt("isSwitchEnable", -1);
                    m2.j("MicroMsg.GameTabWidget2", "isSwitchEnable:%d", Integer.valueOf(iOptInt2));
                    if (iOptInt2 == 0) {
                        GameTabWidget2.this.setTabSwitchEnable(false);
                    } else if (iOptInt2 == 1) {
                        GameTabWidget2.this.setTabSwitchEnable(true);
                    }
                }
                if (jSONObject.has("setRedDot")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("setRedDot");
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                        String strOptString = jSONObjectOptJSONObject.optString("tabKey");
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("redDotNum");
                        if (jSONObjectOptJSONObject.optBoolean("isShow")) {
                            c1 c1Var = GameTabWidget2.this.f132748e;
                            if (c1Var != null) {
                                c1Var.j(strOptString, iOptInt3, true);
                            }
                        } else {
                            c1 c1Var2 = GameTabWidget2.this.f132748e;
                            if (c1Var2 != null) {
                                c1Var2.j(strOptString, 0, false);
                            }
                        }
                    }
                }
                if (jSONObject.has("setTabConfigure")) {
                    GameTabWidget2.this.setGameTabStyle(jSONObject.optString("setTabConfigure"));
                }
            } catch (JSONException e16) {
                m2.e("MicroMsg.GameTabWidget2", e16.getMessage(), null);
            }
            return false;
        }
    }

    @ve0.a
    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            IPCString iPCString = (IPCString) obj;
            if (iPCString != null) {
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().o2(iPCString.f64406d);
            }
        }
    }

    @ve0.a
    /* loaded from: classes4.dex */
    public static class b implements com.tencent.mm.ipcinvoker.j {
        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            IPCString iPCString = (IPCString) obj;
            mu2.b.f307118d.a(iPCString != null ? iPCString.f64406d : "");
        }
    }

    @ve0.a
    /* loaded from: classes4.dex */
    public static class c implements com.tencent.mm.ipcinvoker.j {
        private c() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            mu2.b.f307118d.b();
        }
    }

    static {
        StringBuilder sb6 = new StringBuilder();
        String str = com.tencent.mm.plugin.game.commlib.util.m.f131014a;
        sb6.append(com.tencent.mm.plugin.game.commlib.util.m.f131014a + "PERMANENT/");
        sb6.append("tabnav/");
        f132746p = sb6.toString();
    }

    public GameTabWidget2(Context context) {
        super(context);
        this.f132749f = true;
        this.f132750g = false;
        this.f132751h = true;
        this.f132753m = false;
        this.f132754n = new ArrayList();
        this.f132755o = new AnonymousClass3(com.tencent.mm.app.b0.f50648d);
        c(context);
    }

    public static void a(GameTabWidget2 gameTabWidget2) {
        gameTabWidget2.removeAllViews();
        ArrayList arrayList = (ArrayList) gameTabWidget2.f132754n;
        arrayList.clear();
        int count = gameTabWidget2.f132748e.getCount();
        if (count == 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(is4.a.B(gameTabWidget2.f132747d) / count, -1);
        for (int i16 = 0; i16 < count; i16++) {
            View view = gameTabWidget2.f132748e.getView(i16, null, gameTabWidget2);
            arrayList.add(view);
            view.setOnClickListener(new x0(gameTabWidget2));
            view.setLayoutParams(layoutParams);
            gameTabWidget2.addView(view);
        }
        m2.j("MicroMsg.GameTabWidget2", "bindLayout", null);
        c1 c1Var = gameTabWidget2.f132748e;
        c1Var.h(c1Var.f132815i, c1Var.f132816m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0408 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(android.app.Activity r27, com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2 r28, com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2.TabItem r29, vv2.e1 r30, java.util.HashMap r31, android.content.Intent r32, boolean r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.chat_tab.GameTabWidget2.d(android.app.Activity, com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2, com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2$TabItem, vv2.e1, java.util.HashMap, android.content.Intent, boolean):void");
    }

    private String getTopChatRoomName() {
        String stringExtra = this.f132747d.getIntent().getStringExtra("game_msg_top_chatroom_name");
        boolean z16 = x8.f182599a;
        return stringExtra == null ? "" : stringExtra;
    }

    private void setAdapter(c1 c1Var) {
        this.f132748e = c1Var;
        c1Var.registerDataSetObserver(new u0(this));
        c1Var.notifyDataSetChanged();
    }

    public void b(GameTabData2 gameTabData2, String str) throws JSONException {
        int i16;
        boolean z16;
        if (gameTabData2 == null) {
            return;
        }
        Iterator it = gameTabData2.f132712d.values().iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            GameTabData2.TabItem tabItem = (GameTabData2.TabItem) it.next();
            if (tabItem.f132727q == 1 && tabItem.E) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(getTopChatRoomName()), b.class, null);
        }
        c1 c1Var = new c1(this, getContext());
        setAdapter(c1Var);
        String stringExtra = this.f132747d.getIntent().getStringExtra("game_red_dot_tab_key");
        c1Var.f132811e = gameTabData2;
        c1Var.f132812f = str;
        c1Var.f132813g = stringExtra;
        c1Var.notifyDataSetChanged();
        int iZ = aw2.f.z(gameTabData2.f132714f);
        int iZ2 = aw2.f.z(gameTabData2.f132715g);
        if (oj.C()) {
            if (iZ2 != 0) {
                setBackgroundColor(iZ2);
            }
        } else if (iZ != 0) {
            setBackgroundColor(iZ);
        }
        if (this.f132747d.getIntent().getBooleanExtra("game_tab_exposure", true)) {
            this.f132747d.getIntent().putExtra("game_tab_exposure", false);
            String defaultTab = this.f132747d.getIntent().getStringExtra("game_tab_key");
            long intExtra = this.f132747d.getIntent().getIntExtra("game_report_from_scene", 0);
            kotlin.jvm.internal.o.g(defaultTab, "defaultTab");
            GameLifeSessionStruct gameLifeSessionStruct = new GameLifeSessionStruct();
            gameLifeSessionStruct.f55504d = 1L;
            gameLifeSessionStruct.f55505e = 101L;
            gameLifeSessionStruct.f55506f = 0L;
            gameLifeSessionStruct.f55507g = 1L;
            gameLifeSessionStruct.f55508h = intExtra;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("default_tab", defaultTab);
            gameLifeSessionStruct.p(URLEncoder.encode(jSONObject.toString()));
            gameLifeSessionStruct.k();
            Iterator it5 = gameTabData2.f132712d.entrySet().iterator();
            while (it5.hasNext()) {
                GameTabData2.TabItem tabItem2 = (GameTabData2.TabItem) ((Map.Entry) it5.next()).getValue();
                if (tabItem2 != null) {
                    i16++;
                    if (tabItem2.f132717d.equals(gameTabData2.b())) {
                        this.f132752i = tabItem2;
                        this.f132753m = true;
                    } else {
                        com.tencent.mm.game.report.e.f64196a.h(i16, 0, tabItem2.f132717d, 0, intExtra);
                    }
                }
            }
        }
    }

    public final void c(Context context) {
        this.f132747d = (Activity) context;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setBackgroundResource(R.color.sc);
        setOrientation(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(String str, String str2) {
        c1 c1Var = this.f132748e;
        if (c1Var != null) {
            c1Var.f132813g = str2;
            for (Map.Entry entry : ((HashMap) c1Var.f132814h).entrySet()) {
                String str3 = (String) entry.getKey();
                b1 b1Var = (b1) entry.getValue();
                GameTabData2.TabItem tabItem = (GameTabData2.TabItem) c1Var.f132811e.f132712d.get(str3);
                if (b1Var != null && tabItem != null) {
                    boolean z16 = x8.f182599a;
                    c1Var.k(b1Var, tabItem, (str == null ? "" : str).equalsIgnoreCase(str3), c1Var.f132813g);
                }
            }
        }
    }

    public void f(int i16, boolean z16) throws JSONException {
        if (this.f132753m && this.f132752i != null) {
            this.f132753m = false;
            int intExtra = this.f132747d.getIntent().getIntExtra("game_report_from_scene", 0);
            com.tencent.mm.game.report.d dVar = com.tencent.mm.game.report.e.f64196a;
            GameTabData2.TabItem tabItem = this.f132752i;
            dVar.h(tabItem.A, i16, tabItem.f132717d, 6, intExtra);
        }
        c1 c1Var = this.f132748e;
        if (c1Var != null) {
            c1Var.g(z16);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        GameTabData2.TabItem tabItem = this.f132752i;
        if (tabItem != null && tabItem.E) {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(getTopChatRoomName()), b.class, null);
        }
        this.f132755o.alive();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, null, c.class, null);
        this.f132755o.dead();
    }

    public void setChatMsgUnreadRedDot(boolean z16) {
        this.f132748e.g(z16);
    }

    public void setGameTabStyle(String str) throws JSONException {
        c1 c1Var;
        if (x8.K0(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("TabList");
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject != null && (c1Var = this.f132748e) != null) {
                    c1.a(c1Var, jSONObjectOptJSONObject);
                }
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.GameTabWidget2", e16.getMessage(), null);
        }
    }

    public void setPageChanging(boolean z16) {
        this.f132750g = z16;
    }

    public void setTabSwitchEnable(boolean z16) {
        this.f132749f = z16;
    }

    public GameTabWidget2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132749f = true;
        this.f132750g = false;
        this.f132751h = true;
        this.f132753m = false;
        this.f132754n = new ArrayList();
        this.f132755o = new AnonymousClass3(com.tencent.mm.app.b0.f50648d);
        c(context);
    }

    public GameTabWidget2(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f132749f = true;
        this.f132750g = false;
        this.f132751h = true;
        this.f132753m = false;
        this.f132754n = new ArrayList();
        this.f132755o = new AnonymousClass3(com.tencent.mm.app.b0.f50648d);
        c(context);
    }
}
