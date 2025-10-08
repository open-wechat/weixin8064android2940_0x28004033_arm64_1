package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DeleteMsgEvent;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.AppPanel;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooterBottom;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoice2TxtLLM;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputSwipeUp;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.MMFlipper;
import com.tencent.mm.ui.chatting.ChatFooterCustom;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.view.MaxHeightScrollView;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import dl.ds;
import dl.es;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@ym.c(exportInterface = hx4.k0.class)
/* loaded from: classes7.dex */
public class n8 extends a implements hx4.k0, ht4.x0, ht4.o0 {
    public static ArrayList B;
    public static long C;
    public long A;

    /* renamed from: e */
    public ChatFooter f187816e;

    /* renamed from: f */
    public com.tencent.mm.ui.chatting.d4 f187817f;

    /* renamed from: g */
    public ChatFooterCustom f187818g;

    /* renamed from: i */
    public com.tencent.mm.ui.chatting.t6 f187820i;

    /* renamed from: m */
    public com.tencent.mm.ui.chatting.i6 f187821m;

    /* renamed from: n */
    public AnimationSet f187822n;

    /* renamed from: p */
    public int f187824p;

    /* renamed from: q */
    public int f187825q;

    /* renamed from: v */
    public final IListener f187830v;

    /* renamed from: w */
    public final IListener f187831w;

    /* renamed from: x */
    public final IListener f187832x;

    /* renamed from: y */
    public final com.tencent.mm.pluginsdk.ui.chat.p4 f187833y;

    /* renamed from: z */
    public boolean f187834z;

    /* renamed from: h */
    public int f187819h = 0;

    /* renamed from: o */
    public String f187823o = null;

    /* renamed from: r */
    public boolean f187826r = false;

    /* renamed from: s */
    public boolean f187827s = false;

    /* renamed from: t */
    public boolean f187828t = false;

    /* renamed from: u */
    public boolean f187829u = true;

