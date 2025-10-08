package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.autogen.mmdata.rpt.GameLifeSessionStruct;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostPendingUI;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.repairer.config.chatting.RepairerConfigC2CLiveAlbumAutoEnableConfig;
import com.tencent.mm.repairer.config.chatting.RepairerConfigC2CLiveImageSend;
import com.tencent.mm.repairer.config.chatting.RepairerConfigDragSelectPic;
import com.tencent.mm.ui.chatting.component.ug;
import com.tencent.mm.ui.chatting.component.wi;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.v00;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class p4 implements com.tencent.mm.pluginsdk.ui.chat.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f189835a;

    public p4(d4 d4Var) {
        this.f189835a = d4Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void C() {
        nt0.n8.b().q().w(81, Boolean.FALSE);
        d4 d4Var = this.f189835a;
        if (com.tencent.mm.sdk.platformtools.w4.s(d4Var.f188446j.g())) {
            d4Var.w();
        } else {
            wv0.i.b(d4Var.f188446j.g(), R.string.f46471wu, null);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void a() {
        oq4.l.j(this.f189835a.f188446j.g(), "subapp", ".ui.openapi.AddAppUI", new Intent(), null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void b() {
        HashSet hashSetC;
        com.tencent.mm.ui.chatting.component.l0 l0Var = (com.tencent.mm.ui.chatting.component.l0) ((hx4.i) this.f189835a.f188446j.f315255c.a(hx4.i.class));
        l0Var.getClass();
        Intent intent = new Intent(l0Var.f186947d.f315264l.getContext(), (Class<?>) MvvmContactListUI.class);
        if (com.tencent.mm.storage.d3.d4(l0Var.f186947d.v()) || com.tencent.mm.storage.d3.h4(l0Var.f186947d.v())) {
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193831g, 1, TPMediaCodecProfileLevel.HEVCMainTierLevel62));
        } else {
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193831g, 1, 2048, TPMediaCodecProfileLevel.HEVCMainTierLevel62));
        }
        intent.putExtra("list_type", 4);
        intent.putExtra("received_card_name", l0Var.f186947d.v());
        ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).getClass();
        if (pg.a.b("clicfg_chatbot_hide_card_list", 0) == 0) {
            hashSetC = nt0.b2.g();
            hashSetC.add(nt0.w1.s());
            hashSetC.add("weixin");
        } else {
            hashSetC = com.tencent.mm.ui.contact.h5.c();
        }
        hashSetC.add(l0Var.f186947d.v());
        intent.putExtra("block_contact", com.tencent.mm.sdk.platformtools.x8.J1(hashSetC, ","));
        intent.putExtra("titile", l0Var.f186947d.q().getString(R.string.f45901fx));
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 16);
        d05.j0.a(intent, lx4.i.class);
        d05.j0.a(intent, b35.g1.class);
        d05.j0.a(intent, b35.i.class);
        d05.j0.a(intent, d35.s3.class);
        d05.j0.a(intent, d35.j4.class);
        d05.j0.a(intent, d35.s.class);
        d05.j0.a(intent, d35.f3.class);
        d05.j0.a(intent, d35.l3.class);
        d05.j0.a(intent, d35.w2.class);
        d05.j0.a(intent, d35.l2.class);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        d05.j0.a(intent, g10.g.class);
        intent.putExtra("ForwardParams_ForwardByUIC", true);
        ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
        Activity context = l0Var.f186947d.f315264l.getContext();
        ((b45.d0) b0Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/transmit/ForwardFeatureService", "startActivityAnimationPushIn", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/transmit/ForwardFeatureService", "startActivityAnimationPushIn", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.p4.c():void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void d(int i16) {
        int i17;
        d4 d4Var = this.f189835a;
        if (i16 == 0) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Activity activityG = d4Var.f188446j.g();
            ((g70.f) jVar).getClass();
            boolean zA = pp4.u.a(activityG, "android.permission.CAMERA", 20, "", "");
            Boolean boolValueOf = Boolean.valueOf(zA);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "summerper checkPermission checkcamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), d4Var.f188446j.g());
            if (zA && d4Var.v()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10923, 1, "", 3, d4Var.E());
                return;
            }
            return;
        }
        if (i16 != 1) {
            return;
        }
        String string = d4Var.f188446j.g().getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getString("gallery", "1");
        com.tencent.mm.plugin.report.service.f0.a(19);
        boolean zEqualsIgnoreCase = string.equalsIgnoreCase("0");
        nx4.c cVar = d4Var.f188446j;
        if (zEqualsIgnoreCase) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            BaseChattingUIFragment baseChattingUIFragment = cVar.f315264l;
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.f(baseChattingUIFragment, 200, 1, 0, 1, "", "", null);
        } else {
            String strR = cVar.r();
            String strV = cVar.v();
            Intent intent = new Intent();
            if (cVar.B()) {
                intent.putExtra("gallery_report_tag", 20);
            } else {
                intent.putExtra("gallery_report_tag", 21);
            }
            if (com.tencent.mm.storage.d3.T3(strV)) {
                intent.putExtra("album_business_tag", "album_business_byp");
            }
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_c2c_img_use_start_activity_for_result, false)) {
                i17 = 217;
            } else {
                String sessionId = String.valueOf(System.currentTimeMillis());
                intent.putExtra("album_query_session_id", sessionId);
                ug ugVar = (ug) ((hx4.m1) cVar.f315255c.a(hx4.m1.class));
                ugVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendImgComponent", "registerAlbumCallback %s", sessionId);
                at2.b bVar = at2.b.f9109a;
                kotlin.jvm.internal.o.g(sessionId, "sessionId");
                HashMap map = at2.b.f9110b;
                map.put(sessionId, new WeakReference(ugVar));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumResultDispatcher", "registerCallback: count " + map.size(), null);
                i17 = -1;
            }
            int i18 = i17;
            wn4.b quoteSendExtCommonInfo = d4Var.f188437a.getQuoteSendExtCommonInfo();
            if (quoteSendExtCommonInfo != null) {
                m45.d.b(intent, "key_quote_extcommon", quoteSendExtCommonInfo, new m45.h());
            }
            if (d4Var.f188445i && d4.f188436v) {
                if (com.tencent.mm.storage.d3.B4(strV) || com.tencent.mm.storage.d3.A4(strV) || com.tencent.mm.storage.d3.d4(strV)) {
                    if (qy1.d.g().c(new RepairerConfigDragSelectPic()) == 1) {
                        d05.j0.a(intent, rt2.h.class);
                    }
                    boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigC2CLiveImageSend()) == 1;
                    boolean z18 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigC2CLiveAlbumAutoEnableConfig()) == 1;
                    if (z17) {
                        intent.putExtra("Gallery_LivePhoto_Need_Query", true);
                        intent.putExtra("Gallery_LivePhoto_Auto_Enable", z18);
                    }
                    j70.o oVar2 = (j70.o) bv4.n0.c(j70.o.class);
                    BaseChattingUIFragment baseChattingUIFragment2 = cVar.f315264l;
                    int iYa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_c2c_video_gallery_select_limit, v55.y.RepairerConfig_Media_C2CGallerySelectLimit_Int, 9);
                    ((i70.e) oVar2).getClass();
                    com.tencent.mm.pluginsdk.ui.tools.g7.f(baseChattingUIFragment2, i18, iYa, 3, 3, strR, strV, intent);
                } else {
                    j70.o oVar3 = (j70.o) bv4.n0.c(j70.o.class);
                    BaseChattingUIFragment baseChattingUIFragment3 = cVar.f315264l;
                    ((i70.e) oVar3).getClass();
                    com.tencent.mm.pluginsdk.ui.tools.g7.f(baseChattingUIFragment3, i18, 9, 3, 3, strR, strV, intent);
                }
            } else if (com.tencent.mm.storage.d3.z3(strV)) {
                j70.o oVar4 = (j70.o) bv4.n0.c(j70.o.class);
                BaseChattingUIFragment baseChattingUIFragment4 = cVar.f315264l;
                ((i70.e) oVar4).getClass();
                com.tencent.mm.pluginsdk.ui.tools.g7.f(baseChattingUIFragment4, i18, 9, 12, 1, strR, strV, intent);
            } else {
                j70.o oVar5 = (j70.o) bv4.n0.c(j70.o.class);
                BaseChattingUIFragment baseChattingUIFragment5 = cVar.f315264l;
                ((i70.e) oVar5).getClass();
                com.tencent.mm.pluginsdk.ui.tools.g7.f(baseChattingUIFragment5, i18, 9, 3, 1, strR, strV, intent);
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 2, 1);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void e() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14523, 0);
        this.f189835a.z();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void f() {
        ((com.tencent.mm.ui.chatting.component.pb) ((hx4.p0) this.f189835a.f188446j.f315255c.a(hx4.p0.class))).m0(true);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void g(com.tencent.mm.pluginsdk.model.app.m mVar) {
        ee4.a aVar;
        com.tencent.mm.ui.chatting.component.f fVar = (com.tencent.mm.ui.chatting.component.f) ((hx4.b) this.f189835a.f188446j.f315255c.a(hx4.b.class));
        fVar.getClass();
        if (mVar == null) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "onAppSelected, info is null, %s", new com.tencent.mm.sdk.platformtools.c4());
            return;
        }
        ht4.e0 e0Var = com.tencent.mm.pluginsdk.model.app.m.Y1;
        if ("wxce6f23b478a3a2a2".equals(mVar.field_appId) && (aVar = fVar.f187353e) != null) {
            aVar.a(2, fVar.f186947d.s().h1());
        }
        if (!mVar.O0()) {
            if (mVar.field_status == 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "onAppSeleted fail, app is in blacklist, packageName = " + mVar.field_packageName, null);
                return;
            } else {
                if (fVar.f187354f.c(mVar.field_packageName, mVar.field_openId) || mVar.field_status != 5 || com.tencent.mm.sdk.platformtools.x8.K0(mVar.S)) {
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("rawUrl", mVar.S);
                oq4.l.j(fVar.f186947d.g(), "webview", ".ui.tools.WebViewUI", intent, null);
                return;
            }
        }
        if (!mVar.O0()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "serviceAppSelect not service app", null);
            return;
        }
        if (fVar.f186947d.s() == null || com.tencent.mm.sdk.platformtools.x8.K0(fVar.f186947d.s().h1())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "serviceAppSelect talker is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.AppMsgComponent", "serviceApp, jumpType[%d], package[%s], appid[%s]", Integer.valueOf(mVar.f250673q1), mVar.field_packageName, mVar.field_appId);
        if (mVar.f250673q1 == 2 && !com.tencent.mm.sdk.platformtools.x8.K0(mVar.f250671p1)) {
            fVar.j0(mVar);
            return;
        }
        int i16 = mVar.f250673q1;
        if (i16 != 3) {
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.AppMsgComponent", "JUMP NATIVE ForwardUrl[%s]", mVar.f250671p1);
                ((com.tencent.mm.app.plugin.j) qo4.x1.a()).c(fVar.f186947d.f315264l.getContext(), mVar.f250671p1, false, new com.tencent.mm.ui.chatting.component.e(fVar));
                return;
            }
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(mVar.field_openId)) {
            com.tencent.mm.pluginsdk.model.app.l5.ya().b(mVar.field_appId);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "JUMP 3RD APP fail, openId is null, go get it", null);
        } else {
            if (fVar.f187354f == null || com.tencent.mm.sdk.platformtools.x8.K0(mVar.field_packageName)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.AppMsgComponent", "JUMP 3RD APP fail", null);
                fVar.j0(mVar);
                return;
            }
            boolean zC = fVar.f187354f.c(mVar.field_packageName, mVar.field_openId);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.AppMsgComponent", "JUMP 3RD APP success[%s]", Boolean.valueOf(zC));
            if (zC) {
                return;
            }
            fVar.j0(mVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004c  */
    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            r7 = this;
            com.tencent.mm.ui.chatting.d4 r0 = r7.f189835a
            nx4.c r0 = r0.f188446j
            com.tencent.mm.ui.chatting.manager.i r0 = r0.f315255c
            java.lang.Class<hx4.u0> r1 = hx4.u0.class
            ym.e r0 = r0.a(r1)
            hx4.u0 r0 = (hx4.u0) r0
            com.tencent.mm.ui.chatting.component.sd r0 = (com.tencent.mm.ui.chatting.component.sd) r0
            nx4.c r1 = r0.f186947d
            java.lang.String r1 = r1.v()
            boolean r1 = com.tencent.mm.storage.d3.d4(r1)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L2e
            nx4.c r1 = r0.f186947d
            com.tencent.mm.storage.d3 r1 = r1.s()
            java.lang.String r1 = r1.h1()
            boolean r1 = com.tencent.mm.storage.d3.h4(r1)
            if (r1 == 0) goto L4c
        L2e:
            java.lang.Class<mx0.b0> r1 = mx0.b0.class
            bv4.m r1 = bv4.n0.c(r1)
            mx0.b0 r1 = (mx0.b0) r1
            nx4.c r4 = r0.f186947d
            com.tencent.mm.storage.d3 r4 = r4.s()
            java.lang.String r4 = r4.V0()
            ox0.i2 r1 = (ox0.i2) r1
            int r1 = r1.Ia(r4, r3)
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            if (r1 != 0) goto L4c
            r1 = r2
            goto L4d
        L4c:
            r1 = r3
        L4d:
            nx4.c r4 = r0.f186947d
            com.tencent.mm.storage.d3 r4 = r4.s()
            java.lang.String r4 = r4.h1()
            boolean r4 = nt0.b2.C(r4)
            if (r4 == 0) goto L67
            int r4 = nt0.w1.e()
            r4 = r4 & 8
            if (r4 == 0) goto L67
            r4 = r2
            goto L68
        L67:
            r4 = r3
        L68:
            com.tencent.mm.ui.widget.dialog.i1 r5 = new com.tencent.mm.ui.widget.dialog.i1
            nx4.c r6 = r0.f186947d
            android.app.Activity r6 = r6.g()
            r5.<init>(r6, r2, r3)
            com.tencent.mm.ui.chatting.component.od r2 = new com.tencent.mm.ui.chatting.component.od
            r2.<init>(r0, r4, r1)
            r5.f198461i = r2
            com.tencent.mm.ui.chatting.component.pd r1 = new com.tencent.mm.ui.chatting.component.pd
            r1.<init>(r0)
            r5.f198469q = r1
            r5.u()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.p4.h():void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void i() {
        Intent intent = new Intent();
        intent.putExtra("enterprise_scene", 4);
        d4 d4Var = this.f189835a;
        intent.putExtra("enterprise_biz_name", d4Var.E());
        intent.putExtra("biz_chat_chat_id", ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) d4Var.f188446j.f315255c.a(hx4.g.class))).o0());
        oq4.l.j(d4Var.f188446j.g(), "brandservice", ".ui.EnterpriseBizContactPlainListUI", intent, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void j(int i16, long j16) {
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        d4 d4Var = this.f189835a;
        if (zIsTeenMode) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "exit in teen mode", null);
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(d4Var.f188446j.g());
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "gotoRoomLiveEntrance", null);
        zb5.c0 c0Var = (zb5.c0) bv4.n0.c(zb5.c0.class);
        Activity context = d4Var.f188446j.g();
        String strV = d4Var.f188446j.v();
        v52.u0 u0Var = (v52.u0) c0Var;
        u0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = u0Var.f378668e;
        String str = u0Var.f378667d;
        if (z16 || FinderLivePostPendingUI.f103601t) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startChatroomLive startingLive:" + u0Var.f378668e + ", isPendingPost:" + FinderLivePostPendingUI.f103601t, null);
            return;
        }
        u0Var.f378668e = true;
        Intent intent = new Intent();
        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", i16);
        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", j16);
        intent.putExtra("ENTER_SCENE", 2);
        intent.putExtra("KEY_FROM_CHAT_ROOM_ID", strV);
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_START_ONLY_FROM_CHATROOM_VISIBLE_INT_SYNC, -1);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        com.tencent.mm.sdk.platformtools.m2.j(str, "lastLiveStartOnlyFromChatRoomVisibleTag:" + iIntValue, null);
        if (iIntValue < 0) {
            intent.putExtra("KEY_WHITE_LIST_MODE_UNSELECT", true);
        } else if (iIntValue > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(strV);
            intent.putExtra("KEY_WHITE_ROOM_LIST", arrayList);
            intent.putExtra("KEY_WHITE_LIST_MODE", 2);
        } else {
            intent.putExtra("KEY_WHITE_LIST_MODE", 0);
        }
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.pa.t5((dz0.pa) mVarC, context, intent, 0L, null, 0, 0, false, 124, null);
        intent.setClass(context, FinderLivePostPendingUI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/FinderChatroomLiveFeatureService", "startChatroomLive", "(Landroid/content/Context;Ljava/lang/String;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/live/FinderChatroomLiveFeatureService", "startChatroomLive", "(Landroid/content/Context;Ljava/lang/String;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        u0Var.f378668e = false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void k() throws ClassNotFoundException {
        Intent intent = new Intent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.valueOf(3));
        yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
        d4 d4Var = this.f189835a;
        String strH1 = d4Var.f188440d.h1();
        ((xt.o) u2Var).getClass();
        if (bu0.z.f(strH1)) {
            arrayList.add(String.valueOf(4));
            arrayList.add(String.valueOf(7));
            arrayList.add(String.valueOf(21));
            arrayList.add(String.valueOf(32));
            arrayList.add(String.valueOf(33));
            arrayList.add(String.valueOf(9));
            arrayList.add(String.valueOf(10));
            arrayList.add(String.valueOf(11));
            arrayList.add(String.valueOf(12));
            arrayList.add(String.valueOf(13));
            arrayList.add(String.valueOf(15));
            arrayList.add(String.valueOf(16));
            arrayList.add(String.valueOf(17));
            arrayList.add(String.valueOf(18));
        } else if (com.tencent.mm.storage.d3.g4(d4Var.f188440d.h1())) {
            arrayList.add(String.valueOf(5));
            arrayList.add(String.valueOf(7));
            arrayList.add(String.valueOf(14));
            arrayList.add(String.valueOf(18));
            arrayList.add(String.valueOf(4));
            arrayList.add(String.valueOf(9));
            arrayList.add(String.valueOf(10));
            arrayList.add(String.valueOf(11));
            arrayList.add(String.valueOf(12));
            arrayList.add(String.valueOf(15));
            arrayList.add(String.valueOf(13));
            arrayList.add(String.valueOf(16));
            arrayList.add(String.valueOf(17));
            arrayList.add(String.valueOf(19));
            arrayList.add(String.valueOf(20));
        }
        intent.putExtra("key_to_user", d4Var.f188440d.h1());
        intent.putExtra("key_fav_item_id", TextUtils.join(",", arrayList));
        zz.u uVar = (zz.u) bv4.n0.c(zz.u.class);
        Activity activityG = d4Var.f188446j.g();
        ((yz.q) uVar).getClass();
        vz1.o1.C0(activityG, ".ui.FavSelectUI", intent, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14103, 1, com.tencent.mm.sdk.platformtools.z.f182620e);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void l() {
        vj.z zVar = new vj.z();
        zVar.f383100g = 17L;
        zVar.f383170a = 13;
        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingFooterEventImpl", "unable to get emoticon liteapp feature service", null);
        } else {
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(this.f189835a.f188446j.g(), zVar);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12065, 4);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void m(int i16) {
        d4 d4Var = this.f189835a;
        if (gp.b.g(d4Var.f188446j.g()) || gp.b.C(d4Var.f188446j.g()) || gp.b.v(d4Var.f188446j.g()) || gp.b.z(d4Var.f188446j.g()) || gp.b.e(d4Var.f188446j.g())) {
            return;
        }
        d4Var.A(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void n() {
        d4 d4Var = this.f189835a;
        if (d4Var.f188443g) {
            Intent intent = new Intent();
            intent.putExtra("enter_scene", 1);
            intent.putExtra("chatroom_name", d4Var.E());
            oq4.l.j(d4Var.f188446j.g(), "aa", ".ui.LaunchAAUI", intent, null);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void o() {
        d4 d4Var = this.f189835a;
        if (gp.b.v(d4Var.f188446j.g())) {
            return;
        }
        gp.b.s(d4Var.f188446j.g());
        if (gp.b.e(d4Var.f188446j.g())) {
            return;
        }
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        String strE = d4Var.E();
        v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
        if (strE.equals(v00Var.f214314d) || !(v00Var.f214312b || v00Var.f214313c)) {
            d4Var.x();
        } else {
            co.a.makeText(d4Var.f188446j.g(), v00Var.f214311a ? R.string.aqg : R.string.aqh, 0).show();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "voip is running, can't do this", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0224  */
    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.p4.p():void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void q() throws JSONException {
        char c16;
        vv2.v2 v2Var;
        vv2.x2 x2Var;
        vv2.r3 r3Var;
        String strA;
        cw2.k kVar = (cw2.k) bv4.n0.c(cw2.k.class);
        d4 d4Var = this.f189835a;
        Activity context = d4Var.f188446j.g();
        String sessionId = d4Var.E();
        ((cw2.m0) kVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        com.tencent.mm.sdk.platformtools.m2.j("GameLife.PluginGameLife", "enterSendGift sessionId[%s]", sessionId);
        ow2.e eVar = (ow2.e) ((ow2.h) ((dw2.e0) bv4.n0.c(dw2.e0.class))).da(sessionId);
        hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(eVar.y0());
        hw2.m mVarGa2 = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(eVar.E0());
        if (mVarGa != null && mVarGa2 != null) {
            long j16 = mVarGa.field_accountType;
            String strY0 = mVarGa.y0();
            long j17 = mVarGa2.field_accountType;
            String strY02 = mVarGa2.y0();
            GameLifeSessionStruct gameLifeSessionStruct = new GameLifeSessionStruct();
            gameLifeSessionStruct.f55504d = 3L;
            gameLifeSessionStruct.f55505e = 302L;
            gameLifeSessionStruct.f55506f = 2L;
            gameLifeSessionStruct.f55507g = 2L;
            gameLifeSessionStruct.f55508h = 301L;
            gameLifeSessionStruct.f55516p = gameLifeSessionStruct.b("SessionId", sessionId, true);
            gameLifeSessionStruct.f55511k = j16;
            gameLifeSessionStruct.f55512l = gameLifeSessionStruct.b("from_username", strY0, true);
            gameLifeSessionStruct.f55513m = j17;
            gameLifeSessionStruct.f55514n = gameLifeSessionStruct.b("to_username", strY02, true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ser_name", 4L);
            gameLifeSessionStruct.p(URLEncoder.encode(jSONObject.toString()));
            gameLifeSessionStruct.k();
        }
        vt2.l1 l1Var = (vt2.l1) bv4.n0.c(vt2.l1.class);
        String strY03 = eVar.y0();
        String strE0 = eVar.E0();
        ((com.tencent.mm.plugin.game.p0) l1Var).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameExternalService", "fromUsername:%s, toUsername:%s", strY03, strE0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strY03) || com.tencent.mm.sdk.platformtools.x8.K0(strE0)) {
            c16 = '\uffff';
        } else {
            vv2.l1 l1VarI = com.tencent.mm.plugin.game.commlib.i.i();
            if (l1VarI == null || (v2Var = l1VarI.f386576h) == null || (x2Var = v2Var.f386837d) == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameExternalService", "no Gift info", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameExternalService", "GiftEntranceType:%d", Integer.valueOf(x2Var.f386882d));
                vv2.x2 x2Var2 = l1VarI.f386576h.f386837d;
                int i16 = x2Var2.f386882d;
                if (i16 != 1) {
                    if (i16 == 2 && (r3Var = x2Var2.f386884f) != null && !com.tencent.mm.sdk.platformtools.x8.K0(r3Var.f386718d)) {
                        String str = l1VarI.f386576h.f386837d.f386884f.f386719e;
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            strA = "?from_username=" + URLEncoder.encode(strY03) + "&to_username=" + URLEncoder.encode(strE0);
                        } else {
                            HashMap map = new HashMap();
                            map.put("from_username", strY03);
                            map.put("to_username", strE0);
                            strA = aw2.f.a(str, map);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameExternalService", "Gift Weapp, AppId:%s, Path:%s", l1VarI.f386576h.f386837d.f386884f.f386718d, strA);
                        vv2.r3 r3Var2 = l1VarI.f386576h.f386837d.f386884f;
                        aw2.f.w(context, r3Var2.f386718d, strA, r3Var2.f386720f);
                        c16 = 'G';
                    }
                } else if (!com.tencent.mm.sdk.platformtools.x8.K0(x2Var2.f386883e)) {
                    HashMap map2 = new HashMap();
                    map2.put("from_username", strY03);
                    map2.put("to_username", strE0);
                    String strA2 = aw2.f.a(l1VarI.f386576h.f386837d.f386883e, map2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameExternalService", "Gift jumpUrl:%s", strA2);
                    aw2.f.u(context, strA2);
                    c16 = '(';
                }
            }
            c16 = '\uffff';
        }
        if (mVarGa == null || mVarGa2 == null) {
            return;
        }
        com.tencent.mm.game.report.d dVar = com.tencent.mm.game.report.e.f64196a;
        if (c16 == '(') {
            dVar.b(sessionId, mVarGa.field_accountType, mVarGa.y0(), mVarGa2.field_accountType, mVarGa2.y0(), 40L, 4L);
        } else {
            dVar.b(sessionId, mVarGa.field_accountType, mVarGa.y0(), mVarGa2.field_accountType, mVarGa2.y0(), 71L, 4L);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void r() throws Resources.NotFoundException {
        d4 d4Var = this.f189835a;
        if (gp.b.C(d4Var.f188446j.g())) {
            return;
        }
        nx4.c cVar = d4Var.f188446j;
        if (gp.b.v(cVar.g()) || gp.b.e(cVar.g())) {
            return;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity activityG = cVar.g();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activityG, "android.permission.RECORD_AUDIO", 81, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), cVar.g());
        if (zA) {
            ((wi) ((hx4.x1) cVar.f315255c.a(hx4.x1.class))).k0(false);
            d4Var.f188437a.setBottomPanelVisibility(8);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void s() throws JSONException {
        int iR;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(12097, 11, 0, Long.valueOf(System.currentTimeMillis()));
        g0Var.c(11850, 4, 1);
        StringBuilder sb6 = new StringBuilder();
        d4 d4Var = this.f189835a;
        sb6.append(d4Var.f188447k);
        sb6.append("_");
        sb6.append(System.currentTimeMillis());
        d4Var.f188448l = sb6.toString();
        String string = UUID.randomUUID().toString();
        d4.K(2, 0, d4Var.f188448l);
        y4 y4Var = new y4();
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_weishi_hb_config, "", true);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strFa)) {
            try {
                JSONObject jSONObject = new JSONObject(strFa);
                int i16 = jSONObject.getInt("weishi_hb_sw");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "getWeiShiHbConfig() weishi_hb_sw: %s", Integer.valueOf(i16));
                if (i16 == 0) {
                    y4Var.f193313a = false;
                } else {
                    y4Var.f193313a = true;
                }
                y4Var.f193314b = d4.D(jSONObject, "simple_chinese");
                y4Var.f193315c = d4.D(jSONObject, "xg_traditional_chinese");
                y4Var.f193316d = d4.D(jSONObject, "tw_traditional_chinese");
                y4Var.f193317e = d4.D(jSONObject, "english");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingFooterEventImpl", "getWeiShiHbConfig() Exception:%s", e16.getMessage());
            }
        }
        String strE = d4Var.E();
        ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(strE)) {
            rg0.j1.i();
            iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_WEISHI_UNION_SWITCH_INT_SYNC, 0);
        } else {
            rg0.j1.i();
            iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_WEISHI_SWITCH_INT_SYNC, 0);
        }
        boolean z16 = iR == 1 && y4Var.f193313a;
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.c(28838, 0, 1, 0, 0, 1);
        nx4.c cVar = d4Var.f188446j;
        if (d4Var.f188443g) {
            g0Var2.c(11701, 1, 0, 0, 2, 2);
            rg0.j1.i();
            boolean z17 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg() && ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Dg() && !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() && ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_LIVE_SWITCH_INT_SYNC, 0)).intValue() == 1;
            if (!z16 && !z17) {
                d4.r(d4Var, string);
                g0Var2.c(18890, 4, 0, string, "", "");
                return;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cVar.g(), 1, false);
            i1Var.f198461i = new s4(this, z17, z16, y4Var);
            i1Var.f198469q = new t4(this, string);
            i1Var.u();
            d4.t(d4Var);
            d4.K(3, 0, d4Var.f188448l);
            return;
        }
        if (!(iR == 1 && y4Var.f193313a) && d4.I(strE)) {
            d4.u(d4Var, string);
            ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
            if (com.tencent.mm.plugin.luckymoney.model.z4.s()) {
                d4.t(d4Var);
            }
            g0Var2.c(18890, 4, 0, string, "", "");
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) cVar.g(), 1, false);
        i1Var2.f198461i = new u4(this, strE, y4Var, iR);
        i1Var2.f198469q = new v4(this, string);
        i1Var2.u();
        d4.t(d4Var);
        d4.K(3, 0, d4Var.f188448l);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void t() {
        d4 d4Var = this.f189835a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterGroupSolitaire() chatroom:%s", d4Var.f188446j.v());
        Intent intent = new Intent();
        intent.putExtra("key_group_solitatire_create", true);
        intent.putExtra("key_group_solitatire_scene", 5);
        hx2.a aVar = new hx2.a();
        aVar.H = d4Var.f188446j.g().getString(R.string.fsk) + "\n";
        String strO = gx2.g.o(aVar);
        aVar.field_key = strO;
        aVar.K = ".";
        aVar.Q = 1;
        intent.putExtra("key_group_solitatire_key", strO);
        intent.putExtra("key_group_solitatire_chatroom_username", d4Var.f188446j.v());
        gx2.g.e(d4Var.f188446j.v(), aVar);
        ((cx2.e) bv4.n0.c(cx2.e.class)).aa().k(d4Var.f188446j.v(), aVar);
        oq4.l.j(d4Var.f188446j.g(), "groupsolitaire", ".ui.GroupSolitatireEditUI", intent, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void u() {
        Intent intent = new Intent();
        d4 d4Var = this.f189835a;
        intent.putExtra("service_app_talker_user", d4Var.E());
        oq4.l.p(d4Var.f188446j.f315264l, "subapp", ".ui.openapi.ServiceAppUI", intent, 222);
    }
}
