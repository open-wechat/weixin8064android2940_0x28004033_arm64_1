package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.ReportMsgClickEvent;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryUIChatting;
import com.tencent.mm.ui.chatting.component.tg;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.chatting.viewitems.ao;
import com.tencent.mm.ui.media.MediaGalleryContainerUI;
import com.tencent.mm.ui.report.KV17560Reporter;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import dl.dr;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* loaded from: classes7.dex */
public abstract class l5 {

    /* renamed from: a */
    public static final Map f189705a = new HashMap();

    public static void a(long j16, int i16, Context context, Fragment fragment, Activity activity, com.tencent.mm.storage.i8 i8Var) throws UnsupportedEncodingException {
        String str;
        String strV0 = i8Var.V0();
        String strEncode = "";
        String strA = nt0.k2.a("" + i8Var.P0());
        nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
        i2VarC.i("prePublishId", "msg_" + i8Var.P0());
        i2VarC.i("preUsername", strV0);
        i2VarC.i("preChatName", strV0);
        i2VarC.i("preMsgIndex", Integer.valueOf(i16));
        i2VarC.i("sendAppMsgScene", 1);
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212563g = i16;
        d4Var.f212564h = strA;
        d4Var.f212566j = fragment;
        d4Var.f212565i = activity;
        d4Var.f212569m = 40;
        com.tencent.mm.pluginsdk.model.x1.k(doFavoriteEvent, i8Var);
        doFavoriteEvent.e();
        if (doFavoriteEvent.f51438h.f212683a == 0) {
            rn0.q qVarU = rn0.q.u(rn0.f0.i(context, i16, i8Var.j(), i8Var.V0(), i8Var.getMsgId()));
            if (i8Var.n2()) {
                j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
                int i17 = qVarU != null ? qVarU.f347435i : 0;
                ((i50.a) vVar).getClass();
                com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
                if (hVar.b()) {
                    hVar.c(i8Var, com.tencent.mm.modelstat.g.fav, i17);
                }
            } else {
                ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).da(i8Var);
            }
            if (qVarU == null || qVarU.f347435i != 5 || (str = qVarU.f347439j) == null) {
                return;
            }
            try {
                strEncode = URLEncoder.encode(str, rv.f32703b);
            } catch (UnsupportedEncodingException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemHelper", e16, "", new Object[0]);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13378, strEncode, Long.valueOf(j16), 1, 2, 1);
        }
    }

    public static void b(Intent intent, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        String strV = cVar.v();
        String strE = zu4.o.e(i8Var);
        Bundle bundle = new Bundle();
        if (cVar.B()) {
            bundle.putInt("stat_scene", 2);
        } else {
            bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
        }
        bundle.putString("stat_msg_id", "msg_" + Long.toString(i8Var.P0()));
        bundle.putString("stat_chat_talker_username", strV);
        bundle.putString("stat_send_msg_user", strE);
        intent.putExtra("_stat_obj", bundle);
    }

    public static void c(nx4.c cVar, rn0.q qVar, String str, com.tencent.mm.pluginsdk.model.app.m mVar, long j16, int i16, String str2) {
        int i17 = 1;
        int i18 = cVar.B() ? 2 : 1;
        if (i16 == -1) {
            i16 = qVar.f347435i == 7 ? (mVar == null || !com.tencent.mm.pluginsdk.model.app.k1.f(cVar.g(), mVar.field_packageName)) ? 6 : 0 : 3;
        }
        int i19 = qVar.f347435i;
        if (i19 == 2) {
            i17 = 4;
        } else if (i19 != 5) {
            i17 = i16;
        }
        ReportMsgClickEvent reportMsgClickEvent = new ReportMsgClickEvent();
        Activity activityG = cVar.g();
        dr drVar = reportMsgClickEvent.f52034g;
        drVar.f212637a = activityG;
        drVar.f212643g = i18;
        drVar.f212638b = qVar.f347415d;
        drVar.f212639c = mVar == null ? null : mVar.field_packageName;
        drVar.f212641e = qVar.f347435i;
        drVar.f212640d = str;
        drVar.f212644h = i17;
        drVar.f212642f = qVar.W;
        drVar.f212645i = j16;
        drVar.f212646j = "";
        drVar.f212647k = str2;
        com.tencent.mm.pluginsdk.ui.tools.k0 k0Var = (com.tencent.mm.pluginsdk.ui.tools.k0) qVar.x(com.tencent.mm.pluginsdk.ui.tools.k0.class);
        if (k0Var != null) {
            drVar.f212648l = k0Var.f181291b;
        }
        reportMsgClickEvent.e();
    }

