package com.tencent.mm.plugin.base.stub;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BusiF2fPaySuccEvent;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelsimple.i1;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.WXChannelBind;
import com.tencent.mm.opensdk.modelbiz.WXChannelOpenEvent;
import com.tencent.mm.opensdk.modelbiz.WXChannelOpenFeed;
import com.tencent.mm.opensdk.modelbiz.WXChannelOpenLive;
import com.tencent.mm.opensdk.modelbiz.WXChannelOpenProfile;
import com.tencent.mm.opensdk.modelbiz.WXChannelShareVideo;
import com.tencent.mm.opensdk.modelbiz.WXChannelStartLive;
import com.tencent.mm.opensdk.modelbiz.WXGetA8Key;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgramWithToken;
import com.tencent.mm.opensdk.modelbiz.WXLaunchWxaRedirectingPage;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessView;
import com.tencent.mm.opensdk.modelbiz.WXOpenCustomerServiceChat;
import com.tencent.mm.opensdk.modelbiz.WXQRCodePay;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelpay.JumpToOfflinePay;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.AppBrandUIEnterAnimationCompleteEvent;
import com.tencent.mm.plugin.appbrand.service.a5;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import com.tencent.mm.pluginsdk.ui.tools.e5;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import qo4.a2;
import qo4.g2;
import qo4.z1;
import rg0.j1;
import tq4.rf;
import wq4.d7;
import wq4.nc6;
import wq4.oc6;

/* loaded from: classes9.dex */
public class WXBizEntryActivity extends AutoLoginActivity {

    /* renamed from: n */
    public static final /* synthetic */ int f88192n = 0;

    /* renamed from: f */
    public int f88194f;

    /* renamed from: g */
    public boolean f88195g;

    /* renamed from: e */
    public IListener f88193e = null;

    /* renamed from: h */
    public boolean f88196h = false;

    /* renamed from: i */
    public final IListener f88197i = new IListener<BusiF2fPaySuccEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.12

        /* renamed from: d */
        public final int f88206d = 3;

