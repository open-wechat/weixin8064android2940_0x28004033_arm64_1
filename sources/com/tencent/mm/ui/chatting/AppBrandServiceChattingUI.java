package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.autogen.events.AppBrandGetServiceUnreadCountEvent;
import com.tencent.mm.autogen.events.AppBrandSetServiceUnreadCountEvent;
import com.tencent.mm.autogen.events.LocationServerEvent;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import dl.fj;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class AppBrandServiceChattingUI extends ChattingUI {
    @Override // com.tencent.mm.ui.chatting.ChattingUI
    public ChattingUIFragment T6() {
        return new AppBrandServiceChattingFmUI(true);
    }

    @Override // com.tencent.mm.ui.chatting.ChattingUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (getIntent().getBooleanExtra("enableAnimation", false)) {
            initNavigationSwipeBack();
        } else {
            overridePendingTransition(0, 0);
        }
        super.onCreate(null);
    }

    public static class AppBrandServiceChattingFmUI extends ChattingUIFragment {
        public int M;
        public WxaExposedParams N;
        public String P;
        public String Q;
        public String R;
        public String S;
        public String T;
        public byte[] U;
        public String V;
        public boolean W;
        public boolean X;
        public int Y;
        public String Z;

        /* renamed from: l1 */
        public final com.tencent.mm.pluginsdk.ui.span.x f186515l1;

        /* renamed from: p0 */
        public String f186516p0;

        /* renamed from: p1 */
        public qw4.i0 f186517p1;

        /* renamed from: q1 */
        public final com.tencent.mm.ui.chatting.component.appbrand.g f186518q1;

        /* renamed from: x0 */
        public h21.r4 f186519x0;

        /* renamed from: y0 */
        public final com.tencent.mm.pluginsdk.ui.chat.p4 f186520y0;

        public AppBrandServiceChattingFmUI() {
            this.f186520y0 = new l0(this);
            this.f186515l1 = new m0(this);
            this.f186518q1 = new com.tencent.mm.ui.chatting.component.appbrand.g(new com.tencent.mm.ui.chatting.component.appbrand.f());
        }

        public static void Q0(AppBrandServiceChattingFmUI appBrandServiceChattingFmUI, String str) throws Resources.NotFoundException {
            appBrandServiceChattingFmUI.getClass();
            Intent intent = new Intent();
            intent.putExtra("keyOutPagePath", str);
            appBrandServiceChattingFmUI.thisActivity().setResult(-1, intent);
            appBrandServiceChattingFmUI.finish();
        }

        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment
        public void I0() {
            super.I0();
            LocationServerEvent locationServerEvent = new LocationServerEvent();
            fj fjVar = locationServerEvent.f51828g;
            fjVar.f212803a = 0;
            fjVar.f212804b = com.tencent.mm.sdk.platformtools.k2.d();
            com.tencent.mm.storage.d3.E4(this.f186525f.v());
            locationServerEvent.e();
        }

        public final float R0(int i16) {
            return TypedValue.applyDimension(1, i16, getContext().getResources().getDisplayMetrics());
        }

        public final String S0() {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.P)) {
                h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(this.f186525f.v());
                this.P = b5VarDa == null ? null : b5VarDa.field_appId;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.P)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceChattingUI", "error, appId is null", null);
            }
            return this.P;
        }

        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment, com.tencent.mm.ui.chatting.BaseChattingUIFragment
        public void X() throws Resources.NotFoundException {
            byte[] bArrA;
            nx4.c cVar = this.f186525f;
            if (!cVar.f315255c.f189737a.containsKey(hx4.a.class)) {
                cVar.x(hx4.a.class, this.f186518q1);
            }
            super.X();
            this.M = getIntExtra("app_brand_chatting_from_scene", 1);
            this.N = (WxaExposedParams) getParcelableExtra("app_brand_chatting_expose_params");
            String stringExtra = getStringExtra("key_scene_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.Q = stringExtra;
            this.R = getStringExtra("sendMessageTitle");
            this.S = getStringExtra("sendMessagePath");
            this.T = getStringExtra("sendMessageImg");
            try {
                Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k(1, 1, Bitmap.Config.ARGB_8888, false);
                new Canvas(bitmapK).drawColor(-1);
                bArrA = com.tencent.mm.sdk.platformtools.x.a(bitmapK);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "obtainMessageDefaultImg fail:%s", e16);
                bArrA = new byte[0];
            }
            this.U = bArrA;
            this.V = getStringExtra("sendMessageLocalImg");
            this.W = getBooleanExtra("showMessageCard", false).booleanValue();
            this.X = getBooleanExtra("needDelThumb", false).booleanValue();
            this.Y = getIntExtra("app_brand_chatting_from_scene_new", 3);
            this.Z = getStringExtra("app_brand_chatting_from_scene_note_new");
            this.f186516p0 = getStringExtra("app_brand_chatting_from_app_id");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "AppBrandServiceChattingFmUI onCreate fromScene:%d", Integer.valueOf(this.M));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "AppBrandServiceChattingFmUI onCreate wxaExposedParams:%s", this.N);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "mSceneId:%s, sendMessageTitle:%s, sendMessagePath:%s, sendMessageImg:%s, showMessageCard:%b, needDelThumb:%b", this.Q, this.R, this.S, this.T, Boolean.valueOf(this.W), Boolean.valueOf(this.X));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "AppBrandServiceChattingFmUI onCreate newScene: %d, newSceneNote: %s, fromAppId: %s", Integer.valueOf(this.Y), this.Z, this.f186516p0);
        }

        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment, com.tencent.mm.ui.chatting.BaseChattingUIFragment
        public void b0() {
            super.b0();
            ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).ma(this.f186515l1);
        }

        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment, com.tencent.mm.ui.chatting.BaseChattingUIFragment
        public void c0() throws Resources.NotFoundException {
            super.c0();
            ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).aa(this.f186515l1);
        }

        @Override // com.tencent.mm.ui.MMFragment, android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            super.onViewAttachedToWindow(view);
            int i16 = this.M;
            if ((i16 == 2 || i16 == 3 || i16 == 4) && this.W) {
                if (this.f186517p1 == null) {
                    ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) this.f186525f.f315255c.a(hx4.k0.class))).f187816e;
                    qw4.i0 i0Var = new qw4.i0(getActivity(), chatFooter, chatFooter);
                    this.f186517p1 = i0Var;
                    i0Var.f340747q = false;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.V)) {
                    wt0.d0.f417016a.n(this.f186517p1, this.T, null, ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).fa((int) R0(75), (int) R0(60)));
                } else {
                    wt0.d0.f417016a.n(this.f186517p1, "file://" + this.V, null, ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).fa((int) R0(75), (int) R0(60)));
                }
                qw4.i0 i0Var2 = this.f186517p1;
                i0Var2.f340748r = new o0(this);
                rg0.j1.e().j(new qw4.g0(i0Var2));
            }
        }

        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment, com.tencent.mm.ui.chatting.BaseChattingUIFragment
        public void q0() {
            h21.r4 r4Var;
            List list;
            super.q0();
            nx4.c cVar = this.f186525f;
            String strV = cVar.v();
            if (TextUtils.isEmpty(strV)) {
                r4Var = null;
            } else {
                h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(strV);
                if (b5VarDa != null) {
                    if (b5VarDa.f258126w1 == null && !com.tencent.mm.sdk.platformtools.x8.K0(b5VarDa.field_bizMenu)) {
                        try {
                            JSONObject jSONObject = new JSONObject(b5VarDa.field_bizMenu);
                            b5VarDa.f258126w1 = new h21.r4();
                            jSONObject.optInt("interactive_mode", 0);
                            h21.r4 r4Var2 = b5VarDa.f258126w1;
                            jSONObject.optInt("type", 0);
                            r4Var2.getClass();
                            b5VarDa.f258126w1.f258366a = b5VarDa.G0(jSONObject.optJSONArray("button_list"));
                        } catch (Exception unused) {
                            b5VarDa.f258126w1 = null;
                        }
                    }
                    r4Var = b5VarDa.f258126w1;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceHelper", "username:%s, attr is null or getWxaBizMenuByUsername return null", strV);
                    r4Var = null;
                }
            }
            this.f186519x0 = r4Var;
            if (r4Var == null || r4Var.f258366a.size() != 1) {
                h21.r4 r4Var3 = this.f186519x0;
                if (r4Var3 == null || (list = r4Var3.f258366a) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceChattingUI", "wxaBizMenu or wxaBizMenu.buttonList is empty", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceChattingUI", "wxaBizMenu.buttonList.size():%d", Integer.valueOf(list.size()));
                }
            } else {
                ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e;
                chatFooter.setSwitchButtonMode(1);
                chatFooter.setOnFooterSwitchListener(this.f186520y0);
            }
            if (this.M == 3) {
                String stringExtra = getStringExtra("sns_landing_pages_ux_info");
                nt0.n8.e().g(new com.tencent.mm.modelsimple.g0(cVar.v(), 20, getStringExtra("key_temp_session_from"), TextUtils.isEmpty(stringExtra) ? null : stringExtra.getBytes(), this.Y));
            } else {
                nt0.n8.e().g(new com.tencent.mm.modelsimple.g0(cVar.v(), 19, getStringExtra("key_temp_session_from"), null, this.Y));
            }
            String strS0 = S0();
            String strV2 = cVar.v();
            int i16 = this.M;
            int i17 = this.Y;
            String str = this.Z;
            String str2 = this.f186516p0;
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(strV2);
            if (p3VarP == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceChattingUI", "cvs:%s is null, error", strV2);
            } else {
                int iG1 = p3VarP.g1();
                String str3 = this.Q;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str3 == null) {
                    str3 = "";
                }
                if (str == null) {
                    str = "";
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13799, strS0, Integer.valueOf(i16), Integer.valueOf(iG1), str3, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), Integer.valueOf(i17), str.length() > 1024 ? str.substring(0, 1024) : str, str2 == null ? "" : str2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "AppBrandServiceChattingFmUI onActivityCreated NetSceneEnterTempSession", null);
        }

        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment, com.tencent.mm.ui.chatting.BaseChattingUIFragment
        public void y0() {
            int i16 = this.M;
            nx4.c cVar = this.f186525f;
            if (i16 == 2 || i16 == 3) {
                com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p("appbrandcustomerservicemsg");
                if (p3VarP == null || com.tencent.mm.sdk.platformtools.x8.K0(p3VarP.l1())) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceChattingUI", "update Unread: can not find SPUSER_APP_BRAND_SERVICE cvs", null);
                } else {
                    int iG1 = p3VarP.g1();
                    AppBrandGetServiceUnreadCountEvent appBrandGetServiceUnreadCountEvent = new AppBrandGetServiceUnreadCountEvent();
                    appBrandGetServiceUnreadCountEvent.f51324g.f213964a = cVar.v();
                    appBrandGetServiceUnreadCountEvent.e();
                    int i17 = appBrandGetServiceUnreadCountEvent.f51325h.f214032a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "parUnReadCount:%d, unReadCount:%d", Integer.valueOf(iG1), Integer.valueOf(i17));
                    p3VarP.b2(Math.max(0, iG1 - i17));
                    if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).a0(p3VarP, p3VarP.l1(), true, true) == -1) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceChattingUI", "update SPUSER_APP_BRAND_SERVICE cvs unread failed", null);
                    } else {
                        AppBrandSetServiceUnreadCountEvent appBrandSetServiceUnreadCountEvent = new AppBrandSetServiceUnreadCountEvent();
                        appBrandSetServiceUnreadCountEvent.f51331g.f214613a = cVar.v();
                        appBrandSetServiceUnreadCountEvent.e();
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceChattingUI", "writeOpLogAndMarkRead clear AppBrandKvData username:%s", cVar.v());
                AppBrandSetServiceUnreadCountEvent appBrandSetServiceUnreadCountEvent2 = new AppBrandSetServiceUnreadCountEvent();
                appBrandSetServiceUnreadCountEvent2.f51331g.f214613a = cVar.v();
                appBrandSetServiceUnreadCountEvent2.e();
            }
            super.y0();
        }

        public AppBrandServiceChattingFmUI(boolean z16) {
            super(z16);
            this.f186520y0 = new l0(this);
            this.f186515l1 = new m0(this);
            this.f186518q1 = new com.tencent.mm.ui.chatting.component.appbrand.g(new com.tencent.mm.ui.chatting.component.appbrand.f());
        }
    }
}