    public static void d(nx4.c cVar, rn0.q qVar, String str, com.tencent.mm.pluginsdk.model.app.m mVar, long j16, String str2) {
        c(cVar, qVar, str, mVar, j16, -1, str2);
    }

    public static int e(Context context) {
        float fQ = is4.a.q(context);
        return fQ == is4.a.y(context) ? is4.a.f(context, R.dimen.sd) : fQ == is4.a.w(context) ? is4.a.f(context, R.dimen.s6) : fQ == is4.a.z(context) ? is4.a.f(context, R.dimen.se) : fQ == is4.a.s(context) ? is4.a.f(context, R.dimen.rs) : (fQ == is4.a.t(context) || fQ == is4.a.u(context) || fQ == is4.a.v(context)) ? context.getResources().getDimensionPixelSize(R.dimen.rt) : context.getResources().getDimensionPixelSize(R.dimen.sa);
    }

    public static int f(Context context) {
        float fQ = is4.a.q(context);
        if (fQ != is4.a.y(context) && fQ != is4.a.w(context)) {
            return fQ == is4.a.z(context) ? is4.a.f(context, R.dimen.rr) : fQ == is4.a.s(context) ? is4.a.f(context, R.dimen.rp) : (fQ == is4.a.t(context) || fQ == is4.a.u(context) || fQ == is4.a.v(context)) ? is4.a.f(context, R.dimen.rt) : is4.a.f(context, R.dimen.rq);
        }
        return is4.a.f(context, R.dimen.rq);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.pm.PackageInfo g(android.content.Context r3, java.lang.String r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L21
            int r1 = r4.length()
            if (r1 != 0) goto La
            goto L21
        La:
            java.lang.Class<ds.i0> r1 = ds.i0.class
            bv4.m r1 = bv4.n0.c(r1)
            ds.i0 r1 = (ds.i0) r1
            cs.c r1 = (cs.c) r1
            r1.getClass()
            com.tencent.mm.pluginsdk.model.app.m r4 = com.tencent.mm.pluginsdk.model.app.w.g(r4)
            if (r4 != 0) goto L1e
            goto L21
        L1e:
            java.lang.String r4 = r4.field_packageName
            goto L22
        L21:
            r4 = r0
        L22:
            if (r4 != 0) goto L25
            return r0
        L25:
            r1 = 0
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            android.content.pm.PackageInfo r3 = r3.getPackageInfo(r4, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            return r3
        L2f:
            r3 = move-exception
            java.lang.String r4 = ""
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "MicroMsg.ChattingItemHelper"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r3, r4, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.l5.g(android.content.Context, java.lang.String):android.content.pm.PackageInfo");
    }

    public static String h(long j16, String str, String str2) {
        String strA = nt0.k2.a("" + j16);
        boolean z16 = true;
        nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
        i2VarC.i("preUsername", str);
        i2VarC.i("preChatName", str2);
        vj.o oVarB = bu0.z.b(str2);
        if (oVarB == null || (!oVarB.V0() && !oVarB.Y0())) {
            z16 = false;
        }
        i2VarC.i("Contact_Sub_Scene", Integer.valueOf((z16 || com.tencent.mm.storage.d3.z3(str2)) ? 5 : 3));
        i2VarC.i("Contact_Scene_Note", str2);
        return strA;
    }

    public static boolean i(nx4.c cVar, rn0.q qVar, com.tencent.mm.storage.i8 i8Var, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.X1)) {
            return false;
        }
        e.a(a.EnterCompleteVideo, i8Var, qVar.f347422e2, qVar.f347418d2);
        String strI0 = i8Var.I0();
        Intent intent = new Intent();
        intent.putExtra("KFromTimeLine", false);
        intent.putExtra("KStremVideoUrl", qVar.X1);
        intent.putExtra("KThumUrl", qVar.f347414c2);
        intent.putExtra("KThumbPath", strI0);
        intent.putExtra("KSta_StremVideoAduxInfo", qVar.f347418d2);
        intent.putExtra("KSta_StremVideoPublishId", qVar.f347422e2);
        intent.putExtra("KSta_SourceType", 2);
        intent.putExtra("KSta_Scene", (cVar.B() ? b.TalkChat : b.Chat).f186845d);
        intent.putExtra("KSta_FromUserName", str);
        intent.putExtra("KSta_ChatName", cVar.v());
        intent.putExtra("KSta_MsgId", i8Var.P0());
        intent.putExtra("KSta_SnsStatExtStr", qVar.V1);
        if (cVar.B()) {
            intent.putExtra("KSta_ChatroomMembercount", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(cVar.v()));
        }
        intent.putExtra("KMediaId", "fakeid_" + i8Var.getMsgId());
        intent.putExtra("KMediaVideoTime", qVar.Y1);
        intent.putExtra("StremWebUrl", qVar.f347410b2);
        intent.putExtra("StreamWording", qVar.f347406a2);
        intent.putExtra("KMediaTitle", qVar.f347423f);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_page_new_stream_video, 1) > 0) {
            oq4.l.j(cVar.g(), "sns", ".ui.SnsAdStreamVideoPlayUI", intent, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHelper", "use new stream video play UI", null);
        } else {
            oq4.l.j(cVar.g(), "sns", ".ui.VideoAdPlayerUI", intent, null);
        }
        return true;
    }

    public static void j(nx4.c cVar, String str, long j16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHelper", "gotoEditUI() msgId:%s scene:%s", Long.valueOf(j16), Integer.valueOf(i16));
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(str, j16);
        Intent intent = new Intent();
        intent.putExtra("Chat_Msg_Id", j16);
        intent.putExtra("key_group_solitatire_create", false);
        intent.putExtra("key_group_solitatire_key", i8VarCh.Z1());
        intent.putExtra("key_group_solitatire_chatroom_username", i8VarCh.V0());
        intent.putExtra("key_group_solitatire_scene", i16);
        oq4.l.r(cVar.f315256d, "groupsolitaire", ".ui.GroupSolitatireEditUI", intent, 3001, new j5(cVar));
    }

    public static void k(nx4.c cVar, String str, String str2, String str3, int i16, String str4, boolean z16, long j16, long j17, com.tencent.mm.storage.i8 i8Var, rn0.q qVar, String str5) {
        if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemHelper", "url, lowUrl both are empty", null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.w4.t(cVar.g()) ? str == null || str.length() <= 0 : str2 != null && str2.length() > 0) {
            str = str2;
        }
        Intent intent = new Intent();
        intent.putExtra("msg_id", j16);
        intent.putExtra("msg_talker", cVar.v());
        intent.putExtra("rawUrl", str);
        intent.putExtra("version_name", str3);
        intent.putExtra("version_code", i16);
        intent.putExtra("usePlugin", z16);
        intent.putExtra("geta8key_username", cVar.v());
        intent.putExtra("KPublisherId", "msg_" + Long.toString(j17));
        intent.putExtra("KAppId", str4);
        intent.putExtra("pre_username", str5);
        intent.putExtra("msgUsername", str5);
        intent.putExtra("serverMsgID", Long.toString(j17));
        intent.putExtra("geta8key_scene", 1);
        intent.putExtra("KMsgType", i8Var.getType());
        if (qVar != null) {
            intent.putExtra("KAppMsgType", qVar.f347435i);
        }
        intent.putExtra("prePublishId", "msg_" + Long.toString(j17));
        intent.putExtra("preUsername", str5);
        intent.putExtra("preChatName", cVar.v());
        intent.putExtra("preChatTYPE", nt0.e2.a(str5, cVar.v()));
        intent.putExtra("preMsgIndex", 0);
        intent.putExtra("key_enable_teen_mode_check", true);
        intent.putExtra("key_enable_fts_quick", true);
        oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static void l(nx4.c cVar, View view, Object obj) {
        view.setTag(obj);
        view.setOnClickListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).A1);
    }

    public static void m(nx4.c cVar, View view, com.tencent.mm.storage.i8 i8Var, rn0.q qVar, String str, long j16) {
        if (!((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).aa(qVar.f347415d)) {
            view.setTag(new com.tencent.mm.pluginsdk.ui.chat.q8());
            return;
        }
        int i16 = cVar.B() ? 2 : 1;
        com.tencent.mm.pluginsdk.ui.chat.p8 p8Var = new com.tencent.mm.pluginsdk.ui.chat.p8();
        p8Var.f180170a = qVar.f347415d;
        p8Var.f180171b = str;
        String strV0 = i8Var.V0();
        if (com.tencent.mm.storage.d3.E4(strV0)) {
            strV0 = nt0.g9.s(i8Var.j());
        }
        p8Var.f180172c = strV0;
        p8Var.f180173d = qVar.f347435i;
        p8Var.f180174e = i16;
        p8Var.f180175f = qVar.W;
        p8Var.f180176g = j16;
        p8Var.f180177h = cVar.v();
        n(cVar, view, p8Var);
    }

    public static void n(nx4.c cVar, View view, Object obj) {
        view.setTag(obj);
        view.setOnClickListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186788w1);
    }

    public static void o(nx4.c cVar, View view, String str) {
        if (!((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).aa(str)) {
            view.setTag(new com.tencent.mm.pluginsdk.ui.chat.q8());
            return;
        }
        com.tencent.mm.pluginsdk.ui.chat.q8 q8Var = new com.tencent.mm.pluginsdk.ui.chat.q8();
        q8Var.f180192a = str;
        q8Var.f180193b = StateEvent.Name.MESSAGE;
        n(cVar, view, q8Var);
    }

    public static void p(nx4.c cVar, ImageView imageView, Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
        int dimension = (int) cVar.q().getDimension(R.dimen.ja);
        bitmapDrawable.setBounds(0, 0, dimension, dimension);
        imageView.setImageDrawable(bitmapDrawable);
        if (imageView instanceof WeImageView) {
            ((WeImageView) imageView).setImageBitmap(bitmap);
        }
    }

    public static void q(nx4.c cVar, ImageView imageView, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.D0("wx485a97c844086dc9", str)) {
            imageView.setImageResource(R.raw.icons_outlined_shake_gray);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.D0("wxaf060266bfa9a35c", str) && (imageView instanceof WeImageView)) {
            imageView.setImageResource(R.raw.icons_outlined_tv);
            ((WeImageView) imageView).setIconColor(cVar.g().getResources().getColor(R.color.FG_1));
            return;
        }
        if (imageView instanceof WeImageView) {
            ((WeImageView) imageView).setIconColor(cVar.g().getResources().getColor(R.color.a9e));
        }
        Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(str, 2, is4.a.g(cVar.g()));
        if (bitmapGa != null && !bitmapGa.isRecycled()) {
            p(cVar, imageView, bitmapGa);
            return;
        }
        Resources resourcesQ = cVar.q();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bku));
        arrayList.add(resourcesQ);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "initWatermarkIcon", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Landroid/widget/ImageView;Ljava/lang/String;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/ui/chatting/ChattingItemHelper", "initWatermarkIcon", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Landroid/widget/ImageView;Ljava/lang/String;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        p(cVar, imageView, bitmapDecodeResource);
    }

    public static void r(nx4.c cVar, ImageView imageView, String str, Bitmap bitmap) {
        if (com.tencent.mm.sdk.platformtools.x8.D0("wx485a97c844086dc9", str)) {
            imageView.setImageResource(R.raw.icons_outlined_shake_gray);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.D0("wxaf060266bfa9a35c", str) && (imageView instanceof WeImageView)) {
            imageView.setImageResource(R.raw.icons_outlined_tv);
            ((WeImageView) imageView).setIconColor(cVar.g().getResources().getColor(R.color.FG_1));
        } else {
            if (imageView instanceof WeImageView) {
                ((WeImageView) imageView).setIconColor(cVar.g().getResources().getColor(R.color.a9e));
            }
            p(cVar, imageView, bitmap);
        }
    }

    public static void s(nx4.c cVar, TextView textView, String str) {
        Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(str, 2, is4.a.g(cVar.g()));
        if (bitmapGa != null && !bitmapGa.isRecycled()) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapGa);
            int dimension = (int) cVar.q().getDimension(R.dimen.ja);
            bitmapDrawable.setBounds(0, 0, dimension, dimension);
            textView.setCompoundDrawables(bitmapDrawable, null, null, null);
            return;
        }
        Resources resourcesQ = cVar.q();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bku));
        arrayList.add(resourcesQ);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "initWatermarkIcon", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Landroid/widget/TextView;Ljava/lang/String;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/ui/chatting/ChattingItemHelper", "initWatermarkIcon", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Landroid/widget/TextView;Ljava/lang/String;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(bitmapDecodeResource);
        int dimension2 = (int) cVar.q().getDimension(R.dimen.ja);
        bitmapDrawable2.setBounds(0, 0, dimension2, dimension2);
        textView.setCompoundDrawables(bitmapDrawable2, null, null, null);
    }

    public static boolean t(String str) {
        return ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Na(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void u(android.view.View r45) {
        /*
            Method dump skipped, instructions count: 1277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.l5.u(android.view.View):void");
    }

    public static void v(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str, long j16, long j17, String str2, int i16, boolean z16, long j18, String str3, int[] iArr, int i17, int i18, boolean z17) {
        x(cVar, i8Var, str, j16, j17, str2, i16, z16, j18, str3, iArr, i17, i18, z17, 0, false, false);
    }

    public static void w(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str, long j16, long j17, String str2, int i16, boolean z16, long j18, String str3, int[] iArr, int i17, int i18, boolean z17, int i19, boolean z18) {
        x(cVar, i8Var, str, j16, j17, str2, i16, z16, j18, str3, iArr, i17, i18, z17, i19, false, z18);
    }

    public static void x(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str, long j16, long j17, String str2, int i16, boolean z16, long j18, String str3, int[] iArr, int i17, int i18, boolean z17, int i19, boolean z18, boolean z19) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHelper", "[ImageGalleryUI] showImgGallery", null);
        Intent intent = new Intent(cVar.g(), (Class<?>) ImageGalleryUI.class);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMediaGalleryUIChatting()) == 1) {
            intent = new Intent(cVar.g(), (Class<?>) MediaGalleryContainerUI.class);
            d05.j0.a(intent, z15.j.class);
        }
        intent.putExtra("img_gallery_msg_id", j16);
        intent.putExtra("img_gallery_msg_svr_id", j17);
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        intent.putExtra("show_search_chat_content_result", ((tg) ((hx4.l1) iVar.a(hx4.l1.class))).f188143f);
        intent.putExtra("key_is_biz_chat", ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar.a(hx4.g.class))).f187075r);
        intent.putExtra("key_biz_chat_id", ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar.a(hx4.g.class))).o0());
        String strR = str2;
        intent.putExtra("img_gallery_talker", strR);
        intent.putExtra("img_gallery_chatroom_name", str3);
        intent.putExtra("img_gallery_left", iArr[0]);
        intent.putExtra("img_gallery_top", iArr[1]);
        intent.putExtra("img_gallery_width", i17);
        intent.putExtra("img_gallery_height", i18);
        intent.putExtra("img_gallery_enter_from_chatting_ui", true);
        intent.putExtra("img_gallery_enter_PhotoEditUI", z17);
        intent.putExtra("msg_type", i19);
        if (z18) {
            intent.putExtra("img_preview_only", true);
        }
        if (z19) {
            intent.putExtra("key_quote_msg_wait_send", 1);
        }
        intent.putExtra("img_gallery_enter_from_appbrand_service_chatting_ui", com.tencent.mm.storage.d3.z3(str2));
        String strV = cVar.v();
        if (i8Var.J0() == 1) {
            strR = cVar.r();
        }
        Bundle bundle = new Bundle();
        if (cVar.A()) {
            bundle.putInt("stat_scene", 2);
        } else {
            bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
        }
        bundle.putString("stat_msg_id", "msg_" + Long.toString(j17));
        bundle.putString("stat_chat_talker_username", strV);
        bundle.putString("stat_send_msg_user", strR);
        intent.putExtra("_stat_obj", bundle);
        intent.putExtra("img_gallery_session_id", h(j17, strR, strV));
        ao.a(intent, cVar.g());
        KV17560Reporter kV17560ReporterC = KV17560Reporter.c(cVar.g());
        kV17560ReporterC.f196445h = com.tencent.mm.sdk.platformtools.x8.q0(j17);
        kV17560ReporterC.f196446i = com.tencent.mm.ui.report.b0.Image;
        int i26 = bundle.getInt("stat_scene", 0);
        if (i26 == 1) {
            kV17560ReporterC.f196442e = com.tencent.mm.ui.report.d0.SingleChat;
            kV17560ReporterC.b(com.tencent.mm.ui.report.c0.EnterSingleChat);
        } else if (i26 == 2) {
            kV17560ReporterC.f196442e = com.tencent.mm.ui.report.d0.GroupChat;
            kV17560ReporterC.b(com.tencent.mm.ui.report.c0.EnterGroupChat);
        }
        kV17560ReporterC.a(intent);
        BaseChattingUIFragment baseChattingUIFragment = cVar.f315264l;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(baseChattingUIFragment, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "showImgGallery", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;JJLjava/lang/String;IZJLjava/lang/String;[IIIZIZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        baseChattingUIFragment.startActivity((Intent) arrayList.get(0));
        ie0.a.f(baseChattingUIFragment, "com/tencent/mm/ui/chatting/ChattingItemHelper", "showImgGallery", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;JJLjava/lang/String;IZJLjava/lang/String;[IIIZIZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.f315264l.overridePendingTransition(0, 0);
    }

    public static void y(View view, boolean z16, boolean z17) {
        if (view == null) {
            return;
        }
        if (!z16) {
            view.setTag(R.id.bpk, Boolean.FALSE);
            Map map = f189705a;
            if (((HashMap) map).get(Integer.valueOf(view.hashCode())) != null) {
                if (((WeakReference) ((HashMap) map).get(Integer.valueOf(view.hashCode()))).get() != null) {
                    ((Future) ((WeakReference) ((HashMap) map).get(Integer.valueOf(view.hashCode()))).get()).cancel(false);
                }
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "showUploadingPB", "(Landroid/view/View;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/ChattingItemHelper", "showUploadingPB", "(Landroid/view/View;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (!z17) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "showUploadingPB", "(Landroid/view/View;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/ChattingItemHelper", "showUploadingPB", "(Landroid/view/View;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setTag(R.id.bpk, Boolean.TRUE);
            return;
        }
        Object tag = view.getTag(R.id.bpi);
        if (tag != null && ((Long) tag).longValue() < nt0.kc.c() - 1000) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "showUploadingPB", "(Landroid/view/View;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/ChattingItemHelper", "showUploadingPB", "(Landroid/view/View;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setTag(R.id.bpk, Boolean.TRUE);
            return;
        }
        Object tag2 = view.getTag(R.id.bpk);
        if (tag2 != null && ((Boolean) tag2).booleanValue()) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "showUploadingPB", "(Landroid/view/View;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/ChattingItemHelper", "showUploadingPB", "(Landroid/view/View;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        k5 k5Var = new k5(view);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        de5.c cVarZ = t0Var.z(k5Var, 1000L, false);
        ((HashMap) f189705a).put(Integer.valueOf(view.hashCode()), new WeakReference(cVarZ));
    }
}