        public AnonymousClass12(androidx.lifecycle.y yVar) {
            super(yVar);
            this.f88206d = 3;
            this.__eventId = -1359897903;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            dl.g1 g1Var = ((BusiF2fPaySuccEvent) iEvent).f51362g;
            boolean z16 = g1Var.f212887c;
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (!z16) {
                wXBizEntryActivity.finish();
                WXBizEntryActivity.O6(wXBizEntryActivity, -2, "cancel");
                return true;
            }
            if (g1Var.f212890f != this.f88206d) {
                return true;
            }
            wXBizEntryActivity.finish();
            WXBizEntryActivity.O6(wXBizEntryActivity, 0, "ok");
            return true;
        }
    };

    /* renamed from: m */
    public boolean f88198m = false;

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$1 */
    class AnonymousClass1 implements j {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mm.plugin.base.stub.j
        public void a(boolean z16) throws ClassNotFoundException {
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (z16) {
                oq4.l.k(wXBizEntryActivity, "game", ".ui.CreateOrJoinChatroomUI", wXBizEntryActivity.getIntent(), false);
            } else {
                m2.e("MicroMsg.WXBizEntryActivity", "openIdCheck false", null);
            }
            wXBizEntryActivity.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$10 */
    class AnonymousClass10 implements qo4.i0 {

        /* renamed from: a */
        public final /* synthetic */ int f88200a;

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$10$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                int i17 = i;
                int i18 = WXBizEntryActivity.f88192n;
                String stringExtra = wXBizEntryActivity.getIntent().getStringExtra("key_app_id");
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                if (mVarG != null) {
                    Bundle bundle = new Bundle();
                    switch (i17) {
                        case 33:
                            m2.j("MicroMsg.WXBizEntryActivity", "Finder share video backToApp: %s", stringExtra);
                            WXChannelShareVideo.Resp resp = new WXChannelShareVideo.Resp();
                            resp.errCode = -3;
                            resp.extMsg = "{}";
                            wXBizEntryActivity.S6(bundle, resp, mVarG);
                            break;
                        case 34:
                            m2.j("MicroMsg.WXBizEntryActivity", "Finder open profile backToApp: %s", stringExtra);
                            WXChannelOpenProfile.Resp resp2 = new WXChannelOpenProfile.Resp();
                            resp2.errCode = -3;
                            resp2.extMsg = "{}";
                            wXBizEntryActivity.S6(bundle, resp2, mVarG);
                            break;
                        case 35:
                            m2.j("MicroMsg.WXBizEntryActivity", "Finder open live backToApp: %s", stringExtra);
                            WXChannelOpenLive.Resp resp3 = new WXChannelOpenLive.Resp();
                            resp3.errCode = -3;
                            resp3.extMsg = "{}";
                            wXBizEntryActivity.S6(bundle, resp3, mVarG);
                            break;
                        case 36:
                            m2.j("MicroMsg.WXBizEntryActivity", "Finder open feed backToApp: %s", stringExtra);
                            WXChannelOpenFeed.Resp resp4 = new WXChannelOpenFeed.Resp();
                            resp4.errCode = -3;
                            resp4.extMsg = "{}";
                            wXBizEntryActivity.S6(bundle, resp4, mVarG);
                            break;
                        case 39:
                            m2.j("MicroMsg.WXBizEntryActivity", "Finder open feed backToApp: %s", stringExtra);
                            WXChannelStartLive.Resp resp5 = new WXChannelStartLive.Resp();
                            resp5.errCode = -3;
                            resp5.extMsg = "{}";
                            wXBizEntryActivity.S6(bundle, resp5, mVarG);
                            break;
                        case 41:
                            m2.j("MicroMsg.WXBizEntryActivity", "Finder open event backToApp: %s", stringExtra);
                            WXChannelOpenEvent.Resp resp6 = new WXChannelOpenEvent.Resp();
                            resp6.errCode = -3;
                            resp6.extMsg = "";
                            wXBizEntryActivity.S6(bundle, resp6, mVarG);
                            break;
                        case 42:
                            m2.j("MicroMsg.WXBizEntryActivity", "Finder bind backToApp: %s", stringExtra);
                            WXChannelBind.Resp resp7 = new WXChannelBind.Resp();
                            resp7.errCode = -3;
                            wXBizEntryActivity.S6(bundle, resp7, mVarG);
                            break;
                    }
                } else {
                    m2.s("MicroMsg.WXBizEntryActivity", "can not find app info", null);
                }
                WXBizEntryActivity.this.finish();
            }
        }

        public AnonymousClass10(int i16) {
            i = i16;
        }

        @Override // qo4.i0
        public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
            m2.j("MicroMsg.WXBizEntryActivity", "handleFinderTask, type = %d, DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i), Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (i16 == 0 || i17 == 0 || !(n1Var instanceof i1)) {
                wXBizEntryActivity.finish();
                return;
            }
            e0.p(7);
            oc6 oc6VarL = ((i1) n1Var).L();
            if (oc6VarL == null || wXBizEntryActivity.isFinishing()) {
                wXBizEntryActivity.finish();
                return;
            }
            WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
            String str2 = oc6VarL.f406474g;
            String string = wXBizEntryActivity2.getString(R.string.hf8);
            boolean z17 = x8.f182599a;
            tw4.e1.D(wXBizEntryActivity2, str2 == null ? string : str2, wXBizEntryActivity.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.10.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                    WXBizEntryActivity wXBizEntryActivity3 = WXBizEntryActivity.this;
                    int i172 = i;
                    int i18 = WXBizEntryActivity.f88192n;
                    String stringExtra = wXBizEntryActivity3.getIntent().getStringExtra("key_app_id");
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                    if (mVarG != null) {
                        Bundle bundle = new Bundle();
                        switch (i172) {
                            case 33:
                                m2.j("MicroMsg.WXBizEntryActivity", "Finder share video backToApp: %s", stringExtra);
                                WXChannelShareVideo.Resp resp = new WXChannelShareVideo.Resp();
                                resp.errCode = -3;
                                resp.extMsg = "{}";
                                wXBizEntryActivity3.S6(bundle, resp, mVarG);
                                break;
                            case 34:
                                m2.j("MicroMsg.WXBizEntryActivity", "Finder open profile backToApp: %s", stringExtra);
                                WXChannelOpenProfile.Resp resp2 = new WXChannelOpenProfile.Resp();
                                resp2.errCode = -3;
                                resp2.extMsg = "{}";
                                wXBizEntryActivity3.S6(bundle, resp2, mVarG);
                                break;
                            case 35:
                                m2.j("MicroMsg.WXBizEntryActivity", "Finder open live backToApp: %s", stringExtra);
                                WXChannelOpenLive.Resp resp3 = new WXChannelOpenLive.Resp();
                                resp3.errCode = -3;
                                resp3.extMsg = "{}";
                                wXBizEntryActivity3.S6(bundle, resp3, mVarG);
                                break;
                            case 36:
                                m2.j("MicroMsg.WXBizEntryActivity", "Finder open feed backToApp: %s", stringExtra);
                                WXChannelOpenFeed.Resp resp4 = new WXChannelOpenFeed.Resp();
                                resp4.errCode = -3;
                                resp4.extMsg = "{}";
                                wXBizEntryActivity3.S6(bundle, resp4, mVarG);
                                break;
                            case 39:
                                m2.j("MicroMsg.WXBizEntryActivity", "Finder open feed backToApp: %s", stringExtra);
                                WXChannelStartLive.Resp resp5 = new WXChannelStartLive.Resp();
                                resp5.errCode = -3;
                                resp5.extMsg = "{}";
                                wXBizEntryActivity3.S6(bundle, resp5, mVarG);
                                break;
                            case 41:
                                m2.j("MicroMsg.WXBizEntryActivity", "Finder open event backToApp: %s", stringExtra);
                                WXChannelOpenEvent.Resp resp6 = new WXChannelOpenEvent.Resp();
                                resp6.errCode = -3;
                                resp6.extMsg = "";
                                wXBizEntryActivity3.S6(bundle, resp6, mVarG);
                                break;
                            case 42:
                                m2.j("MicroMsg.WXBizEntryActivity", "Finder bind backToApp: %s", stringExtra);
                                WXChannelBind.Resp resp7 = new WXChannelBind.Resp();
                                resp7.errCode = -3;
                                wXBizEntryActivity3.S6(bundle, resp7, mVarG);
                                break;
                        }
                    } else {
                        m2.s("MicroMsg.WXBizEntryActivity", "can not find app info", null);
                    }
                    WXBizEntryActivity.this.finish();
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$11 */
    class AnonymousClass11 implements qo4.i0 {

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$11$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {

            /* renamed from: d */
            public final /* synthetic */ String f88204d;

            public AnonymousClass1(String str) {
                str = str;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                int i17 = WXBizEntryActivity.f88192n;
                String stringExtra = wXBizEntryActivity.getIntent().getStringExtra("key_app_id");
                String str = str;
                m2.j("MicroMsg.WXBizEntryActivity", "customerServiceBackToApp: %s, errMsg: %s", stringExtra, str);
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                if (mVarG == null) {
                    m2.s("MicroMsg.WXBizEntryActivity", "customerServiceBackToApp can not find app info", null);
                } else {
                    Bundle bundle = new Bundle();
                    WXOpenCustomerServiceChat.Resp resp = new WXOpenCustomerServiceChat.Resp();
                    resp.errCode = -3;
                    resp.errStr = str;
                    resp.openId = mVarG.field_openId;
                    resp.transaction = e5.f181148a;
                    wXBizEntryActivity.S6(bundle, resp, mVarG);
                }
                WXBizEntryActivity.this.finish();
            }
        }

        public AnonymousClass11() {
        }

        @Override // qo4.i0
        public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
            m2.j("MicroMsg.WXBizEntryActivity", "handleOpenCustomerServiceChat, DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (i16 == 0 || i17 == 0 || !(n1Var instanceof i1)) {
                wXBizEntryActivity.finish();
                return;
            }
            e0.p(7);
            oc6 oc6VarL = ((i1) n1Var).L();
            if (oc6VarL == null || wXBizEntryActivity.isFinishing()) {
                wXBizEntryActivity.finish();
                return;
            }
            String str2 = oc6VarL.f406474g;
            String string = wXBizEntryActivity.getString(R.string.hf8);
            boolean z17 = x8.f182599a;
            String str3 = str2 == null ? string : str2;
            WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
            tw4.e1.D(wXBizEntryActivity2, str3, wXBizEntryActivity2.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.11.1

                /* renamed from: d */
                public final /* synthetic */ String f88204d;

                public AnonymousClass1(String str32) {
                    str = str32;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                    WXBizEntryActivity wXBizEntryActivity3 = WXBizEntryActivity.this;
                    int i172 = WXBizEntryActivity.f88192n;
                    String stringExtra = wXBizEntryActivity3.getIntent().getStringExtra("key_app_id");
                    String str4 = str;
                    m2.j("MicroMsg.WXBizEntryActivity", "customerServiceBackToApp: %s, errMsg: %s", stringExtra, str4);
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                    if (mVarG == null) {
                        m2.s("MicroMsg.WXBizEntryActivity", "customerServiceBackToApp can not find app info", null);
                    } else {
                        Bundle bundle = new Bundle();
                        WXOpenCustomerServiceChat.Resp resp = new WXOpenCustomerServiceChat.Resp();
                        resp.errCode = -3;
                        resp.errStr = str4;
                        resp.openId = mVarG.field_openId;
                        resp.transaction = e5.f181148a;
                        wXBizEntryActivity3.S6(bundle, resp, mVarG);
                    }
                    WXBizEntryActivity.this.finish();
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$12 */
    public class AnonymousClass12 extends IListener<BusiF2fPaySuccEvent> {

        /* renamed from: d */
        public final int f88206d = 3;

        public AnonymousClass12(androidx.lifecycle.y yVar) {
            super(yVar);
            this.f88206d = 3;
            this.__eventId = -1359897903;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            dl.g1 g1Var = ((BusiF2fPaySuccEvent) iEvent).f51362g;
            boolean z16 = g1Var.f212887c;
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (!z16) {
                wXBizEntryActivity.finish();
                WXBizEntryActivity.O6(wXBizEntryActivity, -2, "cancel");
                return true;
            }
            if (g1Var.f212890f != this.f88206d) {
                return true;
            }
            wXBizEntryActivity.finish();
            WXBizEntryActivity.O6(wXBizEntryActivity, 0, "ok");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$13 */
    class AnonymousClass13 implements h3 {

        /* renamed from: d */
        public final /* synthetic */ WXLaunchWxaRedirectingPage.Req f88208d;

        /* renamed from: e */
        public final /* synthetic */ String f88209e;

        /* renamed from: f */
        public final /* synthetic */ String f88210f;

        /* renamed from: g */
        public final /* synthetic */ nc6 f88211g;

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$13$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ oc6 f88213d;

            /* renamed from: e */
            public final /* synthetic */ String f88214e;

            /* renamed from: f */
            public final /* synthetic */ int f88215f;

            /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$13$1$1 */
            class DialogInterfaceOnClickListenerC00571 implements DialogInterface.OnClickListener {
                public DialogInterfaceOnClickListenerC00571() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                    e0.u(WXBizEntryActivity.this, anonymousClass13.f88208d, anonymousClass13.f88210f, i, str);
                }
            }

            public AnonymousClass1(oc6 oc6Var, String str, int i16) {
                oc6Var = oc6Var;
                str = str;
                i = i16;
            }

            @Override // java.lang.Runnable
            public void run() {
                oc6 oc6Var = oc6Var;
                String string = oc6Var != null ? oc6Var.f406474g : null;
                boolean zIsEmpty = TextUtils.isEmpty(string);
                AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                if (zIsEmpty) {
                    string = str;
                    if (TextUtils.isEmpty(string)) {
                        string = WXBizEntryActivity.this.getString(R.string.hf8);
                    }
                }
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                tw4.e1.D(wXBizEntryActivity, string, wXBizEntryActivity.getString(R.string.yv), WXBizEntryActivity.this.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.13.1.1
                    public DialogInterfaceOnClickListenerC00571() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i16) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        AnonymousClass13 anonymousClass132 = AnonymousClass13.this;
                        e0.u(WXBizEntryActivity.this, anonymousClass132.f88208d, anonymousClass132.f88210f, i, str);
                    }
                });
            }
        }

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$13$2 */
        class AnonymousClass2 implements Runnable {
            public AnonymousClass2(AnonymousClass13 anonymousClass13) {
            }

            @Override // java.lang.Runnable
            public void run() {
                co.a.makeText(a3.f181960a, R.string.lbo, 0).show();
            }
        }

        public AnonymousClass13(WXLaunchWxaRedirectingPage.Req req, String str, String str2, nc6 nc6Var) {
            this.f88208d = req;
            this.f88209e = str;
            this.f88210f = str2;
            this.f88211g = nc6Var;
        }

        @Override // com.tencent.mm.modelbase.h3
        public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
            oc6 oc6Var = (oc6) oVar.f66621b.f66604a;
            String str2 = this.f88209e;
            WXLaunchWxaRedirectingPage.Req req = this.f88208d;
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.WXBizEntryActivity", "doLaunchWxaRedirectingPage, with ticket[%s] hostAppId[%s], cgi failed, errType[%d] errCode[%d] errMsg[%s]", req.invokeTicket, str2, Integer.valueOf(i16), Integer.valueOf(i17), str);
                e0.r(5);
                x3.h(new Runnable() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.13.1

                    /* renamed from: d */
                    public final /* synthetic */ oc6 f88213d;

                    /* renamed from: e */
                    public final /* synthetic */ String f88214e;

                    /* renamed from: f */
                    public final /* synthetic */ int f88215f;

                    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$13$1$1 */
                    class DialogInterfaceOnClickListenerC00571 implements DialogInterface.OnClickListener {
                        public DialogInterfaceOnClickListenerC00571() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i16) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            AnonymousClass13 anonymousClass132 = AnonymousClass13.this;
                            e0.u(WXBizEntryActivity.this, anonymousClass132.f88208d, anonymousClass132.f88210f, i, str);
                        }
                    }

                    public AnonymousClass1(oc6 oc6Var2, String str3, int i172) {
                        oc6Var = oc6Var2;
                        str = str3;
                        i = i172;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        oc6 oc6Var2 = oc6Var;
                        String string = oc6Var2 != null ? oc6Var2.f406474g : null;
                        boolean zIsEmpty = TextUtils.isEmpty(string);
                        AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                        if (zIsEmpty) {
                            string = str;
                            if (TextUtils.isEmpty(string)) {
                                string = WXBizEntryActivity.this.getString(R.string.hf8);
                            }
                        }
                        WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                        tw4.e1.D(wXBizEntryActivity, string, wXBizEntryActivity.getString(R.string.yv), WXBizEntryActivity.this.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.13.1.1
                            public DialogInterfaceOnClickListenerC00571() {
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i162) {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                AnonymousClass13 anonymousClass132 = AnonymousClass13.this;
                                e0.u(WXBizEntryActivity.this, anonymousClass132.f88208d, anonymousClass132.f88210f, i, str);
                            }
                        });
                    }
                });
                return 0;
            }
            com.tencent.mm.protobuf.g gVar = oc6Var2.f406482r;
            String str3 = this.f88210f;
            WXBizEntryActivity activity = WXBizEntryActivity.this;
            if (gVar == null || gVar.f181696a.length <= 0) {
                e0.r(6);
                m2.e("MicroMsg.WXBizEntryActivity", "doLaunchWxaRedirectingPage, with ticket[%s] hostAppId[%s], get invalid wxa_runtime_buff from cgi", req.invokeTicket, str2);
                x3.h(new Runnable(this) { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.13.2
                    public AnonymousClass2(AnonymousClass13 this) {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        co.a.makeText(a3.f181960a, R.string.lbo, 0).show();
                    }
                });
                e0.u(activity, req, str3, -1, "Invalid wxa_runtime_buff");
                return 0;
            }
            e0.r(4);
            Pair pairQc = ((h4) bv4.n0.c(h4.class)).Qc(WXBizEntryActivity.this, this.f88208d, ((d7) this.f88211g.f405587g.getFirst()).f397205e, oc6Var2.f406473f, oc6Var2.f406482r.i());
            if (((Integer) pairQc.first).intValue() != 0) {
                e0.u(activity, req, str3, ((Integer) pairQc.first).intValue(), (String) pairQc.second);
            } else {
                String invokeTicket = req.invokeTicket;
                we1.b bVar = we1.b.f391271a;
                kotlin.jvm.internal.o.g(invokeTicket, "invokeTicket");
                kotlin.jvm.internal.o.g(activity, "activity");
                we1.b.f391272b.put(invokeTicket.hashCode(), activity);
            }
            return 0;
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$14 */
    /* loaded from: classes.dex */
    class AnonymousClass14 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ boolean f88218d;

        public AnonymousClass14(boolean z16) {
            this.f88218d = z16;
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById = WXBizEntryActivity.this.findViewById(R.id.jmb);
            if (viewFindViewById != null) {
                int i16 = this.f88218d ? 0 : 8;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/base/stub/WXBizEntryActivity$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/base/stub/WXBizEntryActivity$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$1DeepLinkCallback */
    class C1DeepLinkCallback implements qo4.i0, a5, z1, a2 {

        /* renamed from: a */
        public final /* synthetic */ String f88220a;

        /* renamed from: b */
        public final /* synthetic */ String f88221b;

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$1DeepLinkCallback$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {

            /* renamed from: d */
            public final /* synthetic */ String f88223d;

            public AnonymousClass1(String str) {
                str = str;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                C1DeepLinkCallback c1DeepLinkCallback = C1DeepLinkCallback.this;
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                int i17 = WXBizEntryActivity.f88192n;
                String stringExtra = wXBizEntryActivity.getIntent().getStringExtra("key_app_id");
                String stringExtra2 = wXBizEntryActivity.getIntent().getStringExtra("key_business_type");
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                if (mVarG == null) {
                    m2.e("MicroMsg.WXBizEntryActivity", "launchFakeMiniProgramBackToApp info is null", null);
                } else {
                    Bundle bundle = new Bundle();
                    WXOpenBusinessView.Resp resp = new WXOpenBusinessView.Resp(bundle);
                    resp.extMsg = "{}";
                    resp.errStr = str;
                    resp.openId = mVarG.field_openId;
                    resp.errCode = -3;
                    resp.businessType = stringExtra2;
                    resp.transaction = e5.f181148a;
                    wXBizEntryActivity.S6(bundle, resp, mVarG);
                }
                WXBizEntryActivity.this.finish();
            }
        }

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$1DeepLinkCallback$2 */
        class AnonymousClass2 extends IListener<AppBrandUIEnterAnimationCompleteEvent> {
            public AnonymousClass2(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = 551436157;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WXBizEntryActivity.this.finish();
                return false;
            }
        }

        public C1DeepLinkCallback(String str, String str2) {
            this.f88220a = str;
            this.f88221b = str2;
        }

        @Override // qo4.z1
        public String a() {
            boolean z16 = x8.f182599a;
            String str = this.f88221b;
            return str == null ? "" : str;
        }

        @Override // qo4.i0
        public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
            m2.j("MicroMsg.WXBizEntryActivity", "openBusinessView, DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (n1Var != null && (((!z16 && !x8.K0(str)) || (i16 != 0 && i17 != 0)) && (n1Var instanceof i1))) {
                oc6 oc6VarL = ((i1) n1Var).L();
                if (oc6VarL == null || wXBizEntryActivity.isFinishing()) {
                    wXBizEntryActivity.finish();
                    return;
                }
                String str2 = oc6VarL.f406474g;
                boolean z17 = x8.f182599a;
                if (str2 != null) {
                    str = str2;
                }
                String string = str == null ? wXBizEntryActivity.getString(R.string.hf8) : str;
                tw4.e1.D(wXBizEntryActivity, string, wXBizEntryActivity.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.1DeepLinkCallback.1

                    /* renamed from: d */
                    public final /* synthetic */ String f88223d;

                    public AnonymousClass1(String string2) {
                        str = string2;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        C1DeepLinkCallback c1DeepLinkCallback = C1DeepLinkCallback.this;
                        WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
                        int i172 = WXBizEntryActivity.f88192n;
                        String stringExtra = wXBizEntryActivity2.getIntent().getStringExtra("key_app_id");
                        String stringExtra2 = wXBizEntryActivity2.getIntent().getStringExtra("key_business_type");
                        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                        if (mVarG == null) {
                            m2.e("MicroMsg.WXBizEntryActivity", "launchFakeMiniProgramBackToApp info is null", null);
                        } else {
                            Bundle bundle = new Bundle();
                            WXOpenBusinessView.Resp resp = new WXOpenBusinessView.Resp(bundle);
                            resp.extMsg = "{}";
                            resp.errStr = str;
                            resp.openId = mVarG.field_openId;
                            resp.errCode = -3;
                            resp.businessType = stringExtra2;
                            resp.transaction = e5.f181148a;
                            wXBizEntryActivity2.S6(bundle, resp, mVarG);
                        }
                        WXBizEntryActivity.this.finish();
                    }
                });
                return;
            }
            if ("nativeOpenAdCanvas".equals(wXBizEntryActivity.getIntent().getStringExtra("key_business_type"))) {
                pt3.a.d(pt3.a.b(wXBizEntryActivity.getIntent().getStringExtra("key_app_id"), this.f88220a), 2);
            }
            if (!(n1Var instanceof i1)) {
                m2.e("MicroMsg.WXBizEntryActivity", "openBusinessView, DeepLinkHelper.DeepLinkCallback, scene is not NetSceneTranslateLink, finish activity", null);
                wXBizEntryActivity.finish();
                return;
            }
            oc6 oc6Var = (oc6) ((i1) n1Var).f67205e.f66621b.f66604a;
            String str3 = oc6Var != null ? oc6Var.f406473f : null;
            m2.j("MicroMsg.WXBizEntryActivity", "openBusinessView, DeepLinkHelper.DeepLinkCallback transUri[%s]", str3);
            boolean z18 = x8.f182599a;
            if ((str3 == null ? "" : str3).startsWith("weixin://dl/jumpFakeWxa/")) {
                return;
            }
            if (str3 == null) {
                str3 = "";
            }
            if (str3.startsWith("weixin://dl/openLiteApp/")) {
                return;
            }
            wXBizEntryActivity.finish();
        }

        @Override // qo4.a2
        public void c() {
            WXBizEntryActivity.this.finish();
        }

        @Override // com.tencent.mm.plugin.appbrand.service.a5
        public void d() {
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            IListener iListener = wXBizEntryActivity.f88193e;
            if (iListener != null) {
                iListener.dead();
                wXBizEntryActivity.f88193e = null;
            }
            wXBizEntryActivity.f88193e = new IListener<AppBrandUIEnterAnimationCompleteEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.1DeepLinkCallback.2
                public AnonymousClass2(androidx.lifecycle.y yVar) {
                    super(yVar);
                    this.__eventId = 551436157;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    WXBizEntryActivity.this.finish();
                    return false;
                }
            };
            wXBizEntryActivity.f88193e.alive();
            wXBizEntryActivity.getClass();
            m2.j("MicroMsg.WXBizEntryActivity", "setDoFinishOnNextResume", null);
            wXBizEntryActivity.f88198m = true;
        }

        @Override // com.tencent.mm.plugin.appbrand.service.a5
        public void e() {
            WXBizEntryActivity.this.finish();
        }

        @Override // qo4.a2
        public void f() {
            WXBizEntryActivity.this.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$2 */
    /* loaded from: classes.dex */
    class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById = WXBizEntryActivity.this.findViewById(R.id.jmb);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/base/stub/WXBizEntryActivity$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/base/stub/WXBizEntryActivity$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$3 */
    class AnonymousClass3 implements qo4.i0 {

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$3$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                int i17 = WXBizEntryActivity.f88192n;
                wXBizEntryActivity.getClass();
                try {
                    Uri data = wXBizEntryActivity.getIntent().getData();
                    int iO = x8.O(data.getQueryParameter("type"), 0);
                    String queryParameter = data.getQueryParameter("appid");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    wXBizEntryActivity.Q6(queryParameter, String.format("%s://opentypewebview?wx_internal_resptype=%d&ret=%d", queryParameter, Integer.valueOf(iO), -3));
                } catch (Exception e16) {
                    m2.e("MicroMsg.WXBizEntryActivity", "launchOpenTypeWebView get url from intent failed : %s", e16.getMessage());
                }
                WXBizEntryActivity.this.finish();
            }
        }

        public AnonymousClass3() {
        }

        @Override // qo4.i0
        public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
            m2.j("MicroMsg.WXBizEntryActivity", "DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (n1Var == null || i16 == 0 || i17 == 0 || !(n1Var instanceof i1)) {
                wXBizEntryActivity.finish();
                return;
            }
            oc6 oc6VarL = ((i1) n1Var).L();
            if (oc6VarL == null || wXBizEntryActivity.isFinishing()) {
                wXBizEntryActivity.finish();
                return;
            }
            WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
            String str2 = oc6VarL.f406474g;
            String string = wXBizEntryActivity2.getString(R.string.hf8);
            boolean z17 = x8.f182599a;
            tw4.e1.D(wXBizEntryActivity2, str2 == null ? string : str2, wXBizEntryActivity.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.3.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    WXBizEntryActivity wXBizEntryActivity3 = WXBizEntryActivity.this;
                    int i172 = WXBizEntryActivity.f88192n;
                    wXBizEntryActivity3.getClass();
                    try {
                        Uri data = wXBizEntryActivity3.getIntent().getData();
                        int iO = x8.O(data.getQueryParameter("type"), 0);
                        String queryParameter = data.getQueryParameter("appid");
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        wXBizEntryActivity3.Q6(queryParameter, String.format("%s://opentypewebview?wx_internal_resptype=%d&ret=%d", queryParameter, Integer.valueOf(iO), -3));
                    } catch (Exception e16) {
                        m2.e("MicroMsg.WXBizEntryActivity", "launchOpenTypeWebView get url from intent failed : %s", e16.getMessage());
                    }
                    WXBizEntryActivity.this.finish();
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$4 */
    class AnonymousClass4 implements qo4.i0 {

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$4$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                int i17 = WXBizEntryActivity.f88192n;
                wXBizEntryActivity.getClass();
                try {
                    Uri data = wXBizEntryActivity.getIntent().getData();
                    int iO = x8.O(data.getQueryParameter("type"), 0);
                    String queryParameter = data.getQueryParameter("appid");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    wXBizEntryActivity.Q6(queryParameter, String.format("%s://openbusinesswebview?type=%d&ret=%d", queryParameter, Integer.valueOf(iO), -3));
                } catch (Exception e16) {
                    m2.e("MicroMsg.WXBizEntryActivity", "launchOpenTypeWebView get url from intent failed : %s", e16.getMessage());
                }
                WXBizEntryActivity.this.finish();
            }
        }

        public AnonymousClass4() {
        }

        @Override // qo4.i0
        public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
            m2.j("MicroMsg.WXBizEntryActivity", "DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (n1Var == null || i16 == 0 || i17 == 0 || !(n1Var instanceof i1)) {
                wXBizEntryActivity.finish();
                return;
            }
            oc6 oc6VarL = ((i1) n1Var).L();
            if (oc6VarL == null || wXBizEntryActivity.isFinishing()) {
                wXBizEntryActivity.finish();
                return;
            }
            WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
            String str2 = oc6VarL.f406474g;
            String string = wXBizEntryActivity2.getString(R.string.hf8);
            boolean z17 = x8.f182599a;
            tw4.e1.D(wXBizEntryActivity2, str2 == null ? string : str2, wXBizEntryActivity.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.4.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    WXBizEntryActivity wXBizEntryActivity3 = WXBizEntryActivity.this;
                    int i172 = WXBizEntryActivity.f88192n;
                    wXBizEntryActivity3.getClass();
                    try {
                        Uri data = wXBizEntryActivity3.getIntent().getData();
                        int iO = x8.O(data.getQueryParameter("type"), 0);
                        String queryParameter = data.getQueryParameter("appid");
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        wXBizEntryActivity3.Q6(queryParameter, String.format("%s://openbusinesswebview?type=%d&ret=%d", queryParameter, Integer.valueOf(iO), -3));
                    } catch (Exception e16) {
                        m2.e("MicroMsg.WXBizEntryActivity", "launchOpenTypeWebView get url from intent failed : %s", e16.getMessage());
                    }
                    WXBizEntryActivity.this.finish();
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$5 */
    class AnonymousClass5 implements DialogInterface.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            int i17 = WXBizEntryActivity.f88192n;
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            wXBizEntryActivity.R6("", "invalid_token", true, -1000);
            wXBizEntryActivity.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$6 */
    /* loaded from: classes.dex */
    class AnonymousClass6 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f88232d;

        /* renamed from: e */
        public final /* synthetic */ String f88233e;

        public AnonymousClass6(String str, String str2) {
            str = str;
            str = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = a3.f181960a;
            String str = str;
            String str2 = str;
            String str3 = qo4.x.f338566a;
            boolean zN = qo4.x.n(context, str2, null, 1, null, rf.a(), new byte[0], str);
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            wXBizEntryActivity.f88196h = zN;
            wXBizEntryActivity.runOnUiThread(wXBizEntryActivity.new AnonymousClass14(false));
            m2.j("MicroMsg.WXBizEntryActivity", "launchWXMiniprogram  openSdk launch wxminiprogram use translatelink cache, isJumpSuccess = " + wXBizEntryActivity.f88196h, null);
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$7 */
    class AnonymousClass7 implements qo4.i0 {

        /* renamed from: a */
        public final /* synthetic */ long f88235a;

        /* renamed from: b */
        public final /* synthetic */ int f88236b;

        /* renamed from: c */
        public final /* synthetic */ String f88237c;

        /* renamed from: d */
        public final /* synthetic */ Uri f88238d;

        /* renamed from: e */
        public final /* synthetic */ String f88239e;

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$7$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {

            /* renamed from: d */
            public final /* synthetic */ oc6 f88241d;

            public AnonymousClass1(oc6 oc6Var) {
                oc6Var = oc6Var;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                wXBizEntryActivity.R6(str, oc6Var.f406474g, wXBizEntryActivity.f88194f == 29, -3);
                WXBizEntryActivity.this.finish();
            }
        }

        public AnonymousClass7(long j16, int i16, String str, Uri uri, String str2) {
            j = j16;
            i = i16;
            str = str;
            uri = uri;
            str = str2;
        }

        @Override // qo4.i0
        public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
            String str2;
            int iO;
            String str3;
            String queryParameter;
            String str4;
            Uri uri;
            m2.j("MicroMsg.WXBizEntryActivity", "launchWXMiniprogram, DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - j);
            int i18 = WXBizEntryActivity.f88192n;
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            wXBizEntryActivity.getClass();
            if (n1Var != null && (n1Var instanceof i1)) {
                String stringExtra = wXBizEntryActivity.getIntent().getStringExtra("key_app_id");
                String stringExtra2 = wXBizEntryActivity.getIntent().getStringExtra("key_user_name");
                oc6 oc6VarL = ((i1) n1Var).L();
                String strOptString = "";
                if (oc6VarL == null || (str4 = oc6VarL.f406473f) == null || (uri = Uri.parse(str4)) == null) {
                    iO = 0;
                    str3 = "";
                    queryParameter = str3;
                } else {
                    String queryParameter2 = uri.getQueryParameter("pathType");
                    boolean z17 = x8.f182599a;
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    iO = x8.O(queryParameter2, 0);
                    String queryParameter3 = uri.getQueryParameter("invokeData");
                    if (!x8.K0(queryParameter3)) {
                        try {
                            strOptString = new lf0.g(queryParameter3).optString("token");
                        } catch (Exception unused) {
                        }
                    }
                    queryParameter = uri.getQueryParameter("ad_trace_key");
                    str3 = strOptString;
                }
                if (iCurrentTimeMillis < 0 || iCurrentTimeMillis > 3600000) {
                    iCurrentTimeMillis = 0;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18479, stringExtra, Integer.valueOf(iO), stringExtra2, str3, queryParameter, Integer.valueOf(i17), Integer.valueOf(iCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()));
            }
            int i19 = i;
            String str5 = str;
            if (n1Var == null || ((i16 == 0 && i17 == 0) || !(n1Var instanceof i1))) {
                if (i19 == 1 && !x8.K0(str5) && z16 && n1Var != null && (n1Var instanceof i1)) {
                    oc6 oc6VarL2 = ((i1) n1Var).L();
                    m2.j("MicroMsg.WXBizEntryActivity", "launchWXMiniprogram onSceneEndCallback update cache, tlCacheKey :" + str5, null);
                    if (oc6VarL2 != null && (str2 = oc6VarL2.f406473f) != null) {
                        g2.a(str5, true, str2);
                    }
                } else {
                    m2.j("MicroMsg.WXBizEntryActivity", "launchWXMiniprogram onSceneEndCallback not update cache\uff1a" + str5, null);
                }
                e0.p(6);
                wXBizEntryActivity.finish();
                return;
            }
            e0.p(7);
            oc6 oc6VarL3 = ((i1) n1Var).L();
            if (i19 != 1 || x8.K0(str5)) {
                m2.j("MicroMsg.WXBizEntryActivity", "launchWXMiniprogram  onSceneEndCallback tlCacheKey:" + str5, null);
            } else {
                g2.a(str5, false, null);
                m2.j("MicroMsg.WXBizEntryActivity", "launchWXMiniprogram  onSceneEndCallback closeWxaApp: " + str5 + ", justGetTranslateLinkResult:" + wXBizEntryActivity.f88196h, null);
                if (wXBizEntryActivity.f88196h) {
                    Uri uri2 = uri;
                    ((oc) ((b5) bv4.n0.c(b5.class))).fa(uri2.getQueryParameter("userName"), uri2.getQueryParameter("appid"), -1, false);
                }
            }
            if (oc6VarL3 == null || wXBizEntryActivity.isFinishing()) {
                wXBizEntryActivity.finish();
                return;
            }
            WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
            String str6 = oc6VarL3.f406474g;
            String string = wXBizEntryActivity2.getString(R.string.hf8);
            boolean z18 = x8.f182599a;
            tw4.e1.D(wXBizEntryActivity2, str6 == null ? string : str6, wXBizEntryActivity.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.7.1

                /* renamed from: d */
                public final /* synthetic */ oc6 f88241d;

                public AnonymousClass1(oc6 oc6VarL32) {
                    oc6Var = oc6VarL32;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                    WXBizEntryActivity wXBizEntryActivity3 = WXBizEntryActivity.this;
                    wXBizEntryActivity3.R6(str, oc6Var.f406474g, wXBizEntryActivity3.f88194f == 29, -3);
                    WXBizEntryActivity.this.finish();
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$8 */
    class AnonymousClass8 implements qo4.i0 {

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$8$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                int i17 = WXBizEntryActivity.f88192n;
                String stringExtra = wXBizEntryActivity.getIntent().getStringExtra("key_app_id");
                m2.j("MicroMsg.WXBizEntryActivity", "offlinePayBackToApp: %s", stringExtra);
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                if (mVarG == null) {
                    m2.s("MicroMsg.WXBizEntryActivity", "can not find app info", null);
                } else {
                    Bundle bundle = new Bundle();
                    JumpToOfflinePay.Resp resp = new JumpToOfflinePay.Resp();
                    resp.errCode = -3;
                    wXBizEntryActivity.S6(bundle, resp, mVarG);
                }
                WXBizEntryActivity.this.finish();
            }
        }

        public AnonymousClass8() {
        }

        @Override // qo4.i0
        public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
            m2.j("MicroMsg.WXBizEntryActivity", "offline pay, DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (n1Var == null || i16 == 0 || i17 == 0 || !(n1Var instanceof i1)) {
                wXBizEntryActivity.finish();
                return;
            }
            oc6 oc6VarL = ((i1) n1Var).L();
            if (oc6VarL == null || wXBizEntryActivity.isFinishing()) {
                wXBizEntryActivity.finish();
                return;
            }
            WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
            String str2 = oc6VarL.f406474g;
            String string = wXBizEntryActivity2.getString(R.string.hf8);
            boolean z17 = x8.f182599a;
            tw4.e1.D(wXBizEntryActivity2, str2 == null ? string : str2, wXBizEntryActivity.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.8.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                    WXBizEntryActivity wXBizEntryActivity3 = WXBizEntryActivity.this;
                    int i172 = WXBizEntryActivity.f88192n;
                    String stringExtra = wXBizEntryActivity3.getIntent().getStringExtra("key_app_id");
                    m2.j("MicroMsg.WXBizEntryActivity", "offlinePayBackToApp: %s", stringExtra);
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                    if (mVarG == null) {
                        m2.s("MicroMsg.WXBizEntryActivity", "can not find app info", null);
                    } else {
                        Bundle bundle = new Bundle();
                        JumpToOfflinePay.Resp resp = new JumpToOfflinePay.Resp();
                        resp.errCode = -3;
                        wXBizEntryActivity3.S6(bundle, resp, mVarG);
                    }
                    WXBizEntryActivity.this.finish();
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$9 */
    class AnonymousClass9 implements qo4.i0 {

        /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$9$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {

            /* renamed from: d */
            public final /* synthetic */ String f88246d;

            public AnonymousClass1(String str) {
                str = str;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                int i17 = WXBizEntryActivity.f88192n;
                String stringExtra = wXBizEntryActivity.getIntent().getStringExtra("key_app_id");
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                if (mVarG == null) {
                    m2.s("MicroMsg.WXBizEntryActivity", "getA8KeyBackToApp, can not find app info, appId = " + stringExtra, null);
                } else {
                    Bundle bundle = new Bundle();
                    WXGetA8Key.Resp resp = new WXGetA8Key.Resp();
                    resp.errStr = str;
                    resp.errCode = -3;
                    wXBizEntryActivity.S6(bundle, resp, mVarG);
                }
                WXBizEntryActivity.this.finish();
            }
        }

        public AnonymousClass9() {
        }

        @Override // qo4.i0
        public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
            boolean z17 = n1Var instanceof i1;
            WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
            if (!z17 || (i16 == 0 && i17 == 0 && x8.K0(str) && z16)) {
                wXBizEntryActivity.finish();
                return;
            }
            m2.e("MicroMsg.WXBizEntryActivity", "onSceneEndCallback, errType = %d, errCode = %d, errMsg = %s, isJumpSuccess = %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
            String str2 = ((i1) n1Var).L().f406474g;
            String string = wXBizEntryActivity.getString(R.string.hf8);
            boolean z18 = x8.f182599a;
            String str3 = str2 == null ? string : str2;
            int i18 = WXBizEntryActivity.f88192n;
            wXBizEntryActivity.runOnUiThread(wXBizEntryActivity.new AnonymousClass14(false));
            tw4.e1.D(wXBizEntryActivity, str3, wXBizEntryActivity.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.9.1

                /* renamed from: d */
                public final /* synthetic */ String f88246d;

                public AnonymousClass1(String str4) {
                    str = str4;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                    WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
                    int i172 = WXBizEntryActivity.f88192n;
                    String stringExtra = wXBizEntryActivity2.getIntent().getStringExtra("key_app_id");
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                    if (mVarG == null) {
                        m2.s("MicroMsg.WXBizEntryActivity", "getA8KeyBackToApp, can not find app info, appId = " + stringExtra, null);
                    } else {
                        Bundle bundle = new Bundle();
                        WXGetA8Key.Resp resp = new WXGetA8Key.Resp();
                        resp.errStr = str;
                        resp.errCode = -3;
                        wXBizEntryActivity2.S6(bundle, resp, mVarG);
                    }
                    WXBizEntryActivity.this.finish();
                }
            });
        }
    }

    public static void O6(WXBizEntryActivity wXBizEntryActivity, int i16, String str) {
        wXBizEntryActivity.f88197i.dead();
        String stringExtra = wXBizEntryActivity.getIntent().getStringExtra("key_app_id");
        m2.j("MicroMsg.WXBizEntryActivity", "qrCodePayBackToApp: %s, errMsg: %s", stringExtra, str);
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
        if (mVarG == null) {
            m2.s("MicroMsg.WXBizEntryActivity", "qrCodePayBackToApp can not find app info", null);
            return;
        }
        Bundle bundle = new Bundle();
        WXQRCodePay.Resp resp = new WXQRCodePay.Resp();
        resp.errCode = i16;
        resp.errStr = str;
        resp.openId = mVarG.field_openId;
        resp.transaction = e5.f181148a;
        wXBizEntryActivity.S6(bundle, resp, mVarG);
    }

    /* JADX WARN: Removed duplicated region for block: B:332:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x05cb  */
    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M6(com.tencent.mm.pluginsdk.ui.p r22, android.content.Intent r23) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 2030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.M6(com.tencent.mm.pluginsdk.ui.p, android.content.Intent):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        return true;
    }

    public final void P6(int i16) {
        Uri data;
        try {
            data = getIntent().getData();
        } catch (Exception e16) {
            m2.e("MicroMsg.WXBizEntryActivity", "get data from intent for finder task failed : %s", e16.getMessage());
            data = null;
        }
        String stringExtra = getIntent().getStringExtra("key_finder_video_path");
        String stringExtra2 = getIntent().getStringExtra("key_finder_share_video_jump_info_string");
        String stringExtra3 = getIntent().getStringExtra("key_finder_share_video_jump_info_extra_data");
        Bundle bundle = new Bundle();
        bundle.putString("key_app_id", getIntent().getStringExtra("key_app_id"));
        bundle.putString("key_finder_video_path", stringExtra);
        if (i16 == 33) {
            bundle.putString("key_finder_share_video_jump_info_string", stringExtra2);
            bundle.putString("key_finder_share_video_jump_info_extra_data", stringExtra3);
        }
        if (data != null) {
            qo4.x.f(this, data.toString(), getIntent().getIntExtra("translate_link_scene", 1), bundle, new qo4.i0() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.10

                /* renamed from: a */
                public final /* synthetic */ int f88200a;

                /* renamed from: com.tencent.mm.plugin.base.stub.WXBizEntryActivity$10$1 */
                class AnonymousClass1 implements DialogInterface.OnClickListener {
                    public AnonymousClass1() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                        WXBizEntryActivity wXBizEntryActivity3 = WXBizEntryActivity.this;
                        int i172 = i;
                        int i18 = WXBizEntryActivity.f88192n;
                        String stringExtra = wXBizEntryActivity3.getIntent().getStringExtra("key_app_id");
                        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
                        if (mVarG != null) {
                            Bundle bundle = new Bundle();
                            switch (i172) {
                                case 33:
                                    m2.j("MicroMsg.WXBizEntryActivity", "Finder share video backToApp: %s", stringExtra);
                                    WXChannelShareVideo.Resp resp = new WXChannelShareVideo.Resp();
                                    resp.errCode = -3;
                                    resp.extMsg = "{}";
                                    wXBizEntryActivity3.S6(bundle, resp, mVarG);
                                    break;
                                case 34:
                                    m2.j("MicroMsg.WXBizEntryActivity", "Finder open profile backToApp: %s", stringExtra);
                                    WXChannelOpenProfile.Resp resp2 = new WXChannelOpenProfile.Resp();
                                    resp2.errCode = -3;
                                    resp2.extMsg = "{}";
                                    wXBizEntryActivity3.S6(bundle, resp2, mVarG);
                                    break;
                                case 35:
                                    m2.j("MicroMsg.WXBizEntryActivity", "Finder open live backToApp: %s", stringExtra);
                                    WXChannelOpenLive.Resp resp3 = new WXChannelOpenLive.Resp();
                                    resp3.errCode = -3;
                                    resp3.extMsg = "{}";
                                    wXBizEntryActivity3.S6(bundle, resp3, mVarG);
                                    break;
                                case 36:
                                    m2.j("MicroMsg.WXBizEntryActivity", "Finder open feed backToApp: %s", stringExtra);
                                    WXChannelOpenFeed.Resp resp4 = new WXChannelOpenFeed.Resp();
                                    resp4.errCode = -3;
                                    resp4.extMsg = "{}";
                                    wXBizEntryActivity3.S6(bundle, resp4, mVarG);
                                    break;
                                case 39:
                                    m2.j("MicroMsg.WXBizEntryActivity", "Finder open feed backToApp: %s", stringExtra);
                                    WXChannelStartLive.Resp resp5 = new WXChannelStartLive.Resp();
                                    resp5.errCode = -3;
                                    resp5.extMsg = "{}";
                                    wXBizEntryActivity3.S6(bundle, resp5, mVarG);
                                    break;
                                case 41:
                                    m2.j("MicroMsg.WXBizEntryActivity", "Finder open event backToApp: %s", stringExtra);
                                    WXChannelOpenEvent.Resp resp6 = new WXChannelOpenEvent.Resp();
                                    resp6.errCode = -3;
                                    resp6.extMsg = "";
                                    wXBizEntryActivity3.S6(bundle, resp6, mVarG);
                                    break;
                                case 42:
                                    m2.j("MicroMsg.WXBizEntryActivity", "Finder bind backToApp: %s", stringExtra);
                                    WXChannelBind.Resp resp7 = new WXChannelBind.Resp();
                                    resp7.errCode = -3;
                                    wXBizEntryActivity3.S6(bundle, resp7, mVarG);
                                    break;
                            }
                        } else {
                            m2.s("MicroMsg.WXBizEntryActivity", "can not find app info", null);
                        }
                        WXBizEntryActivity.this.finish();
                    }
                }

                public AnonymousClass10(int i162) {
                    i = i162;
                }

                @Override // qo4.i0
                public void b(int i162, int i17, String str, n1 n1Var, boolean z16) {
                    m2.j("MicroMsg.WXBizEntryActivity", "handleFinderTask, type = %d, DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i), Integer.valueOf(i162), Integer.valueOf(i17), str, Boolean.valueOf(z16));
                    WXBizEntryActivity wXBizEntryActivity = WXBizEntryActivity.this;
                    if (i162 == 0 || i17 == 0 || !(n1Var instanceof i1)) {
                        wXBizEntryActivity.finish();
                        return;
                    }
                    e0.p(7);
                    oc6 oc6VarL = ((i1) n1Var).L();
                    if (oc6VarL == null || wXBizEntryActivity.isFinishing()) {
                        wXBizEntryActivity.finish();
                        return;
                    }
                    WXBizEntryActivity wXBizEntryActivity2 = WXBizEntryActivity.this;
                    String str2 = oc6VarL.f406474g;
                    String string = wXBizEntryActivity2.getString(R.string.hf8);
                    boolean z17 = x8.f182599a;
                    tw4.e1.D(wXBizEntryActivity2, str2 == null ? string : str2, wXBizEntryActivity.getString(R.string.yv), wXBizEntryActivity.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.10.1
                        public AnonymousClass1() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i1622) {
                            AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                            WXBizEntryActivity wXBizEntryActivity3 = WXBizEntryActivity.this;
                            int i172 = i;
                            int i18 = WXBizEntryActivity.f88192n;
                            String stringExtra4 = wXBizEntryActivity3.getIntent().getStringExtra("key_app_id");
                            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                            com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra4);
                            if (mVarG != null) {
                                Bundle bundle2 = new Bundle();
                                switch (i172) {
                                    case 33:
                                        m2.j("MicroMsg.WXBizEntryActivity", "Finder share video backToApp: %s", stringExtra4);
                                        WXChannelShareVideo.Resp resp = new WXChannelShareVideo.Resp();
                                        resp.errCode = -3;
                                        resp.extMsg = "{}";
                                        wXBizEntryActivity3.S6(bundle2, resp, mVarG);
                                        break;
                                    case 34:
                                        m2.j("MicroMsg.WXBizEntryActivity", "Finder open profile backToApp: %s", stringExtra4);
                                        WXChannelOpenProfile.Resp resp2 = new WXChannelOpenProfile.Resp();
                                        resp2.errCode = -3;
                                        resp2.extMsg = "{}";
                                        wXBizEntryActivity3.S6(bundle2, resp2, mVarG);
                                        break;
                                    case 35:
                                        m2.j("MicroMsg.WXBizEntryActivity", "Finder open live backToApp: %s", stringExtra4);
                                        WXChannelOpenLive.Resp resp3 = new WXChannelOpenLive.Resp();
                                        resp3.errCode = -3;
                                        resp3.extMsg = "{}";
                                        wXBizEntryActivity3.S6(bundle2, resp3, mVarG);
                                        break;
                                    case 36:
                                        m2.j("MicroMsg.WXBizEntryActivity", "Finder open feed backToApp: %s", stringExtra4);
                                        WXChannelOpenFeed.Resp resp4 = new WXChannelOpenFeed.Resp();
                                        resp4.errCode = -3;
                                        resp4.extMsg = "{}";
                                        wXBizEntryActivity3.S6(bundle2, resp4, mVarG);
                                        break;
                                    case 39:
                                        m2.j("MicroMsg.WXBizEntryActivity", "Finder open feed backToApp: %s", stringExtra4);
                                        WXChannelStartLive.Resp resp5 = new WXChannelStartLive.Resp();
                                        resp5.errCode = -3;
                                        resp5.extMsg = "{}";
                                        wXBizEntryActivity3.S6(bundle2, resp5, mVarG);
                                        break;
                                    case 41:
                                        m2.j("MicroMsg.WXBizEntryActivity", "Finder open event backToApp: %s", stringExtra4);
                                        WXChannelOpenEvent.Resp resp6 = new WXChannelOpenEvent.Resp();
                                        resp6.errCode = -3;
                                        resp6.extMsg = "";
                                        wXBizEntryActivity3.S6(bundle2, resp6, mVarG);
                                        break;
                                    case 42:
                                        m2.j("MicroMsg.WXBizEntryActivity", "Finder bind backToApp: %s", stringExtra4);
                                        WXChannelBind.Resp resp7 = new WXChannelBind.Resp();
                                        resp7.errCode = -3;
                                        wXBizEntryActivity3.S6(bundle2, resp7, mVarG);
                                        break;
                                }
                            } else {
                                m2.s("MicroMsg.WXBizEntryActivity", "can not find app info", null);
                            }
                            WXBizEntryActivity.this.finish();
                        }
                    });
                }
            }, getIntent().getStringExtra("key_package_name"), getIntent().getStringExtra("key_package_signature"));
        }
    }

    public final void Q6(String str, String str2) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG == null) {
            return;
        }
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = str2;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = str2;
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ma(a3.f181960a, mVarG.field_appId, wXMediaMessage, 2, null, null);
    }

    public final void R6(String str, String str2, boolean z16, int i16) {
        com.tencent.mm.pluginsdk.model.app.m mVarG;
        BaseResp resp;
        String stringExtra = getIntent().getStringExtra("key_app_id");
        try {
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
            mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
        } catch (Exception e16) {
            m2.n("MicroMsg.WXBizEntryActivity", e16, "getAppInfo", new Object[0]);
            mVarG = null;
        }
        if (mVarG == null) {
            m2.e("MicroMsg.WXBizEntryActivity", "launchMiniProgramBackToApp info is null", null);
            return;
        }
        Bundle bundle = new Bundle();
        if (z16) {
            resp = new WXLaunchMiniProgramWithToken.Resp(bundle);
        } else {
            WXLaunchMiniProgram.Resp resp2 = new WXLaunchMiniProgram.Resp(bundle);
            boolean z17 = x8.f182599a;
            if (str == null) {
                str = "{}";
            }
            resp2.extMsg = str;
            resp = resp2;
        }
        resp.errStr = str2;
        resp.openId = mVarG.field_openId;
        resp.errCode = i16;
        S6(bundle, resp, mVarG);
    }

    public final void S6(Bundle bundle, BaseResp baseResp, com.tencent.mm.pluginsdk.model.app.m mVar) {
        baseResp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = mVar.field_packageName;
        args.bundle = bundle;
        k1.g(bundle);
        k1.h(bundle);
        args.flags = 268435456;
        MMessageActV2.send(a3.f181960a, args);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0054, code lost:
    
        r0 = r1.numActivities;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0056, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0057, code lost:
    
        if (r0 > 1) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0065 A[EDGE_INSN: B:76:0x0065->B:69:0x0065 BREAK  A[LOOP:0: B:56:0x0039->B:80:0x0039]] */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void finish() {
        /*
            r5 = this;
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "finish stack:%s"
            java.lang.String r2 = "MicroMsg.WXBizEntryActivity"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            boolean r0 = r5.isTaskRoot()
            if (r0 != 0) goto L1b
            goto L65
        L1b:
            java.lang.Object r0 = u3.j.f369215a
            java.lang.Class<android.app.ActivityManager> r0 = android.app.ActivityManager.class
            java.lang.Object r0 = u3.f.b(r5, r0)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            if (r0 != 0) goto L28
            goto L65
        L28:
            java.util.List r0 = r0.getAppTasks()
            if (r0 == 0) goto L65
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L35
            goto L65
        L35:
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L5a
        L39:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L65
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L5a
            android.app.ActivityManager$AppTask r1 = (android.app.ActivityManager.AppTask) r1     // Catch: java.lang.Throwable -> L5a
            android.app.ActivityManager$RecentTaskInfo r1 = r1.getTaskInfo()     // Catch: java.lang.Throwable -> L5a
            if (r1 != 0) goto L4c
            goto L39
        L4c:
            int r3 = r1.id     // Catch: java.lang.Throwable -> L5a
            int r4 = r5.getTaskId()     // Catch: java.lang.Throwable -> L5a
            if (r3 != r4) goto L39
            int r0 = r1.numActivities     // Catch: java.lang.Throwable -> L5a
            r1 = 1
            if (r0 > r1) goto L65
            goto L66
        L5a:
            r0 = move-exception
            java.lang.String r1 = "shouldRemoveTaskOnFinish check task get exception %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.e(r2, r1, r0)
        L65:
            r1 = 0
        L66:
            if (r1 == 0) goto L6c
            super.finishAndRemoveTask()
            goto L6f
        L6c:
            super.finish()
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXBizEntryActivity.finish():void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.l1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void hideAllManagedDialogs() {
        super.hideAllManagedDialogs();
        runOnUiThread(new AnonymousClass14(false));
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f88195g = e0.l(getIntent());
        if (j1.b().n() && !rg0.m.s()) {
            Intent intent = getIntent();
            synchronized (e0.class) {
                if (e0.k()) {
                    long longExtra = intent.getLongExtra("__BIZ_ENTRY_ENTER_ID", 0L);
                    if (longExtra != 0) {
                        ((HashSet) e0.f88314c).add(Long.valueOf(longExtra));
                        if (c2.i(e0.f88313b, "__BIZ_ENTRY_ENTER_ID", 0L) == longExtra) {
                            synchronized (e0.class) {
                                e0.f88313b = null;
                            }
                        }
                    }
                    m2.j("MicroMsg.WXBizLogic", "Safe Launch WXBizEntry addToConsumedSet %d", Long.valueOf(longExtra));
                }
            }
        }
        setTheme(R.style.m3);
        super.onCreate(bundle);
        m2.j("MicroMsg.WXBizEntryActivity", "onCreate", null);
        if (e0.k()) {
            boolean booleanExtra = getIntent().getBooleanExtra("__BIZ_ENTRY_FROM_RETRY", false);
            if (this.f88195g) {
                e0.p(booleanExtra ? 32 : 33);
                m2.j("MicroMsg.WXBizEntryActivity", "Safe Launch WXBizEntry isInConsumedSet finished", null);
                finish();
                return;
            }
            e0.p(booleanExtra ? 34 : 35);
        }
        setTitleVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        supportRequestWindowFeature(9);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.WXBizEntryActivity", "onDestroy()", null);
        super.onDestroy();
        this.f88197i.dead();
        IListener iListener = this.f88193e;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m2.j("MicroMsg.WXBizEntryActivity", "onNewIntent", null);
        this.f88198m = false;
        IListener iListener = this.f88193e;
        if (iListener != null) {
            iListener.dead();
            this.f88193e = null;
        }
        runOnUiThread(new AnonymousClass14(true));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.WXBizEntryActivity", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.WXBizEntryActivity", "onResume, mDoFinishOnNextResume[%b]", Boolean.valueOf(this.f88198m));
        if (this.f88198m) {
            finish();
        }
    }
}
