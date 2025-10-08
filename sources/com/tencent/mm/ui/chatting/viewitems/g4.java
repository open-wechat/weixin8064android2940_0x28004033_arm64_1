package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import dl.w10;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;

/* loaded from: classes10.dex */
public class g4 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191070s;

    public static boolean Z(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (!com.tencent.mm.sdk.platformtools.i9.SessionLuckyMoney.k(cVar.g(), null)) {
            return true;
        }
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347429g1) ? qVarU.f347439j : qVarU.f347429g1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "url==null: %s, billNo==null: %s", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(str)), Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347497x1)));
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.f183487d2)) {
            i8Var.f183487d2 = UUID.randomUUID().toString();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347465p1)) {
            String str2 = str;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347497x1)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "tofuliu billNo: %s, c2cNewAAType: %s, fromUser: %s", qVarU.f347497x1, Integer.valueOf(qVarU.f347501y1), qVarU.H);
                int i16 = qVarU.f347501y1;
                if (i16 == 2 || i16 == 3 || i16 == 1 || i16 == 5) {
                    Intent intent = new Intent();
                    intent.putExtra("bill_no", qVarU.f347497x1);
                    intent.putExtra("launcher_user_name", qVarU.H);
                    intent.putExtra("enter_scene", 1);
                    intent.putExtra("chatroom", cVar.v());
                    oq4.l.j(cVar.g(), "aa", ".ui.PaylistAAUI", intent, null);
                } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", str2);
                    oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent2, null);
                }
                if (com.tencent.mm.ui.chatting.y1.e(qVarU).f193283a == 2) {
                    int i17 = qVarU.f347501y1;
                    if (i17 == 2) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 2, 2);
                    } else if (i17 == 3) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 2, 3);
                    } else if (i17 == 5) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 2, 4);
                    }
                } else {
                    int i18 = qVarU.f347501y1;
                    if (i18 == 2) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 3, 2);
                    } else if (i18 == 3) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 3, 3);
                    } else if (i18 == 5) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 3, 4);
                    }
                }
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                Intent intent3 = new Intent();
                intent3.putExtra("rawUrl", str2);
                oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent3, null);
            }
        } else {
            String str3 = str;
            if (qVarU.f347465p1.startsWith("weixin://openNativeUrl/weixinHB/startreceivebizhbrequest")) {
                Intent intent4 = new Intent();
                intent4.putExtra("key_way", 1);
                intent4.putExtra("key_native_url", qVarU.f347465p1);
                intent4.putExtra("key_username", cVar.v());
                intent4.putExtra("key_from_username", zu4.o.c(i8Var));
                intent4.putExtra("key_static_from_scene", 100002);
                intent4.putExtra("key_msgid", i8Var.getMsgId());
                rn0.c cVar2 = (rn0.c) qVarU.x(rn0.c.class);
                intent4.putExtra("key_exclusive_username", cVar2.f347228n);
                intent4.putExtra("key_cropname", cVar2.f347218d);
                intent4.putExtra("key_receive_envelope_url", cVar2.f347223i);
                intent4.putExtra("key_receive_envelope_md5", cVar2.f347224j);
                intent4.putExtra("key_receive_envelope_dynamic_url", cVar2.f347240z);
                intent4.putExtra("key_receive_envelope_dynamic_md5", cVar2.A);
                intent4.putExtra("key_receive_envelope_dynamic_type", cVar2.B);
                intent4.putExtra("key_receive_envelope_widget_url", cVar2.f347229o);
                intent4.putExtra("key_receive_envelope_widget_md5", cVar2.f347230p);
                intent4.putExtra("key_detail_envelope_url", cVar2.f347225k);
                intent4.putExtra("key_detail_envelope_md5", cVar2.f347226l);
                intent4.putExtra("key_detail_envelope_dynamic_url", cVar2.C);
                intent4.putExtra("key_detail_envelope_dynamic_md5", cVar2.D);
                intent4.putExtra("key_receive_envelope_atmosphere_dynamic_url", cVar2.F);
                intent4.putExtra("key_detail_envelope_atmosphere_dynamic_url", cVar2.G);
                rn0.j jVar = (rn0.j) qVarU.x(rn0.j.class);
                intent4.putExtra("key_packet_create_time", (int) i8Var.getCreateTime());
                intent4.putExtra("key_packet_source", jVar.f347321l);
                intent4.putExtra("key_about_url", jVar.f347319j);
                intent4.putExtra("key_packet_id", jVar.f347320k);
                intent4.putExtra("key_has_story", jVar.f347324o);
                intent4.putExtra("key_material_flag", jVar.f347325p);
                intent4.putExtra("key_receive_envelope_widget_status_flag", cVar2.f347235u);
                intent4.putExtra("key_receive_envelope_fission_info", cVar2.f347236v);
                oq4.l.j(cVar.g(), "luckymoney", ".ui.LuckyMoneyBusiReceiveUI", intent4, null);
                rn0.j jVar2 = cVar2.H;
                if (jVar2 != null) {
                    int i19 = !com.tencent.mm.sdk.platformtools.x8.K0(jVar2.f347322m) ? 2 : 1;
                    qb0.g0 g0Var = (qb0.g0) bv4.n0.c(qb0.g0.class);
                    String str4 = i8Var.f183487d2;
                    String str5 = cVar2.f347218d;
                    String strV = cVar.v();
                    rn0.j jVar3 = cVar2.H;
                    ((pb0.s3) g0Var).ma(str4, str5, strV, jVar3.f347320k, jVar3.f347324o ? 2 : 1, i19);
                    qb0.g0 g0Var2 = (qb0.g0) bv4.n0.c(qb0.g0.class);
                    String str6 = cVar2.f347219e;
                    ((pb0.s3) g0Var2).getClass();
                    i13.h.a(10, str6);
                    i8Var.f183487d2 = UUID.randomUUID().toString();
                }
            } else if (qVarU.f347465p1.startsWith("wxpay://c2cbizmessagehandler/hongbao/receivehongbao")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "onChattingItemClickedFrom\uff1ahongbao", null);
                Intent intent5 = new Intent();
                intent5.putExtra("key_way", !cVar.B() ? 1 : 0);
                intent5.putExtra("key_native_url", qVarU.f347465p1);
                intent5.putExtra("key_username", cVar.v());
                intent5.putExtra("key_from_username", zu4.o.c(i8Var));
                intent5.putExtra("scene_id", Integer.parseInt(qVarU.f347461o1));
                intent5.putExtra("key_invalidtime", qVarU.L0);
                rn0.c cVar3 = (rn0.c) qVarU.x(rn0.c.class);
                rn0.j jVar4 = (rn0.j) qVarU.x(rn0.j.class);
                intent5.putExtra("key_exclusive_username", cVar3.f347228n);
                intent5.putExtra("key_cropname", cVar3.f347218d);
                intent5.putExtra("key_receive_envelope_url", cVar3.f347223i);
                intent5.putExtra("key_receive_envelope_md5", cVar3.f347224j);
                intent5.putExtra("key_receive_envelope_dynamic_url", cVar3.f347240z);
                intent5.putExtra("key_receive_envelope_dynamic_md5", cVar3.A);
                intent5.putExtra("key_receive_envelope_dynamic_type", cVar3.B);
                intent5.putExtra("key_receive_envelope_widget_url", cVar3.f347229o);
                intent5.putExtra("key_receive_envelope_widget_md5", cVar3.f347230p);
                intent5.putExtra("key_receive_envelope_widget_status_flag", cVar3.f347235u);
                intent5.putExtra("key_receive_envelope_fission_info", cVar3.f347236v);
                intent5.putExtra("key_packet_create_time", (int) i8Var.getCreateTime());
                intent5.putExtra("key_packet_source", jVar4.f347321l);
                intent5.putExtra("key_detail_envelope_url", cVar3.f347225k);
                intent5.putExtra("key_detail_envelope_md5", cVar3.f347226l);
                intent5.putExtra("key_detail_envelope_dynamic_url", cVar3.C);
                intent5.putExtra("key_detail_envelope_dynamic_md5", cVar3.D);
                intent5.putExtra("key_receive_envelope_atmosphere_dynamic_url", cVar3.F);
                intent5.putExtra("key_detail_envelope_atmosphere_dynamic_url", cVar3.G);
                intent5.putExtra("key_about_url", jVar4.f347319j);
                intent5.putExtra("key_packet_id", jVar4.f347320k);
                intent5.putExtra("key_has_story", jVar4.f347324o);
                intent5.putExtra("key_material_flag", jVar4.f347325p);
                intent5.putExtra("key_msgid", i8Var.getMsgId());
                intent5.putExtra("key_emoji_md5", ((rn0.d) qVarU.x(rn0.d.class)).f347244b.field_md5);
                if (((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).sa()) {
                    oq4.l.j(cVar.g(), "luckymoney", ".ui.LuckyMoneyNewReceiveUI", intent5, null);
                } else {
                    oq4.l.j(cVar.g(), "luckymoney", ".ui.LuckyMoneyNotHookReceiveUI", intent5, null);
                }
                if (nt0.b2.J(cVar.v())) {
                    i13.i.a(1);
                }
                rn0.j jVar5 = cVar3.H;
                if (jVar5 != null) {
                    int i26 = !com.tencent.mm.sdk.platformtools.x8.K0(jVar5.f347322m) ? 2 : 1;
                    qb0.g0 g0Var3 = (qb0.g0) bv4.n0.c(qb0.g0.class);
                    String str7 = i8Var.f183487d2;
                    String str8 = cVar3.f347218d;
                    String strV2 = cVar.v();
                    rn0.j jVar6 = cVar3.H;
                    ((pb0.s3) g0Var3).ma(str7, str8, strV2, jVar6.f347320k, jVar6.f347324o ? 2 : 1, i26);
                    qb0.g0 g0Var4 = (qb0.g0) bv4.n0.c(qb0.g0.class);
                    String str9 = cVar3.f347219e;
                    ((pb0.s3) g0Var4).getClass();
                    i13.h.a(10, str9);
                    i8Var.f183487d2 = UUID.randomUUID().toString();
                }
                qb0.g0 g0Var5 = (qb0.g0) bv4.n0.c(qb0.g0.class);
                String str10 = qVarU.f347473r1;
                int i27 = i8Var.J0() == 1 ? 1 : 2;
                String strV3 = cVar.v();
                rn0.j jVar7 = cVar3.H;
                String str11 = jVar7 != null ? jVar7.f347320k : "";
                ((pb0.s3) g0Var5).getClass();
                i13.j.f266224b = str10;
                i13.j.f266225c = i27;
                i13.j.f266226d = strV3;
                i13.j.f266227e = str11;
                i13.j.f266228f = 0;
                i13.j.f266229g = 0;
                ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
                i13.j.f266223a.a(2);
            } else if (qVarU.f347465p1.startsWith("frhb://c2cbizmessagehandler/hongbao/receivehongbao")) {
                Intent intent6 = new Intent();
                intent6.putExtra("key_way", !cVar.B() ? 1 : 0);
                intent6.putExtra("key_native_url", qVarU.f347465p1);
                intent6.putExtra("key_hk_url", str3);
                intent6.putExtra("key_username", cVar.v());
                intent6.putExtra("key_from_username", zu4.o.c(i8Var));
                intent6.putExtra("key_msgid", i8Var.getMsgId());
                intent6.putExtra("key_hk_scene", 1);
                oq4.l.j(cVar.g(), "luckymoney", ".hk.ui.LuckyMoneyHKReceiveUI", intent6, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "native url not match:" + qVarU.f347465p1 + ", go webview:" + str3, null);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    Intent intent7 = new Intent();
                    intent7.putExtra("rawUrl", str3);
                    oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent7, null);
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44590uo);
        f4 f4Var = new f4();
        f4Var.a(ziVar, false);
        ziVar.setTag(f4Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean J() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return menuItem.getItemId() == 100;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        g4Var.c(((gt) view.getTag()).c(), 100, 0, this.f191070s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        Z(cVar, i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        if (i8Var != null && com.tencent.mm.sdk.platformtools.x8.K0(i8Var.f183487d2)) {
            i8Var.f183487d2 = UUID.randomUUID().toString();
        }
        return l4.a(i8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.graphics.drawable.Drawable, java.lang.String] */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Resources.NotFoundException {
        Integer num;
        Object obj;
        int i16;
        WalletQueryHbStatusEvent walletQueryHbStatusEvent;
        String str2;
        rn0.c cVar2;
        int i17;
        w10 w10Var;
        rn0.q qVar;
        rn0.q qVar2;
        int identifier;
        int iK;
        this.f191070s = cVar;
        f4 f4Var = (f4) g0Var;
        if (f4Var.f190999t == i8Var.getMsgId()) {
            f4Var.f191000u = true;
        } else {
            f4Var.f191000u = false;
        }
        f4Var.f190999t = i8Var.getMsgId();
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            rn0.c cVar3 = (rn0.c) qVarU.x(rn0.c.class);
            boolean zEquals = "1001".equals(qVarU.f347461o1);
            WalletQueryHbStatusEvent walletQueryHbStatusEvent2 = new WalletQueryHbStatusEvent();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347465p1) && !zEquals) {
                walletQueryHbStatusEvent2.f52310g.f214315a = qVarU.f347465p1;
                walletQueryHbStatusEvent2.e();
            }
            f4Var.resetChatBubbleWidth(f4Var.clickArea, f4Var.f190995p);
            boolean zEquals2 = "1001".equals(qVarU.f347461o1);
            w10 w10Var2 = walletQueryHbStatusEvent2.f52311h;
            if (zEquals2) {
                f4Var.clickArea.setBackgroundResource(com.tencent.mm.ui.chatting.y1.c(qVarU, i8Var.J0() == 1));
                f4Var.f190982c.setTypeface(Typeface.defaultFromStyle(1));
                View view = f4Var.f190993n;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$ChattingItemAppMsgC2CFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$ChattingItemAppMsgC2CFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (com.tencent.mm.ui.oj.C()) {
                    f4Var.f190982c.setTextColor(cVar.g().getResources().getColor(R.color.f35393an));
                    f4Var.f190983d.setTextColor(cVar.g().getResources().getColor(R.color.f35393an));
                    f4Var.f190984e.setTextColor(cVar.g().getResources().getColor(R.color.f35393an));
                    f4Var.f190982c.setAlpha(com.tencent.mm.ui.chatting.y1.b(qVarU, i8Var.J0() == 1, false));
                    f4Var.f190983d.setAlpha(com.tencent.mm.ui.chatting.y1.b(qVarU, i8Var.J0() == 1, false));
                    f4Var.f190984e.setAlpha(com.tencent.mm.ui.chatting.y1.b(qVarU, i8Var.J0() == 1, true));
                    f4Var.f190981b.setAlpha(com.tencent.mm.ui.chatting.y1.b(qVarU, i8Var.J0() == 1, false));
                } else {
                    f4Var.f190982c.setTextColor(cVar.g().getResources().getColor(R.color.f35393an));
                    f4Var.f190982c.setAlpha(1.0f);
                    f4Var.f190983d.setTextColor(cVar.g().getResources().getColor(R.color.f35393an));
                    f4Var.f190983d.setAlpha(1.0f);
                    f4Var.f190984e.setTextColor(cVar.g().getResources().getColor(R.color.f35393an));
                    f4Var.f190984e.setAlpha(0.8f);
                    f4Var.f190981b.setAlpha(1.0f);
                }
            } else {
                f4Var.clickArea.setBackgroundResource(com.tencent.mm.ui.chatting.y1.h(w10Var2.f214438b, w10Var2.f214439c, i8Var.J0() == 1));
                f4Var.f190982c.setTypeface(Typeface.defaultFromStyle(1));
                View view2 = f4Var.f190993n;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$ChattingItemAppMsgC2CFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$ChattingItemAppMsgC2CFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f4Var.f190984e.setTextColor(cVar.g().getResources().getColor(R.color.f35393an));
                f4Var.f190984e.setAlpha(0.7f);
            }
            cVar.g().getResources().getDimensionPixelSize(R.dimen.f36735j3);
            cVar.g().getResources().getDimensionPixelSize(R.dimen.f37020rc);
            f4Var.clickArea.setPadding(0, 0, 0, 0);
            String str3 = i8Var.J0() == 1 ? qVarU.f347441j1 : qVarU.f347437i1;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                str3 = qVarU.f347427g;
                f4Var.f190982c.setSingleLine(false);
                f4Var.f190982c.setMaxLines(3);
            } else {
                f4Var.f190982c.setSingleLine(true);
            }
            String str4 = str3;
            ViewGroup.LayoutParams layoutParams = f4Var.f190982c.getLayoutParams();
            layoutParams.width = -2;
            f4Var.f190982c.setLayoutParams(layoutParams);
            f4Var.f190982c.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(cVar.g(), str4, f4Var.f190996q));
            f4Var.f190982c.setTextSize(0, f4Var.f190996q);
            if (zEquals) {
                TextView textView = f4Var.f190983d;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                String strG = com.tencent.mm.ui.chatting.y1.g(qVarU, i8Var.J0() == 1);
                float textSize = f4Var.f190983d.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, strG, textSize));
                f4Var.f190983d.setVisibility(0);
                qVar = qVarU;
                walletQueryHbStatusEvent = walletQueryHbStatusEvent2;
                str2 = "1001";
                cVar2 = cVar3;
                num = 0;
                i16 = 8;
                i17 = -1;
                w10Var = w10Var2;
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347465p1)) {
                walletQueryHbStatusEvent = walletQueryHbStatusEvent2;
                str2 = "1001";
                cVar2 = cVar3;
                num = 0;
                i16 = 8;
                i17 = -1;
                w10Var = w10Var2;
                qVar = qVarU;
                f4Var.f190983d.setText(i8Var.J0() == 1 ? qVar.f347445k1 : qVar.f347449l1);
                f4Var.f190983d.setVisibility(0);
            } else {
                f4Var.f190983d.setTextSize(0, f4Var.f190997r);
                num = 0;
                w10Var = w10Var2;
                walletQueryHbStatusEvent = walletQueryHbStatusEvent2;
                str2 = "1001";
                cVar2 = cVar3;
                i16 = 8;
                String strI = com.tencent.mm.ui.chatting.y1.i(w10Var2.f214437a, w10Var2.f214438b, w10Var2.f214439c, i8Var.J0() == 1, cVar.B(), cVar.v(), qVarU, f4Var.f190983d);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strI)) {
                    qVar2 = qVarU;
                    i17 = -1;
                    f4Var.f190983d.setVisibility(8);
                } else {
                    com.tencent.mm.ui.chatting.b2 b2Var = com.tencent.mm.ui.chatting.b2.f186848a;
                    if (b2Var.b(w10Var.f214437a, w10Var.f214438b, qVarU)) {
                        ViewGroup.LayoutParams layoutParams2 = f4Var.f190982c.getLayoutParams();
                        layoutParams2.width = -1;
                        f4Var.f190982c.setLayoutParams(layoutParams2);
                        qVar2 = qVarU;
                        i17 = -1;
                        b2Var.a(cVar, i8Var.J0() == 1, f4Var, str4, strI, qVarU, walletQueryHbStatusEvent, f4Var.getViewHolderScope());
                    } else {
                        qVar2 = qVarU;
                        i17 = -1;
                        TextView textView2 = f4Var.f190983d;
                        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                        Context context = f4Var.f190983d.getContext();
                        if (strI == null) {
                            strI = "";
                        }
                        float textSize2 = f4Var.f190983d.getTextSize();
                        ((w90.e) xVar2).getClass();
                        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strI, textSize2));
                        f4Var.f190983d.setVisibility(0);
                    }
                }
                qVar = qVar2;
            }
            String str5 = qVar.f347453m1;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                str5 = qVar.f347423f;
            }
            f4Var.f190984e.setText(str5);
            if (com.tencent.mm.sdk.platformtools.x8.K0(cVar2.f347216b)) {
                identifier = 0;
            } else {
                vu0.a.b().g("", f4Var.f190981b);
                identifier = cVar.q().getIdentifier(cVar2.f347216b, "drawable", com.tencent.mm.sdk.platformtools.a3.f181961b);
                if (identifier <= 0) {
                    identifier = cVar.q().getIdentifier(cVar2.f347216b, ShareConstants.DEXMODE_RAW, com.tencent.mm.sdk.platformtools.a3.f181961b);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "c2c loaclResId: %s", Integer.valueOf(identifier));
            if (identifier > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "set c2cIcon from localRes", null);
                f4Var.f190981b.setImageResource(identifier);
            }
            if (str2.equals(qVar.f347461o1)) {
                iK = com.tencent.mm.ui.chatting.y1.d(qVar, i8Var.J0() == 1);
            } else {
                iK = com.tencent.mm.ui.chatting.y1.k(w10Var.f214438b, w10Var.f214439c, i8Var.J0() == 1);
            }
            if (iK > 0) {
                obj = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "set c2cIcon from iconRes", null);
                f4Var.f190981b.setImageResource(iK);
            } else {
                obj = null;
                if (identifier <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "set c2cIcon from c2cIconUrl", null);
                    String str6 = qVar.f347433h1;
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                        str6 = qVar.f347499y;
                    }
                    f4Var.f190981b.setImageBitmap(null);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                        wu0.f fVar = new wu0.f();
                        fVar.f417303x = l4.d();
                        fVar.f417286g = py2.a.b();
                        fVar.f417281b = true;
                        fVar.f417298s = true;
                        vu0.a.b().h(str6, f4Var.f190981b, fVar.a());
                    }
                }
            }
            int identifier2 = !com.tencent.mm.sdk.platformtools.x8.K0(cVar2.f347217c) ? cVar.q().getIdentifier(cVar2.f347217c, "drawable", com.tencent.mm.sdk.platformtools.a3.f181961b) : i17;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CFrom", "backgroundResId: %s", Integer.valueOf(identifier2));
            if (identifier2 > 0) {
                f4Var.clickArea.setBackgroundResource(identifier2);
                f4Var.clickArea.setPadding(0, 0, 0, 0);
            }
            int iJ = com.tencent.mm.ui.chatting.y1.j(w10Var.f214438b, w10Var.f214439c, i8Var.J0() == 1);
            int i18 = w10Var.f214438b;
            f4Var.E = (i18 == 5 || i18 == 4 || (i18 == 3 && w10Var.f214439c == 2)) ? false : true;
            rn0.c cVar4 = cVar2;
            l4.b(f4Var, cVar4, true, iJ, cVar.v(), i8Var, cVar);
            l4.c(f4Var, cVar4, i8Var, cVar.v(), qVar, walletQueryHbStatusEvent);
        } else {
            num = 0;
            obj = null;
            i16 = 8;
        }
        ?? r46 = obj;
        g0Var.clickArea.setOnClickListener(s(cVar));
        if (!nt0.b2.J(cVar.v())) {
            g0Var.clickArea.setOnLongClickListener(q(cVar));
        }
        g0Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        g0Var.clickArea.setTag(new gt(i8Var, this.f191070s.B(), g0Var, r46));
        f4 f4Var2 = (f4) g0Var;
        if (f4Var2.f190992m != null) {
            if (com.tencent.mm.ui.oj.C()) {
                f4Var2.f190992m.setBackground(r46);
                View view3 = f4Var2.f190993n;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(num);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$ChattingItemAppMsgC2CFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$ChattingItemAppMsgC2CFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            f4Var2.f190992m.setBackground(cVar.q().getDrawable(R.drawable.f38017nd));
            View view4 = f4Var2.f190993n;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(Integer.valueOf(i16));
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$ChattingItemAppMsgC2CFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$ChattingItemAppMsgC2CFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
