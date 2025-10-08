package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.mmdata.rpt.WeGamePluginReportStruct;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.bm0;
import wq4.tl0;
import wq4.um2;

/* loaded from: classes7.dex */
public class yh extends a0 {
    public static int A;
    public static int B;
    public static int C;
    public static int D;
    public static int E;

    /* renamed from: x, reason: collision with root package name */
    public static int f193123x;

    /* renamed from: y, reason: collision with root package name */
    public static int f193124y;

    /* renamed from: z, reason: collision with root package name */
    public static int f193125z;

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f193126s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f193127t = false;

    /* renamed from: u, reason: collision with root package name */
    public int f193128u = 0;

    /* renamed from: v, reason: collision with root package name */
    public long f193129v = 0;

    /* renamed from: w, reason: collision with root package name */
    public boolean f193130w = false;

    public static String g0(com.tencent.mm.storage.i8 i8Var, Context context, int i16) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemBizFrom", "getReaderAppMsgContent: context is null", null);
            return null;
        }
        if (i8Var != null) {
            return rn0.f0.i(context, i16, i8Var.j(), i8Var.V0(), i8Var.getMsgId());
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemBizFrom", "getReaderAppMsgContent: msg is null", null);
        return null;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view == null || view.getTag() == null) {
            view = new zi(layoutInflater, R.layout.f44569u1);
            ph phVar = new ph();
            phVar.timeTV = (TextView) view.findViewById(R.id.f40375br1);
            phVar.historyMsgTip = view.findViewById(R.id.bm7);
            phVar.f192072b = (LinearLayout) view.findViewById(R.id.bkn);
            phVar.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            phVar.maskView = view.findViewById(R.id.bpa);
            phVar.f192075e = (TextView) view.findViewById(R.id.bix);
            view.setTag(phVar);
        }
        s0(layoutInflater.getContext());
        return view;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean L(MenuItem menuItem, final nx4.c cVar, final gt gtVar) throws UnsupportedEncodingException {
        String str;
        boolean z16;
        Map mapW;
        final com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
        this.f193129v = com.tencent.mm.sdk.platformtools.x8.i1();
        try {
            mapW = rn0.q.w(i8Var.j());
        } catch (Exception unused) {
        }
        int i16 = mapW != null ? Integer.parseInt((String) mapW.get(".msg.appmsg.mmreader.category.item.itemshowtype")) : -1;
        final int i17 = i16;
        int itemId = menuItem.getItemId();
        if (itemId == 111) {
            com.tencent.mm.ui.chatting.manager.z.a(i8Var, cVar.g(), new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.yh$$a
                @Override // java.lang.Runnable
                public final void run() {
                    yh yhVar = this.f193131d;
                    yhVar.getClass();
                    int i18 = i17;
                    com.tencent.mm.storage.i8 i8Var2 = i8Var;
                    nx4.c cVar2 = cVar;
                    if (i18 != 5) {
                        if (gtVar.E != 19) {
                            yhVar.a0(cVar2, i8Var2);
                            return;
                        }
                        xi1.h hVar = xi1.h.f423997a;
                        rn0.o0 o0VarE = hVar.e(i8Var2.j(), yhVar.f193128u);
                        FinderObject finderObjectD = hVar.d(o0VarE.f347380g, o0VarE.f347379f);
                        if (finderObjectD == null) {
                            tw4.u7.g(cVar2.g(), cVar2.g().getResources().getString(R.string.ajl));
                            return;
                        } else {
                            if (!(cVar2.g() instanceof AppCompatActivity)) {
                                tw4.u7.g(cVar2.g(), cVar2.g().getResources().getString(R.string.ajl));
                                return;
                            }
                            ((f12.m2) ((pp2.w9) bv4.n0.c(pp2.w9.class))).fa((AppCompatActivity) cVar2.g(), finderObjectD, null, 1, 0, null);
                            return;
                        }
                    }
                    Map mapW2 = rn0.q.w(i8Var2.j());
                    if (mapW2 == null) {
                        yhVar.a0(cVar2, i8Var2);
                        return;
                    }
                    String str2 = "";
                    if (yhVar.f193128u != 0) {
                        str2 = yhVar.f193128u + "";
                    }
                    String prefix = ".msg.appmsg.mmreader.category.item" + str2;
                    pp2.ca caVar = (pp2.ca) bv4.n0.c(pp2.ca.class);
                    AppCompatActivity activity = (AppCompatActivity) cVar2.g();
                    ((com.tencent.mm.plugin.finder.service.o4) caVar).getClass();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    kotlin.jvm.internal.o.g(prefix, "prefix");
                    um2 um2VarR = pp2.h4.r(prefix, mapW2);
                    boolean z17 = false;
                    if (um2VarR != null) {
                        rn0.q qVarI = com.tencent.mm.plugin.finder.assist.r7.f97042a.i(um2VarR);
                        Intent intent = new Intent();
                        intent.putExtra("Retr_Msg_Type", 18);
                        intent.putExtra("Multi_Retr", true);
                        intent.putExtra("Retr_Msg_content", rn0.q.t(qVarI, null, null));
                        intent.putExtra("Retr_go_to_chattingUI", false);
                        intent.putExtra("Retr_show_success_tips", true);
                        oq4.l.u(activity, ".ui.transmit.MsgRetransmitUI", intent, null);
                        z17 = true;
                    }
                    if (z17) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "biz enter origin logic", null);
                    yhVar.a0(cVar2, i8Var2);
                }
            });
        } else if (itemId == 114) {
            String strG0 = g0(i8Var, cVar.g(), 0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strG0)) {
                com.tencent.mm.ui.chatting.ac.b(i8Var, strG0, cVar.g(), 128);
            }
        } else if (itemId == 126) {
            if (i17 == 5) {
                Map mapW2 = rn0.q.w(i8Var.j());
                if (mapW2 != null) {
                    if (this.f193128u == 0) {
                        str = "";
                    } else {
                        str = this.f193128u + "";
                    }
                    String prefix = ".msg.appmsg.mmreader.category.item" + str;
                    pp2.ca caVar = (pp2.ca) bv4.n0.c(pp2.ca.class);
                    AppCompatActivity activity = (AppCompatActivity) cVar.g();
                    ((com.tencent.mm.plugin.finder.service.o4) caVar).getClass();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    kotlin.jvm.internal.o.g(prefix, "prefix");
                    um2 um2VarR = pp2.h4.r(prefix, mapW2);
                    if (um2VarR != null) {
                        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                        tl0 tl0Var = new tl0();
                        bm0 bm0Var = new bm0();
                        bm0Var.e(nt0.w1.s());
                        bm0Var.d(um2VarR.getString(0));
                        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        bm0Var.c(System.currentTimeMillis());
                        tl0Var.o(bm0Var);
                        tl0Var.g(um2VarR);
                        dl.d4 d4Var = doFavoriteEvent.f51437g;
                        d4Var.f212560d = "";
                        d4Var.f212557a = tl0Var;
                        d4Var.f212559c = 20;
                        d4Var.f212565i = activity;
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFavLogic", "publish fav event, id:" + um2VarR.getString(0), null);
                        doFavoriteEvent.e();
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "finder enter fav success!", null);
                    } else {
                        com.tencent.mm.ui.chatting.l5.a(this.f193129v, this.f193128u, cVar.g(), cVar.f315264l, null, i8Var);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "finder:values null", null);
                    com.tencent.mm.ui.chatting.l5.a(this.f193129v, this.f193128u, cVar.g(), cVar.f315264l, null, i8Var);
                }
            } else {
                com.tencent.mm.ui.chatting.l5.a(this.f193129v, this.f193128u, cVar.g(), cVar.f315264l, null, i8Var);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            return false;
        }
        this.f193128u = gtVar.B;
        int iC = gtVar.c();
        rn0.k0 k0VarGa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j());
        this.f193130w = false;
        int i16 = this.f193128u;
        if (i16 >= 0) {
            LinkedList linkedList = k0VarGa.f347349i;
            if (i16 < linkedList.size() && vt0.m.a(((rn0.q0) linkedList.get(this.f193128u)).f347520r)) {
                this.f193130w = true;
            }
        }
        if (!this.f193126s.D() && !com.tencent.mm.ui.chatting.j3.i(i8Var)) {
            g4Var.c(iC, 111, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        boolean z16 = 19 == gtVar.E;
        oq4.l.g("favorite");
        if (!this.f193130w && !z16) {
            g4Var.c(iC, 126, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
        }
        g4Var.c(iC, 100, 0, this.f193126s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean X() {
        return false;
    }

    public final void Z(gt gtVar, rn0.q0 q0Var, com.tencent.mm.storage.i8 i8Var) {
        int i16;
        Bundle bundle = new Bundle();
        int iA = nt0.e2.a(w(this.f193126s, i8Var), this.f193126s.v());
        if (iA != 1) {
            i16 = 2;
            if (iA != 2) {
                i16 = (iA == 6 || iA == 7) ? 5 : 0;
            }
        } else {
            i16 = 3;
        }
        bundle.putString("share_report_pre_msg_url", q0Var.f347509e);
        bundle.putString("share_report_pre_msg_title", q0Var.f347508d);
        bundle.putString("share_report_pre_msg_desc", q0Var.f347515n);
        bundle.putString("share_report_pre_msg_icon_url", rn0.f0.j(q0Var));
        bundle.putString("share_report_pre_msg_appid", "");
        bundle.putInt("share_report_from_scene", i16);
        if (i16 == 5) {
            bundle.putString("share_report_biz_username", this.f193126s.v());
        }
        gtVar.D = bundle;
    }

    public final void a0(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        boolean z16 = this.f193130w;
        if (!z16) {
            String strG0 = g0(i8Var, cVar.g(), this.f193128u);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strG0)) {
                return;
            }
            Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
            intent.putExtra("Retr_Msg_content", strG0);
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Biz_Msg_Selected_Msg_Index", this.f193128u);
            intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
            intent.putExtra("Retr_MsgTalker", i8Var.V0());
            intent.putExtra("Retr_MsgFromScene", 1);
            String strV0 = i8Var.V0();
            String strA = nt0.k2.a("" + i8Var.P0());
            intent.putExtra("reportSessionId", strA);
            nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
            i2VarC.i("prePublishId", "msg_" + i8Var.P0());
            i2VarC.i("preUsername", strV0);
            i2VarC.i("preChatName", strV0);
            i2VarC.i("preMsgIndex", Integer.valueOf(this.f193128u));
            i2VarC.i("sendAppMsgScene", 1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "doRestransmit", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cVar.W((Intent) arrayList.get(0));
            ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "doRestransmit", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemBizFrom", "transmitAppBrandMsg not AppBrandMsg!", null);
            return;
        }
        int i16 = this.f193128u;
        Activity activityG = cVar.g();
        String strJ = i8Var.j();
        String strV02 = i8Var.V0();
        long msgId = i8Var.getMsgId();
        long jP0 = i8Var.P0();
        Map map = com.tencent.mm.ui.chatting.l5.f189705a;
        rn0.k0 k0VarGa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(msgId, strJ);
        if (i16 >= 0) {
            LinkedList linkedList = k0VarGa.f347349i;
            if (i16 < linkedList.size()) {
                rn0.q0 q0Var = (rn0.q0) linkedList.get(i16);
                String strT = rn0.q.t(com.tencent.mm.ui.chatting.w3.a(strV02, q0Var), null, null);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strT)) {
                    return;
                }
                HashMap map2 = new HashMap();
                map2.put("desc", q0Var.f347515n);
                map2.put("type", 2);
                map2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, q0Var.f347508d);
                map2.put(ConstantsKinda.INTENT_LITEAPP_APPID, q0Var.f347524v);
                map2.put("pkg_type", Integer.valueOf(q0Var.f347523u));
                map2.put("pkg_version", Integer.valueOf(q0Var.f347522t));
                map2.put("img_url", q0Var.f347525w);
                map2.put("is_dynamic", Boolean.FALSE);
                map2.put("cache_key", "");
                map2.put(ConstantsKinda.INTENT_LITEAPP_PATH, q0Var.f347521s);
                Intent intent2 = new Intent(activityG, (Class<?>) MsgRetransmitUI.class);
                intent2.putExtra("appbrand_params", map2);
                intent2.putExtra("Retr_Msg_content", strT);
                intent2.putExtra("Retr_Msg_Type", 2);
                intent2.putExtra("Retr_Biz_Msg_Selected_Msg_Index", i16);
                intent2.putExtra("Retr_Msg_Id", msgId);
                intent2.putExtra("Retr_MsgTalker", strV02);
                intent2.putExtra("Retr_MsgFromScene", 3);
                String strA2 = nt0.k2.a("" + jP0);
                intent2.putExtra("reportSessionId", strA2);
                nt0.i2 i2VarC2 = nt0.k2.d().c(strA2, true);
                i2VarC2.i("prePublishId", "msg_" + jP0);
                i2VarC2.i("preUsername", strV02);
                i2VarC2.i("preChatName", strV02);
                i2VarC2.i("preMsgIndex", Integer.valueOf(i16));
                i2VarC2.i("sendAppMsgScene", 1);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(activityG, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "transmitAppBrandMsg", "(ILandroid/content/Context;Ljava/lang/String;Ljava/lang/String;JJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activityG.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(activityG, "com/tencent/mm/ui/chatting/ChattingItemHelper", "transmitAppBrandMsg", "(ILandroid/content/Context;Ljava/lang/String;Ljava/lang/String;JJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
    }

    public final void b0(ph phVar, int i16, rn0.q0 q0Var, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.ui.chatting.adapter.q qVar, rn0.p0 p0Var) throws Resources.NotFoundException {
        xi1.h hVar = xi1.h.f423997a;
        rn0.o0 o0VarE = hVar.e(q0Var.M, 0);
        if (!((com.tencent.mm.sdk.platformtools.x8.K0(q0Var.D) || com.tencent.mm.sdk.platformtools.x8.K0(q0Var.N)) ? false : true)) {
            View view = phVar.f192082l.f192167d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSpecialLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSpecialLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            qh qhVar = phVar.f192082l;
            View view2 = qhVar.f192175l;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSpecialLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSpecialLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            qhVar.f192170g.setText(o0VarE.f347383m);
            TextView textView = qhVar.f192170g;
            TextPaint paint = textView != null ? textView.getPaint() : null;
            if (paint != null) {
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextPaint paint2 = textView != null ? textView.getPaint() : null;
            if (paint2 != null) {
                paint2.setStrokeWidth(0.8f);
            }
            qhVar.f192171h.setText(o0VarE.f347377d);
            qhVar.f192172i.setText("");
            hVar.j(((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).f(o0VarE.f347380g), qhVar.f192173j, qhVar.f192174k);
            qhVar.f191989a.setTag(R.id.bph, o0VarE.f347380g);
            hVar.f(o0VarE.f347379f, o0VarE.f347380g, new ai(this, o0VarE, phVar));
            yi1.e.f437041a.g(qhVar.f191989a, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 6), true, p0Var.f347349i.size() <= 1);
            hVar.h(qhVar.f192169f, qhVar.f192168e, o0VarE.f347389s);
            k0(phVar, q0Var, i8Var, qVar, p0Var, qhVar.f191989a);
            qhVar.f191989a.setOnClickListener(new bi(this, i16, o0VarE, p0Var));
            return;
        }
        View view3 = phVar.f192082l.f192167d;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        qh qhVar2 = phVar.f192082l;
        View view4 = qhVar2.f192175l;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i16 == 1) {
            View view5 = qhVar2.f192181r;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = qhVar2.f192178o;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            qhVar2.f192182s.setText(q0Var.f347508d);
            qhVar2.f192183t.setVisibility(8);
            TextView textView2 = qhVar2.f192179p;
            TextPaint paint3 = textView2 != null ? textView2.getPaint() : null;
            if (paint3 != null) {
                paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextPaint paint4 = textView2 != null ? textView2.getPaint() : null;
            if (paint4 != null) {
                paint4.setStrokeWidth(0.8f);
            }
            yi1.e.f437041a.g(qhVar2.f192181r, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4), false, true);
        } else {
            View view7 = qhVar2.f192181r;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = qhVar2.f192178o;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopMpLive", "(Lcom/tencent/mm/message/BizLiveXmlObject;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            qhVar2.f192179p.setText(q0Var.f347508d);
            qhVar2.f192180q.setVisibility(8);
        }
        hVar.l(qhVar2.f192177n, q0Var.N);
        l0(qhVar2.f192176m, E);
        yi1.e.f437041a.g(qhVar2.f191989a, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4), true, false);
        k0(phVar, q0Var, i8Var, qVar, p0Var, qhVar2.f191989a);
        hVar.j(((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).f(o0VarE.f347380g), qhVar2.f192184u, qhVar2.f192185v);
        qhVar2.f191989a.setTag(R.id.bph, o0VarE.f347380g);
        hVar.f(o0VarE.f347379f, o0VarE.f347380g, new mi(this, o0VarE, phVar, i16));
        qhVar2.f191989a.setOnClickListener(new zh(this, i16, o0VarE, p0Var));
    }

    public final void c0(ph phVar, int i16, rn0.q0 q0Var, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.ui.chatting.adapter.q qVar, rn0.p0 p0Var) throws Exception {
        phVar.f192073c.f192716h.setVisibility(i16 > 1 ? 8 : 0);
        th thVar = phVar.f192073c;
        thVar.f192717i.setVisibility((i16 > 1 || com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f347515n)) ? 8 : 0);
        thVar.f192715g.setVisibility(i16 > 1 ? 0 : 8);
        thVar.f192719k.setVisibility(8);
        if (i16 == 1) {
            thVar.f192718j.setBackgroundResource(R.drawable.f38042o4);
            View view = thVar.f192714f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSlot", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSlot", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = thVar.f192714f;
            int i17 = com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f347513i) ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSlot", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSlot", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            thVar.f192718j.setBackgroundResource(R.drawable.f38043o5);
            thVar.f192715g.setTextColor(this.f193126s.g().getResources().getColor(R.color.f36133vk));
            thVar.f192715g.setBackgroundResource(R.drawable.f38748ap3);
            thVar.f192715g.getPaint().setFakeBoldText(true);
        }
        l0(thVar.f192713e, C);
        l0(thVar.f192718j, C);
        if (com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f347513i)) {
            thVar.f192717i.setMaxLines(100);
            View view3 = thVar.f192713e;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSlot", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSlot", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            thVar.f192716h.setVisibility(0);
            thVar.f192717i.setVisibility(com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f347515n) ? 8 : 0);
            if (i16 == 1) {
                thVar.f192714f.setBackgroundResource(R.drawable.bc9);
            } else {
                thVar.f192714f.setBackgroundResource(R.drawable.f38027np);
            }
            View view4 = thVar.f192714f;
            int i18 = f193125z;
            view4.setPadding(i18, i18, i18, i18);
            thVar.f192718j.setVisibility(8);
        } else {
            View view5 = thVar.f192713e;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSlot", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "fillingTopSlot", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;ILcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/message/BizMMReader;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            j0(q0Var.f347513i, thVar.f192712d, i8Var.getType(), true, false, false, 0, C, new hi(this, i16, phVar));
            thVar.f192714f.setBackgroundResource(R.drawable.f38019nh);
            View view6 = thVar.f192714f;
            int i19 = f193125z;
            view6.setPadding(i19, f193124y, i19, i19);
            thVar.f192718j.setVisibility(0);
            thVar.f192717i.setMaxLines(30);
        }
        thVar.f192717i.setText(q0Var.f347515n);
        bk1.a aVar = bk1.a.f16586a;
        aVar.g(q0Var.f347508d, thVar.f192716h, q0Var, 2);
        aVar.g(q0Var.f347508d, thVar.f192715g, q0Var, 21);
        int i26 = q0Var.f347517p;
        if (i26 != 0 && i26 != 1) {
            thVar.f192715g.setVisibility(4);
        }
        k0(phVar, q0Var, i8Var, qVar, p0Var, thVar.f191989a);
        if (com.tencent.mm.storage.d3.C4(i8Var.V0())) {
            if ((i8Var.F & 16384) != 0) {
                return;
            }
            String str = q0Var.f347509e;
            WeGamePluginReportStruct weGamePluginReportStruct = new WeGamePluginReportStruct();
            weGamePluginReportStruct.f60004d = 1L;
            weGamePluginReportStruct.f60005e = 2L;
            weGamePluginReportStruct.f60006f = weGamePluginReportStruct.b("BizContent", str, true);
            weGamePluginReportStruct.k();
        }
    }

    public final void d0(ph phVar, int i16, rn0.q0 q0Var, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.ui.chatting.adapter.q qVar, rn0.p0 p0Var) throws Exception {
        if (com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f347508d)) {
            phVar.f192081k.f192799e.setVisibility(8);
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(q0Var.T)) {
                phVar.f192081k.f192798d.setVisibility(8);
                phVar.f192081k.f192799e.setMinHeight(is4.a.b(this.f193126s.g(), 90));
            } else {
                phVar.f192081k.f192798d.setVisibility(0);
                uh uhVar = phVar.f192081k;
                uhVar.f192798d.b(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Sa(this.f193126s.g(), q0Var.T, (int) uhVar.f192798d.getTextSize()));
                uhVar.f192798d.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
                uhVar.f192798d.getPaint().setStrokeWidth(0.8f);
                uhVar.f192799e.setMinHeight(0);
            }
            MMNeat7extView mMNeat7extView = phVar.f192081k.f192799e;
            mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(this.f193126s.g())));
            uh uhVar2 = phVar.f192081k;
            uhVar2.f192799e.setVisibility(0);
            uhVar2.f192799e.b(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Sa(this.f193126s.g(), q0Var.f347508d, (int) uhVar2.f192799e.getTextSize()));
            int iE = yi1.e.f437041a.e(this.f193126s.g()) - ((int) (is4.a.g(this.f193126s.g()) * 80.0f));
            rb5.a aVarI = uhVar2.f192799e.i(iE, Integer.MAX_VALUE);
            rb5.a aVarI2 = uhVar2.f192798d.i(iE, Integer.MAX_VALUE);
            int i17 = aVarI != null ? ((NeatLayout) aVarI).L + 0 : 0;
            int iMin = aVarI2 != null ? Math.min(((NeatLayout) aVarI2).L, 2) + 0 : 0;
            int i18 = i17 + iMin;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) uhVar2.f192799e.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) uhVar2.f192798d.getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) uhVar2.f192801g.getLayoutParams();
            if (i18 <= 5) {
                uhVar2.f192800f.setVisibility(8);
                layoutParams3.gravity = 16;
                uhVar2.f192801g.setLayoutParams(layoutParams3);
            } else {
                uhVar2.f192799e.setMaxLines(5 - iMin);
                uhVar2.f192800f.setVisibility(0);
                layoutParams3.gravity = 48;
                uhVar2.f192801g.setLayoutParams(layoutParams3);
                uhVar2.f192800f.setText(R.string.m79);
                uhVar2.f192800f.setClickable(false);
            }
            if (i18 <= 2) {
                uhVar2.f192799e.setTextGravity(17);
                uhVar2.f192798d.setTextGravity(17);
                layoutParams.gravity = 17;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(q0Var.T)) {
                    layoutParams2.gravity = 17;
                }
            } else {
                uhVar2.f192799e.setTextGravity(8388627);
                uhVar2.f192798d.setTextGravity(8388627);
                layoutParams.gravity = 8388627;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(q0Var.T)) {
                    layoutParams2.gravity = 8388627;
                }
            }
            uhVar2.f192799e.setLayoutParams(layoutParams);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(q0Var.T)) {
                uhVar2.f192798d.setLayoutParams(layoutParams2);
            }
        }
        if (i16 > 1) {
            phVar.f192081k.f191989a.setBackgroundResource(R.drawable.f38027np);
        } else {
            phVar.f192081k.f191989a.setBackgroundResource(R.drawable.bc9);
        }
        k0(phVar, q0Var, i8Var, qVar, p0Var, phVar.f192081k.f191989a);
    }

    public final String e0(int i16) {
        Activity activityG = this.f193126s.g();
        return i16 != 5 ? i16 != 7 ? i16 != 8 ? activityG.getResources().getString(R.string.f46827b15) : activityG.getResources().getString(R.string.b16) : activityG.getResources().getString(R.string.b1e) : activityG.getResources().getString(R.string.b1d);
    }

    public final com.tencent.mm.sdk.platformtools.q3 f0() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a;
        }
        return null;
    }

    public final void h0(String str, ImageView imageView, int i16, int i17, int i18, String str2, xp4.k0 k0Var) throws Throwable {
        String strB = vj.c.b(str, 3, true);
        vu0.a aVarB = vu0.a.b();
        wu0.f fVar = new wu0.f();
        fVar.f417303x = f0();
        fVar.f417296q = R.color.f35653i1;
        fVar.f417281b = true;
        fVar.f417289j = i17;
        fVar.f417290k = i18;
        fVar.f417305z = new xp4.m0(2);
        fVar.A = new xp4.v(2);
        fVar.f417285f = au.a.b(strB);
        aVarB.k(strB, imageView, fVar.a(), null, new xp4.l0(2, 0, 0, null, k0Var));
    }

    public final void i0(String str, ImageView imageView, int i16, int i17) throws Throwable {
        vu0.a aVarB = vu0.a.b();
        wu0.f fVar = new wu0.f();
        fVar.f417303x = f0();
        fVar.f417280a = true;
        fVar.f417294o = R.color.f35653i1;
        fVar.f417289j = i16;
        fVar.f417290k = i17;
        fVar.f417288i = 4;
        aVarB.k(str, imageView, fVar.a(), null, new xp4.l0(0, 0, null, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0c42  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0c57  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0cb6  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0d09  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0d72  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0d99  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0daf  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0dd5  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0dfe  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0e0b  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0e23  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0e4c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0e73  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0ea5  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0f05  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0f31 A[ORIG_RETURN, RETURN] */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r53, nx4.c r54, com.tencent.mm.storage.i8 r55, java.lang.String r56) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.yh.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }

    public final void j0(String str, ImageView imageView, int i16, boolean z16, boolean z17, boolean z18, int i17, int i18, xp4.k0 k0Var) throws Throwable {
        String strB = vj.c.b(str, 3, true);
        int i19 = z16 ? R.drawable.bww : R.drawable.bwv;
        if (z17) {
            i19 = R.drawable.cig;
        } else if (z18) {
            i19 = R.drawable.cih;
        }
        boolean z19 = !z16;
        int i26 = z16 ? R.drawable.f37776gs : R.drawable.f37775gr;
        float dimensionPixelSize = this.f193126s.g().getResources().getDimensionPixelSize(R.dimen.f37048s4);
        if (z17 || z18) {
            dimensionPixelSize = this.f193126s.g().getResources().getDimensionPixelSize(R.dimen.akv);
        }
        float f16 = dimensionPixelSize;
        int iE = yi1.e.f437041a.e(imageView.getContext()) - ((int) (is4.a.g(imageView.getContext()) * (((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f193126s.f315255c.a(hx4.w.class))).R ? 72 : 32)));
        if (i17 > 0) {
            iE = i17;
        }
        vu0.a aVarB = vu0.a.b();
        wu0.f fVar = new wu0.f();
        fVar.f417296q = i26;
        fVar.f417281b = true;
        fVar.C = i19 + "";
        fVar.f417289j = iE;
        fVar.f417290k = i18;
        fVar.f417303x = f0();
        fVar.f417305z = new xp4.m0(2);
        fVar.A = new xp4.v(2);
        fVar.f417285f = au.a.b(strB);
        aVarB.k(strB, imageView, fVar.a(), null, new xp4.l0(2, iE, i18, true, z19, f16, k0Var, f0(), z17, z18));
    }

    public final void k0(ph phVar, rn0.q0 q0Var, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.ui.chatting.adapter.q qVar, rn0.p0 p0Var, View view) {
        gt gtVar;
        String strQ0 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f193126s.f315255c.a(hx4.g.class))).q0(q0Var.f347509e);
        if (TextUtils.isEmpty(strQ0)) {
            gtVar = new gt(i8Var, false, qVar, q0Var.f347509e, false, this.f193126s.u(), p0Var.f347346f, p0Var.f347347g, q0Var.f347508d);
            Z(gtVar, q0Var, i8Var);
            view.setOnClickListener(x(this.f193126s));
        } else {
            gtVar = new gt(i8Var, false, qVar, q0Var.f347509e, false, this.f193126s.u(), p0Var.f347346f, p0Var.f347347g, q0Var.f347508d, strQ0, (String) null, false, false);
            view.setOnClickListener(o(this.f193126s));
        }
        gtVar.A = i8Var.P0();
        gtVar.B = 0;
        gtVar.E = q0Var.f347516o;
        gtVar.F = q0Var.f347508d;
        gtVar.G = rn0.f0.j(q0Var);
        view.setTag(gtVar);
        if (vt0.m.a(q0Var.f347520r)) {
            String strV = this.f193126s.v();
            Map map = com.tencent.mm.ui.chatting.l5.f189705a;
            view.setOnClickListener(new com.tencent.mm.ui.chatting.h5(q0Var, strV));
        }
        long msgId = i8Var.getMsgId();
        String strV0 = i8Var.V0();
        long jP0 = i8Var.P0();
        if (5 == q0Var.f347516o) {
            view.setOnClickListener(new di(this, q0Var, 0, msgId, strV0, jP0));
        }
        view.setOnLongClickListener(q(this.f193126s));
        view.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f193126s.f315255c.a(hx4.w.class))).f186784s1);
    }

    public final void l0(View view, int i16) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i16;
        view.setLayoutParams(layoutParams);
    }

    public final void m0(nh nhVar, int i16, int i17, int i18, List list) {
        int i19;
        if (i18 != 1 || (i16 != 5 && i16 != 8 && i16 != 0)) {
            View view = nhVar.f191885b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setItemLineAndPadding", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;IIILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setItemLineAndPadding", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;IIILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (i18 > 1) {
                rn0.q0 q0Var = (rn0.q0) list.get(i18 - 1);
                rn0.q0 q0Var2 = (rn0.q0) list.get(i18);
                int i26 = q0Var.f347516o;
                if ((i26 == 7 || i26 == 5 || i26 == 6 || !com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f347513i)) && ((i19 = q0Var2.f347516o) == 7 || i19 == 5 || i19 == 6 || !com.tencent.mm.sdk.platformtools.x8.K0(q0Var2.f347513i))) {
                    p0(nhVar.f191885b, A);
                } else {
                    p0(nhVar.f191885b, f193125z);
                }
            } else {
                p0(nhVar.f191885b, f193125z);
            }
        } else if (i16 == 0 && com.tencent.mm.sdk.platformtools.x8.K0(((rn0.q0) list.get(0)).f347513i)) {
            View view2 = nhVar.f191885b;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setItemLineAndPadding", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;IIILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setItemLineAndPadding", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;IIILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            p0(nhVar.f191885b, f193125z);
        } else {
            View view3 = nhVar.f191885b;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setItemLineAndPadding", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;IIILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setItemLineAndPadding", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;IIILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (i18 == 1) {
            if (i18 != i17 - 1) {
                nhVar.f191886c.setPadding(0, f193125z, 0, f193123x);
                return;
            }
            View view4 = nhVar.f191886c;
            int i27 = f193125z;
            view4.setPadding(0, i27, 0, i27);
            return;
        }
        if (i18 == i17 - 1) {
            nhVar.f191886c.setPadding(0, f193123x, 0, f193125z);
            return;
        }
        View view5 = nhVar.f191886c;
        int i28 = f193123x;
        view5.setPadding(0, i28, 0, i28);
    }

    public final void n0(ph phVar, nh nhVar, rn0.q0 q0Var, com.tencent.mm.storage.i8 i8Var, int i16, boolean z16) {
        View view = nhVar.f191893j;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setPlayIcon", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;Lcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setPlayIcon", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;Lcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i17 = q0Var.f347516o;
        if (i17 == 5) {
            nhVar.f191891h.setVisibility(0);
            if (z16) {
                nhVar.f191891h.setImageResource(R.drawable.f37808i1);
            } else {
                nhVar.f191891h.setImageResource(R.drawable.f37808i1);
            }
            nhVar.f191891h.setOnClickListener(new ci(this, nhVar));
        } else if (i17 == 6) {
            nhVar.f191891h.setVisibility(0);
            if (z16) {
                if (com.tencent.mm.plugin.brandservice.ui.timeline.j3.a(i8Var.getMsgId(), i16).equals(pz4.l.c(null))) {
                    nhVar.f191891h.setImageResource(R.drawable.f38008n4);
                } else {
                    nhVar.f191891h.setImageResource(R.drawable.f38009n5);
                }
            } else if (com.tencent.mm.plugin.brandservice.ui.timeline.j3.a(i8Var.getMsgId(), i16).equals(pz4.l.c(null))) {
                nhVar.f191891h.setImageResource(R.raw.chatting_item_biz_music_pause_loading_icon);
            } else {
                nhVar.f191891h.setImageResource(R.raw.chatting_item_biz_music_play_loading_icon);
            }
            o0(this.f193126s, nhVar.f191891h, i8Var, i16, q0Var.f347513i);
        } else if (i17 == 7) {
            nhVar.f191891h.setVisibility(8);
            View view2 = nhVar.f191893j;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setPlayIcon", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;Lcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "setPlayIcon", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizItemHolder;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommSlot;Lcom/tencent/mm/message/BizReaderItem;Lcom/tencent/mm/storage/MsgInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Drawable drawable = nhVar.f191892i.getDrawable();
            if (drawable instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
                if (animationDrawable.isRunning()) {
                    animationDrawable.stop();
                }
            }
            if (com.tencent.mm.plugin.brandservice.ui.timeline.j3.a(i8Var.getMsgId(), i16).equals(pz4.l.c(null))) {
                nhVar.f191892i.setImageResource(R.drawable.f37810i3);
                if (nhVar.f191892i.getDrawable() instanceof AnimationDrawable) {
                    ((AnimationDrawable) nhVar.f191892i.getDrawable()).start();
                }
            } else {
                nhVar.f191892i.setImageResource(R.drawable.f37809i2);
            }
            o0(this.f193126s, nhVar.f191892i, i8Var, i16, q0Var.f347513i);
        } else {
            nhVar.f191891h.setVisibility(8);
        }
        int iB = is4.a.b(this.f193126s.g(), 26);
        int i18 = q0Var.f347516o;
        if (i18 == 7) {
            iB = is4.a.b(this.f193126s.g(), 32);
        } else if (i18 == 5) {
            iB = is4.a.b(this.f193126s.g(), 24);
        }
        ImageView imageView = nhVar.f191891h;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = iB;
        layoutParams.height = iB;
        imageView.setLayoutParams(layoutParams);
    }

    public final void o0(nx4.c cVar, ImageView imageView, com.tencent.mm.storage.i8 i8Var, int i16, String str) {
        i3 i3Var = new i3();
        i3Var.f191454b = i8Var.getMsgId();
        i3Var.f191455c = i8Var.P0();
        i3Var.f191461i = i16;
        i3Var.f191460h = i8Var.j();
        i3Var.f191456d = com.tencent.mm.plugin.brandservice.ui.timeline.j3.a(i3Var.f191454b, i3Var.f191461i);
        i3Var.f191459g = x74.l.d(w(cVar, i8Var));
        i3Var.f191464l = true;
        i3Var.f191465m = 2;
        i3Var.f191462j = w(cVar, i8Var);
        imageView.setTag(i3Var);
        imageView.setOnClickListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f193126s.f315255c.a(hx4.w.class))).f186792y1);
    }

    public final void p0(View view, int i16) {
        if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.rightMargin = i16;
            view.setLayoutParams(layoutParams);
        } else if (view.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.rightMargin = i16;
            view.setLayoutParams(layoutParams2);
        }
    }

    public final void q0(View view, oh ohVar, boolean z16) {
        if (!z16) {
            View view2 = ohVar.f191989a;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "showTopSlot", "(Landroid/view/View;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommTopSlot;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "showTopSlot", "(Landroid/view/View;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommTopSlot;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        if (ohVar.f191989a == null) {
            ohVar.a(view);
        }
        View view3 = ohVar.f191989a;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "showTopSlot", "(Landroid/view/View;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommTopSlot;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom", "showTopSlot", "(Landroid/view/View;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$BizCommTopSlot;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void r0(ph phVar, int i16, int i17, rn0.q0 q0Var) {
        boolean z16 = false;
        boolean z17 = i16 == 5;
        q0(phVar.f192072b, phVar.f192076f, z17);
        boolean z18 = i16 == 8 && q0Var.f347529y0 == 1 && q0Var.C >= 3;
        q0(phVar.f192072b, phVar.f192078h, z18);
        if (z18) {
            z17 = true;
        }
        boolean z19 = i16 == 8 && !z18;
        q0(phVar.f192072b, phVar.f192077g, z19);
        if (z19) {
            z17 = true;
        }
        boolean z26 = i16 == 7;
        q0(phVar.f192072b, phVar.f192079i, z26);
        if (z26) {
            z17 = true;
        }
        boolean z27 = i16 == 6;
        q0(phVar.f192072b, phVar.f192080j, z27);
        if (z27) {
            z17 = true;
        }
        boolean z28 = i16 == 10;
        q0(phVar.f192072b, phVar.f192081k, z28);
        if (z28) {
            z17 = true;
        }
        boolean z29 = i16 == 19 && xi1.h.f423997a.b(q0Var.M, 0);
        q0(phVar.f192072b, phVar.f192082l, z29);
        if (z29) {
            z17 = true;
        }
        LinearLayout linearLayout = phVar.f192072b;
        if (!z17 && i17 > 0) {
            z16 = true;
        }
        q0(linearLayout, phVar.f192073c, z16);
    }

    public void s0(Context context) {
        if (f193123x == 0 || com.tencent.mm.ui.oj.Q()) {
            f193123x = context.getResources().getDimensionPixelSize(R.dimen.f36735j3);
            f193124y = context.getResources().getDimensionPixelSize(R.dimen.f36695hx);
            f193125z = context.getResources().getDimensionPixelSize(R.dimen.f36677hf);
            B = context.getResources().getDimensionPixelSize(R.dimen.f37045s1);
            A = context.getResources().getDimensionPixelSize(R.dimen.f37043rz);
            com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(context);
            int i16 = pgVarA.f196354a;
            int i17 = pgVarA.f196355b;
            int iG = (i16 < i17 ? i16 : i17) - ((int) (is4.a.g(context) * 32.0f));
            C = (int) (iG / 2.35d);
            int i18 = (int) (iG / 1.7777778f);
            D = i18;
            E = i18;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "updatePadding w:%d h:%d coverWidth:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iG));
        }
    }
}