    public n8() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f187830v = new IListener<RevokeNativeMsgEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.FootComponent$1
            public FootComponent$1(final androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 690552614;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChatFooter chatFooter;
                es esVar;
                RevokeNativeMsgEvent revokeNativeMsgEvent = (RevokeNativeMsgEvent) iEvent;
                if (!(revokeNativeMsgEvent instanceof RevokeNativeMsgEvent) || (chatFooter = this.f186916d.f187816e) == null || (esVar = revokeNativeMsgEvent.f52061g) == null) {
                    return false;
                }
                chatFooter.H0(true, esVar.f212741a, esVar.f212743c, R.string.gzd);
                return false;
            }
        };
        this.f187831w = new IListener<DeleteMsgEvent>(b0Var2) { // from class: com.tencent.mm.ui.chatting.component.FootComponent$2
            {
                this.__eventId = 1188678804;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                dl.z3 z3Var;
                DeleteMsgEvent deleteMsgEvent = (DeleteMsgEvent) iEvent;
                ChatFooter chatFooter = this.f186917d.f187816e;
                if (chatFooter == null || (z3Var = deleteMsgEvent.f51433g) == null) {
                    return false;
                }
                chatFooter.H0(false, z3Var.f214698a, z3Var.f214700c, R.string.gzj);
                return false;
            }
        };
        this.f187832x = new IListener<RevokeMsgEvent>(b0Var2) { // from class: com.tencent.mm.ui.chatting.component.FootComponent$3
            {
                this.__eventId = 675629679;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChatFooter chatFooter;
                ds dsVar;
                com.tencent.mm.storage.i8 i8Var;
                RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
                if (!(revokeMsgEvent instanceof RevokeMsgEvent) || (chatFooter = this.f186918d.f187816e) == null || (dsVar = revokeMsgEvent.f52060g) == null || (i8Var = dsVar.f212651c) == null) {
                    return false;
                }
                chatFooter.H0(false, dsVar.f212649a, i8Var.V0(), R.string.gzd);
                return false;
            }
        };
        this.f187833y = new x8(this);
        this.f187834z = false;
        this.A = 0L;
    }

    public static void o0() throws JSONException {
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config1, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config2, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config3, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config4, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config5, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config6, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config7, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config8, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config9, "", true));
        q0(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_app_panel_dynamic_config10, "", true));
    }

    public static void q0(String str) throws JSONException {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("wxapp");
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = new JSONObject(jSONArray.getString(i16));
                com.tencent.mm.pluginsdk.ui.chat.x xVar = new com.tencent.mm.pluginsdk.ui.chat.x();
                xVar.Z1 = jSONObject.optString("enter_id");
                xVar.f180301a2 = jSONObject.optInt("red_dot");
                xVar.f180302b2 = jSONObject.optInt("jump_type");
                xVar.f180303c2 = jSONObject.optString("wa_un");
                xVar.f180305e2 = jSONObject.optInt("wa_ver");
                xVar.f180306f2 = jSONObject.optString("wa_path");
                xVar.f180307g2 = jSONObject.optString("wa_dgmode");
                xVar.f180308h2 = jSONObject.optString("h5_url");
                xVar.f180313m2 = jSONObject.optString("icon_url");
                xVar.f180314n2 = jSONObject.optString("icon_url_dark");
                if (com.tencent.mm.sdk.platformtools.x8.K0(xVar.f180313m2)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.FootComponent", "unCertainEnter.iconUrl is null", null);
                } else {
                    xVar.f180317q2 = jSONObject.optLong("busi_type");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("desc");
                    if (jSONObjectOptJSONObject == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.FootComponent", "titleJson is null", null);
                    } else {
                        xVar.f180309i2.f180331a = jSONObjectOptJSONObject.optString("zh_cn");
                        if (com.tencent.mm.sdk.platformtools.x8.K0(xVar.f180309i2.f180331a)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.FootComponent", "unCertainEnter.simpleChWord.title is null", null);
                        } else {
                            xVar.f180311k2.f180331a = com.tencent.mm.sdk.platformtools.x8.K0(jSONObjectOptJSONObject.optString("zh_tw")) ? xVar.f180309i2.f180331a : jSONObjectOptJSONObject.optString("zh_tw");
                            xVar.f180310j2.f180331a = com.tencent.mm.sdk.platformtools.x8.K0(jSONObjectOptJSONObject.optString("zh_hk")) ? xVar.f180309i2.f180331a : jSONObjectOptJSONObject.optString("zh_hk");
                            xVar.f180312l2.f180331a = com.tencent.mm.sdk.platformtools.x8.K0(jSONObjectOptJSONObject.optString("en")) ? xVar.f180309i2.f180331a : jSONObjectOptJSONObject.optString("en");
                            if (jSONObjectOptJSONObject2 != null) {
                                xVar.f180309i2.f180332b = jSONObjectOptJSONObject2.optString("zh_cn");
                                xVar.f180311k2.f180332b = com.tencent.mm.sdk.platformtools.x8.K0(jSONObjectOptJSONObject2.optString("zh_tw")) ? xVar.f180309i2.f180332b : jSONObjectOptJSONObject2.optString("zh_tw");
                                xVar.f180310j2.f180332b = com.tencent.mm.sdk.platformtools.x8.K0(jSONObjectOptJSONObject2.optString("zh_hk")) ? xVar.f180309i2.f180332b : jSONObjectOptJSONObject2.optString("zh_hk");
                                xVar.f180312l2.f180332b = com.tencent.mm.sdk.platformtools.x8.K0(jSONObjectOptJSONObject2.optString("en")) ? xVar.f180309i2.f180332b : jSONObjectOptJSONObject2.optString("en");
                            }
                            B.add(xVar);
                        }
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.FootComponent", "handleAppPanelUnCertainEnterConfig() Exception:%s", e16.getMessage());
        }
    }

    public void A0() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "triggerFooter, originChatFooterVisibility:%s", Integer.valueOf(this.f187824p));
        if (this.f187816e == null) {
            ChatFooter chatFooter = (ChatFooter) this.f186947d.c(R.id.k52);
            this.f187816e = chatFooter;
            chatFooter.u(new y8(this));
            hx4.j0 j0Var = (hx4.j0) this.f186947d.f315255c.a(hx4.j0.class);
            ChatFooter chatFooter2 = this.f187816e;
            m8 m8Var = (m8) j0Var;
            m8Var.f187772f = chatFooter2;
            if (chatFooter2 != null) {
                chatFooter2.setOnFooterPanelSwitchListener(m8Var);
            }
            u0();
            v0();
            w0();
        }
        boolean z16 = ((e5) ((hx4.x) this.f186947d.f315255c.a(hx4.x.class))).f187307g;
        boolean z17 = ((qf) ((hx4.g1) this.f186947d.f315255c.a(hx4.g1.class))).f188012e;
        if (z16 || z17 || com.tencent.mm.ui.widget.snackbar.j.f199065a) {
            if (!this.f187826r) {
                this.f187824p = this.f187816e.getVisibility();
            }
            this.f187816e.f0(true);
            ChatFooterCustom chatFooterCustom = this.f187818g;
            if (chatFooterCustom == null) {
                this.f187825q = -1;
            } else if (!this.f187826r) {
                this.f187825q = chatFooterCustom.getVisibility();
            }
            n0();
            this.f187826r = true;
            return;
        }
        this.f187826r = false;
        int i16 = this.f187824p;
        if (i16 == 8 && this.f187825q == 8) {
            n0();
        } else if (i16 == 0) {
            D0();
        } else {
            C0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B0() throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            nx4.c r0 = r7.f186947d
            java.lang.String r0 = r0.v()
            boolean r1 = com.tencent.mm.storage.d3.Y3(r0)
            r2 = 2
            r3 = 0
            if (r1 != 0) goto L82
            boolean r1 = com.tencent.mm.storage.d3.w4(r0)
            if (r1 == 0) goto L15
            goto L82
        L15:
            boolean r0 = com.tencent.mm.storage.d3.y4(r0)
            if (r0 == 0) goto L1d
            r0 = r2
            goto L83
        L1d:
            nx4.c r0 = r7.f186947d
            com.tencent.mm.ui.chatting.BaseChattingUIFragment r0 = r0.f315264l
            java.lang.String r1 = "Chat_Mode"
            int r0 = r0.getIntExtra(r1, r3)
            int r1 = r7.f187819h
            if (r1 == 0) goto L2c
            r0 = r1
        L2c:
            java.lang.Class<eo4.e> r1 = eo4.e.class
            wg0.a r4 = rg0.j1.s(r1)
            eo4.e r4 = (eo4.e) r4
            com.tencent.mm.plugin.zero.a r4 = (com.tencent.mm.plugin.zero.a) r4
            ho.j r4 = r4.b()
            java.lang.String r5 = "DefaultMsgType"
            java.lang.String r4 = r4.d(r5)
            int r6 = r7.f187819h
            if (r6 != 0) goto L5a
            if (r4 == 0) goto L5a
            wg0.a r0 = rg0.j1.s(r1)
            eo4.e r0 = (eo4.e) r0
            com.tencent.mm.plugin.zero.a r0 = (com.tencent.mm.plugin.zero.a) r0
            ho.j r0 = r0.b()
            java.lang.String r0 = r0.d(r5)
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r0, r3)
        L5a:
            if (r0 != 0) goto L80
            nx4.c r1 = r7.f186947d
            com.tencent.mm.storage.d3 r1 = r1.s()
            boolean r1 = r1.u2()
            if (r1 == 0) goto L80
            nt0.e r0 = nt0.n8.b()
            com.tencent.mm.storage.r2 r0 = r0.q()
            r1 = 18
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.l(r1, r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L80:
            if (r0 != 0) goto L83
        L82:
            r0 = 1
        L83:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r4 = "MicroMsg.ChattingUI.FootComponent"
            java.lang.String r5 = "updateChatMode:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r1)
            if (r0 != r2) goto L9b
            com.tencent.mm.pluginsdk.ui.chat.ChatFooter r1 = r7.f187816e
            r1.L0(r0, r3)
            goto La0
        L9b:
            com.tencent.mm.pluginsdk.ui.chat.ChatFooter r1 = r7.f187816e
            r1.L0(r0, r3)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.n8.B0():void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        r0();
        ChatFooter chatFooter = this.f187816e;
        com.tencent.mm.pluginsdk.ui.chat.j4 j4Var = chatFooter.D2;
        if (j4Var == null || j4Var.a() == null || !chatFooter.D2.a().f315257e.J()) {
            return;
        }
        View view = new View(chatFooter.D2.a().g());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(18, R.id.bl8);
        layoutParams.addRule(19, R.id.bl8);
        layoutParams.addRule(5, R.id.bl8);
        layoutParams.addRule(8, R.id.bl8);
        chatFooter.f179747r.addView(view, layoutParams);
        view.setOnClickListener(new com.tencent.mm.pluginsdk.ui.chat.o1(chatFooter));
    }

    public void C0() throws Resources.NotFoundException {
        this.f186947d.w();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "visibleCustomFooter customFooter is %s", this.f187818g);
        ChatFooterCustom chatFooterCustom = this.f187818g;
        if (chatFooterCustom == null) {
            return;
        }
        chatFooterCustom.setVisibility(0);
        ChatFooter chatFooter = this.f187816e;
        if (chatFooter != null) {
            chatFooter.f0(false);
            this.f187816e.setVisibility(8);
        }
        this.f187829u = false;
    }

    public void D0() {
        ChatFooter chatFooter = this.f187816e;
        if (chatFooter == null) {
            return;
        }
        chatFooter.setVisibility(0);
        ChatFooterCustom chatFooterCustom = this.f187818g;
        if (chatFooterCustom != null) {
            chatFooterCustom.setVisibility(8);
        }
        this.f187829u = true;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ChatFooter chatFooter;
        com.tencent.mm.pluginsdk.ui.chat.r7 r7Var;
        com.tencent.mm.ui.chatting.l2 l2Var;
        super.F();
        ChatFooter chatFooter2 = this.f187816e;
        if (chatFooter2 != null) {
            chatFooter2.setFooterEventListener(null);
            com.tencent.mm.ui.chatting.d4 d4Var = this.f187817f;
            d4Var.getClass();
            String strL = com.tencent.mm.app.x.l();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "getCurrentActivity: %s", strL);
            if (strL == null || !strL.contains("MMRecordUI")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "clear video generate callback", null);
                gi3.e.f247261c.f247262a = null;
            }
            if (d4Var.f188438b.d() != null) {
                ((com.tencent.mm.modelbase.g1) d4Var.f188438b.b()).h(null);
                ((com.tencent.mm.modelbase.g1) d4Var.f188438b.b()).b(null);
            }
            this.f187817f = null;
            this.f187816e.setSmileyPanelCallback(null);
            this.f187816e.setSmileyPanelCallback2(null);
        }
        ChatFooterCustom chatFooterCustom = this.f187818g;
        if (chatFooterCustom != null) {
            chatFooterCustom.A.clear();
            ChatFooterCustom.GetLocationListener getLocationListener = chatFooterCustom.f186554u;
            if (getLocationListener != null) {
                getLocationListener.dead();
            }
            ChatFooterCustom.GetScanCodeListener getScanCodeListener = chatFooterCustom.f186555v;
            if (getScanCodeListener != null) {
                getScanCodeListener.dead();
            }
            chatFooterCustom.o();
            chatFooterCustom.f186557x = false;
            this.f187818g = null;
        }
        y0();
        ChatFooterCustom chatFooterCustom2 = this.f187818g;
        if (chatFooterCustom2 != null && (l2Var = chatFooterCustom2.f186544h) != null) {
            l2Var.a();
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).fa();
        ChatFooter chatFooter3 = this.f187816e;
        if (chatFooter3 != null && (r7Var = chatFooter3.N) != null) {
            com.tencent.mm.pluginsdk.ui.chat.c9 c9Var = (com.tencent.mm.pluginsdk.ui.chat.c9) r7Var;
            c9Var.f179938j = false;
            c9Var.d();
        }
        if (this.f186947d.f315264l.isCurrentActivity && (chatFooter = this.f187816e) != null) {
            chatFooter.D();
        }
        rg0.j1.i();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
        ((lx0.l) bv4.n0.c(lx0.l.class)).ya().remove(this);
        this.f187832x.dead();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        View viewFindViewById;
        ChatFooterPanel chatFooterPanel = this.f187816e.getChatFooterPanel();
        if (chatFooterPanel != null) {
            chatFooterPanel.k();
        }
        if (this.f187821m == null || !com.tencent.mm.storage.d3.i4(this.f186947d.v())) {
            return;
        }
        com.tencent.mm.ui.chatting.i6 i6Var = this.f187821m;
        i6Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQAssistantFooterHandler", "resetFooter", null);
        ChatFooterCustom chatFooterCustom = i6Var.f189607a;
        if (chatFooterCustom != null && (viewFindViewById = chatFooterCustom.findViewById(R.id.tj4)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingQQAssistantFooterHandler", "resetFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/ChattingQQAssistantFooterHandler", "resetFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQAssistantFooterHandler", "remove QQ logo", null);
        }
        this.f187821m = null;
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) throws Throwable {
        ChatFooterCustom chatFooterCustom;
        if (1111 == i16 && -1 == i17) {
            this.f187816e.V0();
        }
        if (i17 != -1) {
            if (i16 == 200 || i16 == 201 || i16 == 203) {
                this.f187816e.clearFocus();
                return;
            }
            return;
        }
        if (i16 != 217 && (chatFooterCustom = this.f187818g) != null) {
            chatFooterCustom.f(i16, intent);
        }
        if (i16 != 202) {
            return;
        }
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.FootComponent", "CONTEXT_MENU_WECHAT_GALLERY_IMAGE intent == null", null);
            return;
        }
        int intExtra = intent.getIntExtra("Chat_Mode", 1);
        ChatFooter chatFooter = this.f187816e;
        if (chatFooter != null) {
            chatFooter.setMode(intExtra);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f187827s = this.f186947d.f315264l.getBooleanExtra("show_footer_for_search_chat_result", false).booleanValue();
        this.f187828t = this.f186947d.f315264l.getBooleanExtra("enter_room_from_uri_jump", false).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x011c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x011d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0050  */
    @Override // ym.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a0(int r7, android.view.KeyEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.n8.a0(int, android.view.KeyEvent):boolean");
    }

    @Override // ym.d
    public void e0(int i16, String[] strArr, int[] iArr) throws Resources.NotFoundException {
        if (iArr == null || iArr.length < 1) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(iArr == null ? -1 : iArr.length);
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = strArr;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr[3] = new com.tencent.mm.sdk.platformtools.c4();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.FootComponent", "summerper onRequestPermissionsResult, grantResults length is:%d requestCode:%d, permissions:%s, stack:%s", objArr);
        }
        int i17 = R.string.hhn;
        if (i16 == 25) {
            if (iArr[0] != 0) {
                if ("android.permission.CAMERA".equals(strArr[0])) {
                    i17 = R.string.hh8;
                }
                if (iArr[0] == 0) {
                    return;
                }
                tw4.e1.B(this.f186947d.g(), this.f186947d.q().getString(i17), this.f186947d.q().getString(R.string.hht), this.f186947d.q().getString(R.string.g6z), this.f186947d.q().getString(R.string.aq7), false, new q8(this), new r8(this));
                return;
            }
            com.tencent.mm.ui.chatting.d4 d4Var = this.f187817f;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doFooterLiveRequest,footerEventImpl[%s], stack[%s]", d4Var, new com.tencent.mm.sdk.platformtools.c4());
            com.tencent.mm.ui.chatting.d4 d4Var2 = this.f187817f;
            if (d4Var2 != null) {
                ((com.tencent.mm.ui.chatting.p4) d4Var2.f188457u).j(0, 0L);
                return;
            }
            return;
        }
        if (i16 == 145) {
            if (iArr[0] != 0) {
                tw4.e1.B(this.f186947d.g(), this.f186947d.q().getString(R.string.hhp), this.f186947d.q().getString(R.string.hht), this.f186947d.q().getString(R.string.g6z), this.f186947d.q().getString(R.string.fic), false, new w8(this), null);
                return;
            }
            com.tencent.mm.ui.chatting.d4 d4Var3 = this.f187817f;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "doSendFileRequest, footerEventImpl[%s], stack[%s].", d4Var3, new com.tencent.mm.sdk.platformtools.c4());
            com.tencent.mm.ui.chatting.d4 d4Var4 = this.f187817f;
            if (d4Var4 != null) {
                d4Var4.z();
                return;
            }
            return;
        }
        int i18 = R.string.gv_;
        switch (i16) {
            case 18:
                if (iArr[0] != 0) {
                    if ("android.permission.CAMERA".equals(strArr[0])) {
                        i17 = R.string.hh8;
                    }
                    if (iArr[0] != 0) {
                        tw4.e1.B(this.f186947d.g(), this.f186947d.q().getString(i17), this.f186947d.q().getString(R.string.hht), this.f186947d.q().getString(R.string.g6z), this.f186947d.q().getString(R.string.aq7), false, new s8(this), new t8(this));
                        break;
                    }
                } else {
                    com.tencent.mm.ui.chatting.d4 d4Var5 = this.f187817f;
                    boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doFooterSightRequest,footerEventImpl[%s], stack[%s]", d4Var5, new com.tencent.mm.sdk.platformtools.c4());
                    com.tencent.mm.ui.chatting.d4 d4Var6 = this.f187817f;
                    if (d4Var6 != null) {
                        d4Var6.A(this.f187816e.f179696h.A.f179849s.f180351a ? 0 : 2);
                        break;
                    }
                }
                break;
            case 19:
            case 21:
            case 22:
                if (iArr[0] != 0) {
                    if ("android.permission.CAMERA".equals(strArr[0])) {
                        i17 = R.string.hh8;
                    }
                    if ("android.permission.CAMERA".equals(strArr[0])) {
                        i18 = R.string.aq2;
                    }
                    tw4.e1.B(this.f186947d.g(), this.f186947d.q().getString(i17), this.f186947d.q().getString(i18), this.f186947d.q().getString(R.string.kct), this.f186947d.q().getString(R.string.vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.chatting.component.n8$$a
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i19) {
                            n8 n8Var = this.f187835d;
                            n8Var.getClass();
                            dialogInterface.dismiss();
                            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                            Activity activityG = n8Var.f186947d.g();
                            ((g70.f) jVar).getClass();
                            pp4.u.g(activityG);
                        }
                    }, new n8$$b());
                    break;
                } else if (i16 != 19) {
                    if (i16 != 21) {
                        com.tencent.mm.ui.chatting.d4 d4Var7 = this.f187817f;
                        boolean z26 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doOnEnterMultiTalk,footerEventImpl[%s], stack[%s]", d4Var7, new com.tencent.mm.sdk.platformtools.c4());
                        com.tencent.mm.ui.chatting.d4 d4Var8 = this.f187817f;
                        if (d4Var8 != null) {
                            d4Var8.w();
                            break;
                        }
                    } else {
                        com.tencent.mm.ui.chatting.d4 d4Var9 = this.f187817f;
                        boolean z27 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doOnVoipRequest,footerEventImpl[%s], stack[%s]", d4Var9, new com.tencent.mm.sdk.platformtools.c4());
                        com.tencent.mm.ui.chatting.d4 d4Var10 = this.f187817f;
                        if (d4Var10 != null) {
                            d4Var10.y();
                            break;
                        }
                    }
                } else {
                    com.tencent.mm.ui.chatting.d4 d4Var11 = this.f187817f;
                    boolean z28 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doVoipMenuVideoSelected,footerEventImpl[%s], stack[%s]", d4Var11, new com.tencent.mm.sdk.platformtools.c4());
                    com.tencent.mm.ui.chatting.d4 d4Var12 = this.f187817f;
                    if (d4Var12 != null) {
                        d4Var12.C();
                        break;
                    }
                }
                break;
            case 20:
                if (iArr[0] != 0) {
                    tw4.e1.B(this.f186947d.g(), this.f186947d.q().getString(R.string.hh8), this.f186947d.q().getString(R.string.hht), this.f186947d.q().getString(R.string.g6z), this.f186947d.q().getString(R.string.aq7), false, new u8(this), null);
                    break;
                } else {
                    com.tencent.mm.ui.chatting.d4 d4Var13 = this.f187817f;
                    boolean z29 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doImageSelectTakePhotoRequest,footerEventImpl[%s], stack[%s]", d4Var13, new com.tencent.mm.sdk.platformtools.c4());
                    com.tencent.mm.ui.chatting.d4 d4Var14 = this.f187817f;
                    if (d4Var14 != null) {
                        d4Var14.v();
                        break;
                    }
                }
                break;
            default:
                switch (i16) {
                    case 81:
                        if (iArr[0] != 0) {
                            tw4.e1.B(this.f186947d.g(), this.f186947d.q().getString(R.string.hhm), this.f186947d.q().getString(R.string.hht), this.f186947d.q().getString(R.string.g6z), this.f186947d.q().getString(R.string.aq7), false, new v8(this), null);
                            break;
                        } else {
                            com.tencent.mm.ui.chatting.d4 d4Var15 = this.f187817f;
                            boolean z36 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doTalkRoomRequest,footerEventImpl[%s], stack[%s]", d4Var15, new com.tencent.mm.sdk.platformtools.c4());
                            com.tencent.mm.ui.chatting.d4 d4Var16 = this.f187817f;
                            if (d4Var16 != null) {
                                ((wi) ((hx4.x1) d4Var16.f188446j.f315255c.a(hx4.x1.class))).k0(false);
                                d4Var16.f188437a.setBottomPanelVisibility(8);
                                break;
                            }
                        }
                        break;
                    case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                    case 83:
                        if (iArr[0] != 0) {
                            tw4.e1.B(this.f186947d.g(), this.f186947d.q().getString(R.string.hhn), this.f186947d.q().getString(R.string.gv_), this.f186947d.q().getString(R.string.kct), this.f186947d.q().getString(R.string.vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.chatting.component.n8$$c
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i19) {
                                    n8 n8Var = this.f187836d;
                                    n8Var.getClass();
                                    dialogInterface.dismiss();
                                    h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                                    Activity activityG = n8Var.f186947d.g();
                                    ((g70.f) jVar).getClass();
                                    pp4.u.g(activityG);
                                }
                            }, new n8$$d());
                            break;
                        } else if (i16 != 82) {
                            com.tencent.mm.ui.chatting.d4 d4Var17 = this.f187817f;
                            boolean z37 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doOnVoipAudioRequest,footerEventImpl[%s], stack[%s]", d4Var17, new com.tencent.mm.sdk.platformtools.c4());
                            com.tencent.mm.ui.chatting.d4 d4Var18 = this.f187817f;
                            if (d4Var18 != null) {
                                d4Var18.x();
                                break;
                            }
                        } else {
                            com.tencent.mm.ui.chatting.d4 d4Var19 = this.f187817f;
                            boolean z38 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "summerper doVoipMenuAudioSelected,footerEventImpl[%s], stack[%s]", d4Var19, new com.tencent.mm.sdk.platformtools.c4());
                            com.tencent.mm.ui.chatting.d4 d4Var20 = this.f187817f;
                            if (d4Var20 != null) {
                                d4Var20.B();
                                break;
                            }
                        }
                        break;
                }
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) throws JSONException, Resources.NotFoundException {
        if (obj != null) {
            obj.equals("");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "onNotifyChange obj %s talker %s", obj, this.f186947d.v());
        if (obj.equals(this.f186947d.v())) {
            s0(this.f186947d.v());
            B0();
        }
    }

    public final void i0() {
        ChatFooter chatFooter = this.f187816e;
        if (chatFooter != null) {
            if (chatFooter.f179769u4 != null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "addTextChangedListener", null);
            ChatFooter chatFooter2 = this.f187816e;
            f9 f9Var = new f9(this, null);
            chatFooter2.getClass();
            com.tencent.mm.pluginsdk.ui.chat.r4 r4Var = new com.tencent.mm.pluginsdk.ui.chat.r4(chatFooter2, f9Var);
            chatFooter2.f179769u4 = r4Var;
            chatFooter2.f179719m.addTextChangedListener(r4Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:396:0x0371, code lost:
    
        if (r25.f187828t != false) goto L402;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j0(com.tencent.mm.storage.d3 r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1832
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.n8.j0(com.tencent.mm.storage.d3):boolean");
    }

    public boolean k0(com.tencent.mm.storage.i8 i8Var, wn4.e eVar) throws Resources.NotFoundException {
        if (this.f187816e == null) {
            return true;
        }
        lw.f0 f0Var = (lw.f0) bv4.n0.c(lw.f0.class);
        ((l73.q) f0Var).ga(lw.k0.f301136o, lw.m0.f301148f, i8Var, eVar, this.f186947d.v());
        this.f187816e.C(i8Var, eVar);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l0(int r17, com.tencent.mm.storage.i8 r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.n8.l0(int, com.tencent.mm.storage.i8):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:373:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x08c0  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x0987  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x0adb  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0aff  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:687:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v189 */
    /* JADX WARN: Type inference failed for: r1v190 */
    /* JADX WARN: Type inference failed for: r1v192 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v349 */
    /* JADX WARN: Type inference failed for: r1v350 */
    /* JADX WARN: Type inference failed for: r1v371 */
    /* JADX WARN: Type inference failed for: r1v381 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m0(java.lang.String r20, com.tencent.mm.storage.d3 r21) {
        /*
            Method dump skipped, instructions count: 2869
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.n8.m0(java.lang.String, com.tencent.mm.storage.d3):void");
    }

    public void n0() throws Resources.NotFoundException {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "[goneFooter] %s", new com.tencent.mm.sdk.platformtools.c4());
        ChatFooter chatFooter = this.f187816e;
        if (chatFooter != null) {
            chatFooter.f0(false);
            this.f187816e.setVisibility(8);
        }
        ChatFooterCustom chatFooterCustom = this.f187818g;
        if (chatFooterCustom != null) {
            chatFooterCustom.setVisibility(8);
        }
        this.f187816e.w0(false);
        this.f186947d.w();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) throws JSONException, Resources.NotFoundException {
        if (str != null) {
            str.equals("");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "onNotifyChange event %s talker %s", str, this.f186947d.v());
        if (com.tencent.mm.storage.d3.h4(this.f186947d.v()) || com.tencent.mm.storage.d3.g4(this.f186947d.v())) {
            s0(this.f186947d.v());
            B0();
        }
    }

    public final void p0(String str, com.tencent.mm.storage.d3 d3Var, ArrayList arrayList) throws JSONException {
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = Long.valueOf(d3Var == null ? 0L : d3Var.E1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "ChatroomBusinessType user %s %s", objArr);
        if (this.f186947d.A() && d3Var != null && d3Var.E1 != 0) {
            if (B == null) {
                B = new ArrayList();
                o0();
                C = nt0.kc.a();
            } else {
                long jA = nt0.kc.a();
                if (jA - C > ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_app_panel_dynamic_update_time, 1800)) {
                    C = jA;
                    B.clear();
                    o0();
                }
            }
            ArrayList arrayList2 = B;
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    com.tencent.mm.pluginsdk.ui.chat.x xVar = (com.tencent.mm.pluginsdk.ui.chat.x) it.next();
                    if ((xVar.f180317q2 & d3Var.E1) != 0) {
                        xVar.f180318r2 = d3Var.h1();
                        arrayList.add(xVar);
                    }
                }
            }
        }
        this.f187816e.setAppPanelUnCertainEnterArrayList(arrayList);
    }

    public void r0() {
        if (j0(this.f186947d.s())) {
            ((h7) ((hx4.u1) this.f186947d.f315255c.a(hx4.u1.class))).i0();
        }
    }

    public final void s0(String str) throws JSONException {
        com.tencent.mm.storage.e2 e2VarG0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "initFooterPanelMenu %s", str);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            try {
                this.f187816e.b1(true);
                m0(str, d3VarN);
            } finally {
                this.f187816e.b1(false);
            }
        } else {
            m0(str, d3VarN);
        }
        ArrayList arrayList = new ArrayList();
        p0(str, d3VarN, arrayList);
        d9 d9Var = new d9(this, str, d3VarN);
        if (arrayList.size() == 0 && d3VarN != null && d3VarN.E1 == 0) {
            if (com.tencent.mm.storage.d3.E4(this.f186947d.v())) {
                com.tencent.mm.storage.e2 e2VarG02 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f186947d.v());
                if (e2VarG02 == null || (e2VarG02.field_chatroomStatus & 32768) == 0) {
                    return;
                }
                long j16 = e2VarG02.field_chatroomfamilystatusmodifytime;
                if (j16 == 0 || j16 - nt0.kc.c() >= 86400000) {
                    e2VarG02.field_chatroomfamilystatusmodifytime = nt0.kc.c();
                    ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().update(e2VarG02, new String[0]);
                    rg0.j1.e().j(new p8(this, this.f186947d.v(), d9Var));
                    return;
                }
                return;
            }
            if (!com.tencent.mm.storage.d3.h4(this.f186947d.v()) || (e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f186947d.v())) == null || (e2VarG0.L0().f305923f & 4) == 0) {
                return;
            }
            long j17 = e2VarG0.field_chatroomfamilystatusmodifytime;
            if (j17 == 0 || j17 - nt0.kc.c() >= 86400000) {
                e2VarG0.field_chatroomfamilystatusmodifytime = nt0.kc.c();
                ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().update(e2VarG0, new String[0]);
                rg0.j1.e().j(new p8(this, this.f186947d.v(), d9Var));
            }
        }
    }

    public final void u0() {
        if (this.f187816e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.FootComponent", "initTodoView footer == null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "initTodoView()", null);
        ((u9) ((hx4.o0) this.f186947d.f315255c.a(hx4.o0.class))).f188185p = this.f187816e.getIOnToDoBarCallback();
        this.f187816e.setIOnTodoViewCallback(new e9(this));
    }

    public final void v0() {
        if (this.f187816e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.FootComponent", "initToolbarView, footer is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "initToolbarView()", null);
        final ChatFooter chatFooter = this.f187816e;
        if (chatFooter.f179737p2 != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatFooter", "initToolbar, toolbarVisibilityListener has already been initialized.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "initToolbar", null);
        chatFooter.f179737p2 = new hx4.t() { // from class: com.tencent.mm.pluginsdk.ui.chat.ChatFooter$$e
            @Override // hx4.t
            public final void a(boolean z16) {
                View view = chatFooter.f179753s;
                if (view == null) {
                    return;
                }
                if (z16) {
                    view.setBackgroundResource(R.drawable.c80);
                } else {
                    view.setBackgroundResource(R.drawable.c7z);
                }
            }
        };
        hx4.u uVar = (hx4.u) chatFooter.D2.a().f315255c.a(hx4.u.class);
        hx4.t tVar = chatFooter.f179737p2;
        l3 l3Var = (l3) uVar;
        if (tVar == null) {
            l3Var.getClass();
            return;
        }
        if (l3Var.f187705h == null) {
            l3Var.f187705h = new HashSet();
        }
        ((HashSet) l3Var.f187705h).add(tVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02a2  */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.n8.w():void");
    }

    public final void w0() {
        if (this.f187816e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.FootComponent", "initTranslateView footer == null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "initTranslateView()", null);
        hx4.c2 c2Var = (hx4.c2) this.f186947d.f315255c.a(hx4.c2.class);
        hx4.b2 callback = this.f187816e.getIOnTranslateResCallback();
        kk kkVar = (kk) c2Var;
        kkVar.getClass();
        kotlin.jvm.internal.o.g(callback, "callback");
        kkVar.f187674e = callback;
        this.f187816e.setIOnTranslateViewController(new o8(this));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() throws Resources.NotFoundException {
        ChatFooter chatFooter = this.f187816e;
        if (chatFooter != null) {
            com.tencent.mm.pluginsdk.ui.chat.r4 r4Var = chatFooter.f179769u4;
            if (r4Var != null) {
                chatFooter.f179719m.removeTextChangedListener(r4Var);
                chatFooter.f179769u4 = null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "removeTextChangeListener", null);
            this.f187816e.u0();
            this.f187831w.dead();
            this.f187830v.dead();
            if (!rg0.j1.a()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.FootComponent", "account not ready", null);
                return;
            }
            nt0.n8.b().q().w(18, Integer.valueOf(this.f187816e.getMode()));
            this.f187816e.getMode();
            if (this.f187819h != this.f187816e.getMode()) {
                this.f187819h = this.f187816e.getMode();
                com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(this.f186947d.v());
                if (p3VarP != null && this.f186947d.v().equals(p3VarP.l1())) {
                    p3VarP.r1(this.f187819h);
                    ((com.tencent.mm.storage.q3) nt0.n8.b().s()).Y(p3VarP, this.f186947d.v());
                }
            }
            this.f187816e.E0(com.tencent.mm.pluginsdk.ui.chat.q4.Pause);
            ChatFooterCustom chatFooterCustom = this.f187818g;
            if (chatFooterCustom != null) {
                chatFooterCustom.o();
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() throws JSONException, Resources.NotFoundException {
        View childAt;
        this.f187834z = false;
        this.A = 0L;
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(this.f186947d.v());
        if (p3VarP != null) {
            this.f187819h = p3VarP.E0();
        }
        String strV = this.f186947d.v();
        if (this.f187816e == null) {
            ChatFooter chatFooter = (ChatFooter) this.f186947d.c(R.id.k52);
            this.f187816e = chatFooter;
            chatFooter.u(new z8(this));
            hx4.j0 j0Var = (hx4.j0) this.f186947d.f315255c.a(hx4.j0.class);
            ChatFooter chatFooter2 = this.f187816e;
            m8 m8Var = (m8) j0Var;
            m8Var.f187772f = chatFooter2;
            if (chatFooter2 != null) {
                chatFooter2.setOnFooterPanelSwitchListener(m8Var);
            }
            u0();
            v0();
            w0();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "resetFooter customFooter is %s", this.f187818g);
        ChatFooterCustom chatFooterCustom = this.f187818g;
        if (chatFooterCustom != null) {
            chatFooterCustom.A.clear();
            ChatFooterCustom.GetLocationListener getLocationListener = chatFooterCustom.f186554u;
            if (getLocationListener != null) {
                getLocationListener.dead();
            }
            ChatFooterCustom.GetScanCodeListener getScanCodeListener = chatFooterCustom.f186555v;
            if (getScanCodeListener != null) {
                getScanCodeListener.dead();
            }
            chatFooterCustom.o();
            chatFooterCustom.f186557x = false;
            ChatFooterCustom chatFooterCustom2 = this.f187818g;
            if (chatFooterCustom2.f186540d == null) {
                chatFooterCustom2.f186540d = (LinearLayout) chatFooterCustom2.findViewById(R.id.bll);
            }
            LinearLayout linearLayout = chatFooterCustom2.f186540d;
            if (linearLayout != null && linearLayout.getChildCount() > 0 && (childAt = chatFooterCustom2.f186540d.getChildAt(0)) != null) {
                childAt.setBackgroundDrawable(childAt.getContext().getResources().getDrawable(R.drawable.q2));
                View viewFindViewById = childAt.findViewById(R.id.bln);
                if (viewFindViewById instanceof TextView) {
                    TextView textView = (TextView) viewFindViewById;
                    textView.setTextColor(childAt.getContext().getResources().getColor(R.color.FG_0));
                    textView.setTextSize(0, childAt.getContext().getResources().getDimension(R.dimen.ia));
                }
            }
            this.f187818g.setOnFooterSwitchListener(null);
            this.f187818g.setOnProcessClickListener(null);
            this.f187816e.setOnFooterSwitchListener(null);
            com.tencent.mm.ui.chatting.l2 l2Var = this.f187818g.f186544h;
            if (l2Var != null) {
                l2Var.a();
            }
        }
        n0();
        WeImageButton weImageButton = this.f187816e.f179741q;
        if (weImageButton != null) {
            weImageButton.setVisibility(0);
        }
        boolean z16 = ((tg) ((hx4.l1) this.f186947d.f315255c.a(hx4.l1.class))).f188143f;
        boolean z17 = ((qf) ((hx4.g1) this.f186947d.f315255c.a(hx4.g1.class))).f188012e;
        if ((!this.f187827s && (z16 || z17)) || this.f186947d.F()) {
            n0();
        } else if (com.tencent.mm.storage.d3.k4(strV)) {
            n0();
            w3.d(this.f186947d.f315264l, R.id.k51);
            boolean z18 = this.f187818g == null;
            ChatFooterCustom chatFooterCustom3 = (ChatFooterCustom) this.f186947d.c(R.id.k53);
            this.f187818g = chatFooterCustom3;
            if (z18) {
                ViewGroup viewGroup = (ViewGroup) this.f186947d.c(R.id.bki);
                nx4.c cVar = this.f186947d;
                chatFooterCustom3.g(viewGroup, cVar.f315269q, cVar.k());
            }
            com.tencent.mm.ui.chatting.t6 t6Var = new com.tencent.mm.ui.chatting.t6(this.f187818g);
            this.f187820i = t6Var;
            boolean z19 = com.tencent.mm.sdk.platformtools.a0.f181947b == 1;
            ChatFooterCustom chatFooterCustom4 = t6Var.f190179c;
            View viewFindViewById2 = chatFooterCustom4.findViewById(R.id.blq);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t6Var.f190180d = (LinearLayout) chatFooterCustom4.findViewById(R.id.bll);
            View viewFindViewById3 = chatFooterCustom4.findViewById(R.id.blk);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t6Var.f190180d.setWeightSum(z19 ? 1.0f : 2.0f);
            FrameLayout frameLayout = (FrameLayout) t6Var.f190180d.getChildAt(0);
            t6Var.f190181e = frameLayout;
            frameLayout.setVisibility(0);
            t6Var.f190181e.setOnClickListener(t6Var.f190194r);
            ((TextView) t6Var.f190181e.findViewById(R.id.bln)).setText(R.string.azb);
            View viewFindViewById4 = t6Var.f190181e.findViewById(R.id.blm);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (z19) {
                for (int i16 = 1; i16 < 6; i16++) {
                    View childAt2 = t6Var.f190180d.getChildAt(i16);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(childAt2, arrayList4.toArray(), "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    childAt2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(childAt2, "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                FrameLayout frameLayout2 = (FrameLayout) t6Var.f190180d.getChildAt(1);
                t6Var.f190182f = frameLayout2;
                frameLayout2.setVisibility(0);
                t6Var.f190182f.setOnClickListener(t6Var.f190195s);
                t6Var.f190183g = (TextView) t6Var.f190182f.findViewById(R.id.bln);
                ImageView imageView = (ImageView) t6Var.f190182f.findViewById(R.id.blm);
                t6Var.f190184h = imageView;
                imageView.setVisibility(0);
                if (t6Var.f190185i == com.tencent.mm.ui.chatting.s6.INSTALLED) {
                    t6Var.f190184h.setImageResource(R.raw.promo_icon_qqmail);
                } else {
                    t6Var.f190184h.setImageResource(R.raw.promo_icon_qqmail_uninstall);
                }
                int iIntValue = ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_QQMAIL_UNREAD_COUNT_INT, -1)).intValue();
                t6Var.f190186j = iIntValue;
                if (iIntValue >= 0) {
                    t6Var.c();
                } else {
                    t6Var.f190183g.setText(R.string.azq);
                }
                for (int i17 = 2; i17 < 6; i17++) {
                    View childAt3 = t6Var.f190180d.getChildAt(i17);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(childAt3, arrayList5.toArray(), "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    childAt3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(childAt3, "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                String strB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a().b(1, "MailApp", "MailAppEnterMailAppUrlAndroid");
                t6Var.f190193q = strB;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
                    t6Var.f190193q = "qqmail://folderlist?app=weixin&action=list&uin=$uin$";
                }
                t6Var.f190193q = t6Var.f190193q.replace("$uin$", new rj.v(com.tencent.mm.sdk.platformtools.x8.q1((Integer) nt0.n8.b().q().l(9, null))).toString());
                t6Var.f190188l = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a().b(1, "MailApp", "MailAppRedirectUrAndroid");
                t6Var.f190187k = true;
            }
            C0();
        } else {
            this.f187820i = null;
            if (com.tencent.mm.storage.d3.t4(strV)) {
                n0();
                w3.d(this.f186947d.f315264l, R.id.k51);
                boolean z26 = this.f187818g == null;
                ChatFooterCustom chatFooterCustom5 = (ChatFooterCustom) this.f186947d.c(R.id.k53);
                this.f187818g = chatFooterCustom5;
                if (z26) {
                    ViewGroup viewGroup2 = (ViewGroup) this.f186947d.c(R.id.bki);
                    nx4.c cVar2 = this.f186947d;
                    chatFooterCustom5.g(viewGroup2, cVar2.f315269q, cVar2.k());
                }
                new com.tencent.mm.ui.chatting.t7(this.f187818g).a();
                C0();
            } else if (com.tencent.mm.storage.d3.E4(strV) && (((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).c(strV) || ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).d(strV) || (nt0.s1.D(strV) && !this.f187828t))) {
                n0();
                w3.d(this.f186947d.f315264l, R.id.k51);
                boolean z27 = this.f187818g == null;
                ChatFooterCustom chatFooterCustom6 = (ChatFooterCustom) this.f186947d.c(R.id.k53);
                this.f187818g = chatFooterCustom6;
                if (z27) {
                    ViewGroup viewGroup3 = (ViewGroup) this.f186947d.c(R.id.bki);
                    nx4.c cVar3 = this.f186947d;
                    chatFooterCustom6.g(viewGroup3, cVar3.f315269q, cVar3.k());
                }
                new com.tencent.mm.ui.chatting.z2(this.f187818g, strV).a();
                C0();
            } else if (nt0.b2.I(strV)) {
                n0();
                w3.d(this.f186947d.f315264l, R.id.k51);
                boolean z28 = this.f187818g == null;
                ChatFooterCustom chatFooterCustom7 = (ChatFooterCustom) this.f186947d.c(R.id.k53);
                this.f187818g = chatFooterCustom7;
                if (z28) {
                    ViewGroup viewGroup4 = (ViewGroup) this.f186947d.c(R.id.bki);
                    nx4.c cVar4 = this.f186947d;
                    chatFooterCustom7.g(viewGroup4, cVar4.f315269q, cVar4.k());
                }
                new com.tencent.mm.ui.chatting.c3(this.f187818g).a();
                C0();
            } else if (com.tencent.mm.storage.d3.R3(strV) || com.tencent.mm.storage.d3.t4(strV) || com.tencent.mm.storage.d3.k4(strV) || nt0.b2.I(strV) || com.tencent.mm.storage.d3.a4(strV) || nt0.b2.J(strV) || com.tencent.mm.storage.d3.A3(strV) || com.tencent.mm.storage.d3.v4(strV) || (com.tencent.mm.storage.d3.E4(strV) && ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).c(strV))) {
                n0();
            } else {
                D0();
                j0(this.f186947d.s());
                this.f187816e.setUserName(strV);
                this.f187816e.O0(this.f186947d.r(), this.f186947d.v());
                s0(strV);
                hx4.x xVar = (hx4.x) this.f186947d.f315255c.a(hx4.x.class);
                hx4.l1 l1Var = (hx4.l1) this.f186947d.f315255c.a(hx4.l1.class);
                e5 e5Var = (e5) xVar;
                if (e5Var.f187307g) {
                    tg tgVar = (tg) l1Var;
                    if (tgVar.f188154t) {
                        tgVar.k0();
                        e5Var.l0();
                    } else {
                        e5Var.j0();
                    }
                }
            }
        }
        y0();
        nx4.c cVar5 = this.f186947d;
        com.tencent.mm.ui.chatting.d4 d4Var = new com.tencent.mm.ui.chatting.d4(cVar5, this.f187816e, cVar5.v());
        this.f187817f = d4Var;
        d4Var.f188445i = this.f186947d.f315264l.getBooleanExtra("key_need_send_video", true).booleanValue();
        this.f187816e.setFooterEventListener(this.f187817f);
        nx4.c cVar6 = this.f186947d;
        com.tencent.mm.ui.chatting.r7 r7Var = new com.tencent.mm.ui.chatting.r7(cVar6, cVar6.s(), this.f186947d.v());
        this.f187816e.setSmileyPanelCallback(r7Var);
        this.f187816e.setSmileyPanelCallback2(r7Var);
        B0();
        this.f187816e.a0();
        int intExtra = this.f186947d.f315264l.getIntExtra("key_temp_session_show_type", 0);
        ud udVar = (ud) ((hx4.w0) this.f186947d.f315255c.a(hx4.w0.class));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "isTempSession : %s, showType : %d.", Boolean.valueOf(udVar.f188202h), Integer.valueOf(intExtra));
        if (udVar.f188202h) {
            com.tencent.mm.pluginsdk.ui.chat.p4 p4Var = this.f187833y;
            if (intExtra == 1) {
                ((x8) p4Var).a(true);
            } else {
                ((x8) p4Var).a(false);
            }
        }
        j0(this.f186947d.s());
        rg0.j1.i();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this);
        ((lx0.l) bv4.n0.c(lx0.l.class)).ya().add(this);
        if (this.f187821m == null || !com.tencent.mm.storage.d3.i4(this.f186947d.v())) {
            return;
        }
        this.f187821m.getClass();
        vf3.c.f381390f.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQAssistantFooterHandler", "checkToken", null);
    }

    public final void y0() throws Resources.NotFoundException {
        nx4.c cVar = this.f186947d;
        if (cVar.f315264l.isCurrentActivity) {
            return;
        }
        ((ChattingUIFragment) cVar.f315266n).A.setTopViewVisible(true);
        ChatFooter chatFooter = this.f187816e;
        if (chatFooter != null) {
            chatFooter.h1();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "resetView() isNewTrans2Txt:%s", Boolean.valueOf(chatFooter.f179774v3));
            View viewFindViewById = chatFooter.findViewById(R.id.bpf);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            chatFooter.setSwitchButtonMode(0);
            chatFooter.f179779w2.removeMessages(1002);
            ImageButton imageButton = chatFooter.f179777w;
            if (imageButton != null) {
                imageButton.setVisibility(8);
            }
            ImageView imageView = chatFooter.f179783x;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            WeImageButton weImageButton = chatFooter.f179790y;
            if (weImageButton != null) {
                weImageButton.setVisibility(8);
            }
            RelativeLayout relativeLayout = chatFooter.C;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            MaxHeightScrollView maxHeightScrollView = chatFooter.f179796z;
            if (maxHeightScrollView != null) {
                maxHeightScrollView.setVisibility(8);
            }
            if (chatFooter.D != null) {
                chatFooter.setMsgQuoteRlVisibility(8);
            }
            chatFooter.f179724n.setVisibility(8);
            View view = chatFooter.f179792y1;
            if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ViewGroup viewGroup = chatFooter.T2;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            View view2 = chatFooter.B1;
            if (view2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = chatFooter.D1;
            if (view3 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.pluginsdk.ui.chat.t9 t9Var = chatFooter.f179691g;
            if (t9Var != null) {
                t9Var.setVisibility(8);
                chatFooter.K1 = false;
                chatFooter.f179691g.f();
            }
            ViewGroup viewGroup2 = chatFooter.f179785x1;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            View view4 = chatFooter.C1;
            if (view4 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            tw4.d5 d5Var = chatFooter.f179778w1;
            if (d5Var != null) {
                d5Var.update();
            }
            TextView textView = chatFooter.f179729o;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ChatFooterBottom chatFooterBottom = chatFooter.f179765u;
            if (chatFooterBottom != null) {
                chatFooterBottom.setVisibility(4);
                ChatFooterPanel chatFooterPanel = chatFooter.f179686f;
                if (chatFooterPanel != null) {
                    chatFooterPanel.setVisibility(8);
                }
            }
            AppPanel appPanel = (AppPanel) chatFooter.findViewById(R.id.bhm);
            chatFooter.f179696h = appPanel;
            if (appPanel != null) {
                appPanel.setChattingContext(chatFooter.D2);
                chatFooter.setAppPanelVisible(8);
                AppPanel appPanel2 = chatFooter.f179696h;
                MMFlipper mMFlipper = appPanel2.f179650p;
                if (mMFlipper != null) {
                    mMFlipper.setToScreen(0);
                }
                appPanel2.f179659y = 0;
            }
            chatFooter.E0(com.tencent.mm.pluginsdk.ui.chat.q4.Reset);
            chatFooter.B(0, false, -1);
            chatFooter.W = false;
            chatFooter.f179780w3 = qy1.d.g().c(new RepairerConfigVoice2TxtLLM()) == 1;
            chatFooter.f179787x3 = qy1.d.g().c(new RepairerConfigVoiceInputSwipeUp()) == 1;
            this.f187816e.G0();
            this.f187816e.C0();
            this.f187816e.T.f180049a = null;
        }
    }

    public void z0(int i16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "setChatMode to: %d", Integer.valueOf(i16));
        this.f187819h = i16;
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(this.f186947d.v());
        if (p3VarP != null && p3VarP.E0() != i16) {
            p3VarP.r1(i16);
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).Y(p3VarP, this.f186947d.v());
        }
        this.f187816e.L0(i16, false);
    }
}
