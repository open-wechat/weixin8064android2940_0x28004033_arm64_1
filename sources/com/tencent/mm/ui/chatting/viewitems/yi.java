package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class yi {
    public static void a(com.tencent.mm.storage.b8 b8Var, TextView textView, nx4.c cVar) {
        Drawable drawable;
        if (tf3.b.f364251a.a()) {
            int i16 = b8Var.f183275q;
            com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.storage.d3.F2;
            boolean z16 = (i16 & 16) > 0;
            boolean z17 = (i16 & 512) > 0;
            boolean z18 = ((i16 & 16) > 0) && (i16 & 1024) > 0;
            if (!z16 && !z17 && !z18) {
                textView.setCompoundDrawables(null, null, null, null);
                return;
            }
            boolean zC = com.tencent.mm.ui.oj.C();
            if (z18) {
                drawable = is4.a.i(cVar.g(), R.raw.biz_profile_verified_news_icon);
            } else if (z17) {
                drawable = cVar.g().getDrawable(R.drawable.c6t);
            } else {
                drawable = cVar.g().getDrawable(zC ? R.drawable.c6s : R.drawable.c6r);
            }
            int iB = is4.a.b(cVar.g(), 4);
            int iB2 = is4.a.b(cVar.g(), 16);
            drawable.setBounds(0, 0, iB2, iB2);
            textView.setCompoundDrawables(null, null, drawable, null);
            textView.setCompoundDrawablePadding(iB);
        }
    }

    public static void b(Context context, String str, String str2, boolean z16, boolean z17, com.tencent.mm.storage.i8 i8Var) {
        String strS = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemCard", "dealClickCardMsgEvent, fromUser:%s, groupChat:%s, recv:%s, msgType:%s,msgContent:%s", strS, Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i8Var.getType()), str2);
        com.tencent.mm.storage.b8 b8VarP3 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).P3((z16 && z17) ? nt0.g9.u(str2) : str2);
        String strH1 = b8VarP3.f183259a;
        if ((com.tencent.mm.storage.d3.d4(strH1) || com.tencent.mm.storage.d3.h4(strH1)) && !com.tencent.mm.sdk.platformtools.i9.GlobalWeCom.k(context, null)) {
            return;
        }
        Intent intent = new Intent();
        int i16 = b8VarP3.f183275q;
        Set set = nt0.b2.f314095a;
        if (!com.tencent.mm.storage.d3.C3(i16)) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1430, 0);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(strH1, true);
            if (d3VarN == null || !d3VarN.u2()) {
                com.tencent.mm.storage.y6 y6VarX0 = ((com.tencent.mm.storage.a7) nt0.n8.b().u()).x0(strH1);
                if (y6VarX0 == null || yy0.t1.b(y6VarX0.field_username)) {
                    if (y6VarX0 == null || yy0.t1.b(y6VarX0.field_encryptUsername)) {
                        com.tencent.mm.storage.y6 y6Var = new com.tencent.mm.storage.y6();
                        y6Var.field_encryptUsername = strH1 == null ? "" : strH1;
                        y6Var.field_modifyTime = System.currentTimeMillis();
                        y6Var.field_modifyTime = System.currentTimeMillis();
                        if (!((com.tencent.mm.storage.a7) nt0.n8.b().u()).replace(y6Var)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemCard", "add friendUser fail, encryptUsername:%s", strH1);
                        }
                    }
                    intent.putExtra("force_get_contact", true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemCard", "need to get contact to judge if Friend, KForceGetContact is true", null);
                    g0Var.y(1430, 3);
                } else {
                    strH1 = y6VarX0.field_username;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemCard", "find in FriendUser Map, friend:%s", d3VarN.h1());
                    g0Var.y(1430, 2);
                }
            } else {
                strH1 = d3VarN.h1();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemCard", "find in contact, friend:%s", d3VarN.h1());
                g0Var.y(1430, 1);
            }
        } else {
            if (!com.tencent.mm.sdk.platformtools.i9.SessionOa.k(context, null)) {
                return;
            }
            com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(strH1, true);
            if (d3VarN2 != null && ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
                int iD3 = ((l44.a0) bv4.n0.c(l44.a0.class)).D3();
                if (iD3 == 0 && !d3VarN2.u2()) {
                    ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
                    ((vj.w6) rg0.j1.s(vj.w6.class)).r3(z16 ? 2 : 1, strH1, b8VarP3.f183260b);
                    return;
                } else if (iD3 == 2) {
                    ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
                    ((vj.w6) rg0.j1.s(vj.w6.class)).r3(z16 ? 2 : 1, strH1, b8VarP3.f183260b);
                    return;
                } else if (com.tencent.mm.storage.d3.C4(d3VarN2.h1())) {
                    ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
                    ((vj.w6) rg0.j1.s(vj.w6.class)).r3(z16 ? 2 : 1, strH1, b8VarP3.f183260b);
                    return;
                }
            }
        }
        String str3 = com.tencent.mm.storage.d3.G3(b8VarP3.E) ? b8VarP3.E : com.tencent.mm.storage.d3.G3(strH1) ? strH1 : null;
        if (!TextUtils.isEmpty(str3)) {
            ((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).Ca(context, 14, str3, false, null, null);
            return;
        }
        intent.putExtra("Contact_User", strH1);
        intent.putExtra("Contact_Alias", b8VarP3.f183261c);
        intent.putExtra("Contact_Nick", b8VarP3.f183260b);
        intent.putExtra("Contact_QuanPin", b8VarP3.f183262d);
        intent.putExtra("Contact_PyInitial", b8VarP3.f183263e);
        intent.putExtra("Contact_Uin", b8VarP3.f183268j);
        intent.putExtra("Contact_Mobile_MD5", b8VarP3.f183266h);
        intent.putExtra("Contact_full_Mobile_MD5", b8VarP3.f183267i);
        intent.putExtra("Contact_QQNick", b8VarP3.g());
        intent.putExtra("User_From_Fmessage", false);
        intent.putExtra("Contact_Scene", b8VarP3.f183265g);
        intent.putExtra("Contact_FMessageCard", true);
        intent.putExtra("Contact_RemarkName", b8VarP3.f183270l);
        intent.putExtra("Contact_VUser_Info_Flag", b8VarP3.f183275q);
        intent.putExtra("Contact_VUser_Info", b8VarP3.f183276r);
        intent.putExtra("Contact_BrandIconURL", b8VarP3.f183277s);
        intent.putExtra("Contact_Province", b8VarP3.f());
        intent.putExtra("Contact_City", b8VarP3.b());
        intent.putExtra("Contact_Sex", b8VarP3.f183273o);
        intent.putExtra("Contact_Signature", b8VarP3.f183274p);
        intent.putExtra("Contact_ShowUserName", true);
        intent.putExtra("Contact_KSnsIFlag", 0);
        intent.putExtra("Contact_Source_FMessage", 17);
        intent.putExtra("source_from_user_name", strS);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        intent.putExtra("source_from_nick_name", nt0.x1.f(str));
        intent.putExtra("AntispamTicket", b8VarP3.f183283y);
        intent.putExtra("key_add_contact_openim_appid", b8VarP3.f183284z);
        intent.putExtra("key_add_contact_custom_detail", b8VarP3.C);
        intent.putExtra("key_forward_flag", (i8Var.F & 512) > 0);
        intent.putExtra("key_msg_id", i8Var.getMsgId());
        intent.putExtra("key_msg_talker", i8Var.V0());
        if ((b8VarP3.f183275q & 8) > 0) {
            if (yy0.t1.b(str) || !((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(strS, true).o2()) {
                intent.putExtra("Contact_Scene", 17);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, b8VarP3.f183259a + ",17");
            } else {
                intent.putExtra("Contact_Scene", 41);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, b8VarP3.f183259a + ",41");
            }
        }
        if (com.tencent.mm.storage.d3.d4(b8VarP3.f183259a) && b8VarP3.f183265g == 0) {
            intent.putExtra("Contact_Scene", 17);
        }
        if (com.tencent.mm.storage.d3.C3(b8VarP3.f183275q)) {
            if (z16) {
                intent.putExtra("preChatTYPE", 2);
            } else {
                intent.putExtra("preChatTYPE", 1);
            }
            intent.putExtra("prePublishId", "msg_" + i8Var.P0());
            if (yy0.t1.b(str)) {
                strS = nt0.w1.s();
            }
            intent.putExtra("preUsername", strS);
            intent.putExtra("preChatName", i8Var.V0());
        }
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        pq4.a.a(b8VarP3.f183265g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.CharSequence] */
    public static void c(nx4.c cVar, String str, com.tencent.mm.storage.b8 b8Var, vi viVar) {
        if (com.tencent.mm.storage.d3.d4(str) || ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).fa(b8Var)) {
            String str2 = b8Var.f183284z;
            String strMa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).ma(str2, "openim_card_type_name", mx0.a0.TYPE_WORDING);
            if (TextUtils.isEmpty(strMa)) {
                viVar.f192884c.setText(R.string.b4y);
            } else {
                viVar.f192884c.setText(strMa);
            }
            viVar.f192883b.setBackgroundResource(R.drawable.bhm);
            a0.P(viVar.f192883b, str);
            String str3 = b8Var.B;
            String str4 = b8Var.A;
            String strNa = str4;
            if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(b8Var.E)) {
                boolean zB = yy0.t1.b(str4);
                strNa = str4;
                if (!zB) {
                    boolean zEndsWith = str4.endsWith("@im.wxwork");
                    strNa = str4;
                    if (zEndsWith) {
                        strNa = str4;
                        if (!yy0.t1.b(str2)) {
                            strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(str2, str4);
                        }
                    }
                }
            }
            String strSa = strNa;
            if (!yy0.t1.b(str3)) {
                strSa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Sa(cVar.g(), str3, strNa, viVar.f192885d.getTextSize());
            }
            if (TextUtils.isEmpty(strSa)) {
                viVar.f192885d.setVisibility(8);
            } else {
                viVar.f192885d.setVisibility(0);
                viVar.f192885d.setText(strSa);
            }
        }
    }
}
