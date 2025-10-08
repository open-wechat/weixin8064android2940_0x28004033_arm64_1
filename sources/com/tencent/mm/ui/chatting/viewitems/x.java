package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidExposeStruct;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import org.json.JSONException;
import wq4.a21;
import wq4.hp1;
import wq4.jp1;
import wq4.qx3;
import wq4.s12;
import wq4.vh1;
import wq4.vp3;

/* loaded from: classes9.dex */
public final class x {
    public x(kotlin.jvm.internal.i iVar) {
    }

    public static final String a(x xVar, ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder) {
        FinderLiveOnliveWidget finderLiveOnliveWidget;
        String f123420x;
        String f123420x2;
        String f123420x3;
        xVar.getClass();
        View liveTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag();
        if (liveTag != null && liveTag.getVisibility() == 0) {
            View liveTag2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag();
            finderLiveOnliveWidget = liveTag2 instanceof FinderLiveOnliveWidget ? (FinderLiveOnliveWidget) liveTag2 : null;
            if (finderLiveOnliveWidget != null && (f123420x3 = finderLiveOnliveWidget.getF123420x()) != null) {
                return f123420x3;
            }
        } else {
            View liveEndNewTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndNewTag();
            if (liveEndNewTag != null && liveEndNewTag.getVisibility() == 0) {
                View liveEndNewTag2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndNewTag();
                finderLiveOnliveWidget = liveEndNewTag2 instanceof FinderLiveOnliveWidget ? (FinderLiveOnliveWidget) liveEndNewTag2 : null;
                if (finderLiveOnliveWidget != null && (f123420x2 = finderLiveOnliveWidget.getF123420x()) != null) {
                    return f123420x2;
                }
            } else {
                View liveEndTagV3 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTagV3();
                if (liveEndTagV3 != null && liveEndTagV3.getVisibility() == 0) {
                    View liveEndTagV32 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTagV3();
                    finderLiveOnliveWidget = liveEndTagV32 instanceof FinderLiveOnliveWidget ? (FinderLiveOnliveWidget) liveEndTagV32 : null;
                    if (finderLiveOnliveWidget != null && (f123420x = finderLiveOnliveWidget.getF123420x()) != null) {
                        return f123420x;
                    }
                }
            }
        }
        return "";
    }

    public static final void b(x xVar, com.tencent.mm.storage.i8 i8Var, nx4.c cVar, s12 s12Var, String str) {
        String strC;
        String strB;
        xVar.getClass();
        int i16 = cVar.B() ? 2 : 1;
        HashMap map = new HashMap();
        String string = s12Var.getString(0);
        if (string == null) {
            string = "";
        }
        map.put("liveid", string);
        map.put("share_type", String.valueOf(i16));
        if (i8Var == null || (strC = zu4.o.c(i8Var)) == null) {
            strC = "";
        }
        map.put("share_wxusername", strC);
        if (i8Var == null || (strB = zu4.o.b(i8Var)) == null) {
            strB = "";
        }
        map.put("share_chat_wxusername", strB);
        map.put("button_txt", str);
        com.tencent.mm.sdk.platformtools.m2.j("ChatingItemAppMsgFinderLiveFeed", "report exposed with params " + map, null);
        bv4.m mVarC = bv4.n0.c(s00.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        h0Var.getClass();
        FinderBroadcastEidExposeStruct finderBroadcastEidExposeStruct = new FinderBroadcastEidExposeStruct();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        finderBroadcastEidExposeStruct.f53693d = System.currentTimeMillis();
        finderBroadcastEidExposeStruct.u(yc2.h0.f433913i.C);
        finderBroadcastEidExposeStruct.p("");
        finderBroadcastEidExposeStruct.A("");
        finderBroadcastEidExposeStruct.y("");
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidExposeStruct.w(strYa);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC2 = fx1.b.c();
        if (strC2 == null) {
            strC2 = "";
        }
        finderBroadcastEidExposeStruct.r(strC2);
        finderBroadcastEidExposeStruct.q("temp_6");
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        finderBroadcastEidExposeStruct.f53701l = finderBroadcastEidExposeStruct.b("TabContextID", strD, true);
        finderBroadcastEidExposeStruct.x("");
        finderBroadcastEidExposeStruct.v("");
        finderBroadcastEidExposeStruct.f53704o = finderBroadcastEidExposeStruct.b("ref_commentscene", "", true);
        finderBroadcastEidExposeStruct.s("liveid_share_end_more");
        finderBroadcastEidExposeStruct.t(h0Var.fa(map, true));
        finderBroadcastEidExposeStruct.f53708s = finderBroadcastEidExposeStruct.b("session_buffer", "", true);
        finderBroadcastEidExposeStruct.z(((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
        finderBroadcastEidExposeStruct.k();
    }

    public static final w r(a21 a21Var, s12 s12Var) {
        hp1 hp1Var;
        String string;
        LinkedList list;
        Object next;
        qx3 qx3Var = a21Var != null ? (qx3) a21Var.getCustom(9) : null;
        boolean z16 = true;
        if (a21Var == null || (list = a21Var.getList(15)) == null) {
            hp1Var = null;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((hp1) next).getInteger(5) == 2) {
                    break;
                }
            }
            hp1Var = (hp1) next;
        }
        w wVar = new w();
        String string2 = hp1Var != null ? hp1Var.getString(0) : null;
        if (string2 == null || string2.length() == 0) {
            String string3 = qx3Var != null ? qx3Var.getString(0) : null;
            if (string3 == null || string3.length() == 0) {
                String string4 = s12Var.getString(5);
                if (string4 == null || string4.length() == 0) {
                    String string5 = s12Var.getString(11);
                    if (string5 != null && string5.length() != 0) {
                        z16 = false;
                    }
                    if (!z16) {
                        String string6 = s12Var.getString(11);
                        String str = string6 != null ? string6 : "";
                        wVar.f192928a = str;
                        wVar.f192929b = str;
                    }
                } else {
                    String string7 = s12Var.getString(5);
                    if (string7 == null) {
                        string7 = "";
                    }
                    wVar.f192928a = string7;
                    Pattern patternCompile = Pattern.compile("&?token=[^&]*");
                    kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                    String strReplaceAll = patternCompile.matcher(string7).replaceAll("");
                    kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
                    wVar.f192929b = strReplaceAll;
                }
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(qx3Var != null ? qx3Var.getString(0) : null);
                String string8 = qx3Var != null ? qx3Var.getString(1) : null;
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (string8 == null) {
                    string8 = "";
                }
                sb6.append(string8);
                String string9 = sb6.toString();
                kotlin.jvm.internal.o.g(string9, "<set-?>");
                wVar.f192928a = string9;
                string = qx3Var != null ? qx3Var.getString(0) : null;
                wVar.f192929b = string != null ? string : "";
            }
        } else {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(hp1Var != null ? hp1Var.getString(0) : null);
            String string10 = hp1Var != null ? hp1Var.getString(1) : null;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (string10 == null) {
                string10 = "";
            }
            sb7.append(string10);
            String string11 = sb7.toString();
            kotlin.jvm.internal.o.g(string11, "<set-?>");
            wVar.f192928a = string11;
            string = hp1Var != null ? hp1Var.getString(0) : null;
            wVar.f192929b = string != null ? string : "";
        }
        return wVar;
    }

    public static final void s(s12 s12Var, jp1 jp1Var, a21 a21Var, ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder, xb5.n nVar) throws Resources.NotFoundException {
        int i16;
        String string;
        vh1 vh1Var;
        vh1 vh1Var2;
        View liveTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag();
        if (liveTag == null) {
            i16 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(liveTag, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            liveTag.setVisibility(((Integer) arrayList.get(0)).intValue());
            i16 = 0;
            ie0.a.f(liveTag, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View liveTag2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag();
        FinderLiveOnliveWidget finderLiveOnliveWidget = liveTag2 instanceof FinderLiveOnliveWidget ? (FinderLiveOnliveWidget) liveTag2 : null;
        if (finderLiveOnliveWidget != null) {
            Drawable drawable = finderLiveOnliveWidget.getContext().getResources().getDrawable(R.drawable.a4y, null);
            finderLiveOnliveWidget.f123405f = drawable;
            finderLiveOnliveWidget.f123404e = 1;
            finderLiveOnliveWidget.setBackground(drawable);
        }
        View liveEndTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTag();
        if (liveEndTag != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(liveEndTag, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            liveEndTag.setVisibility(((Integer) arrayList2.get(i16)).intValue());
            ie0.a.f(liveEndTag, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View liveEndNewTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndNewTag();
        if (liveEndNewTag != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(liveEndNewTag, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            liveEndNewTag.setVisibility(((Integer) arrayList3.get(i16)).intValue());
            ie0.a.f(liveEndNewTag, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View liveEndTagV3 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTagV3();
        if (liveEndTagV3 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(liveEndTagV3, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            liveEndTagV3.setVisibility(((Integer) arrayList4.get(i16)).intValue());
            ie0.a.f(liveEndTagV3, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0.od((s00.x0) mVarC, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag(), nVar, false, s12Var, 4, null);
        TextView finderDesc = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderDesc();
        if (finderDesc != null) {
            z.f193157a.f(true, finderDesc, s12Var);
        }
        if (((jp1Var == null || (vh1Var2 = (vh1) jp1Var.getCustom(43)) == null || vh1Var2.getInteger(i16) != 1) ? i16 : 1) == 0) {
            w wVarR = r(a21Var, s12Var);
            ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).fa(wVarR.f192928a, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderThumb(), wVarR.f192929b, oe2.o1.E);
            TextView finderBansTv = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
            if (finderBansTv == null) {
                return;
            }
            finderBansTv.setVisibility(8);
            return;
        }
        w wVarR2 = r(a21Var, s12Var);
        bv4.m mVarC2 = bv4.n0.c(v52.d5.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        v52.d5.k6((v52.d5) mVarC2, wVarR2.f192928a, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderThumb(), wVarR2.f192929b, null, 8, null);
        TextView finderBansTv2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
        if (finderBansTv2 != null) {
            if (jp1Var == null || (vh1Var = (vh1) jp1Var.getCustom(43)) == null || (string = vh1Var.getString(1)) == null) {
                string = "";
            }
            finderBansTv2.setText(string);
        }
        TextView finderBansTv3 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
        if (finderBansTv3 == null) {
            return;
        }
        finderBansTv3.setVisibility(i16);
    }

    public final void c(ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder holder, float f16, float f17) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ImageView finderThumb = holder.getFinderThumb();
        kotlin.jvm.internal.o.d(finderThumb);
        ViewGroup.LayoutParams layoutParams = finderThumb.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = (int) (holder.getWidth() * 1.3333333730697632d);
        ImageView finderThumb2 = holder.getFinderThumb();
        if (finderThumb2 != null) {
            finderThumb2.setLayoutParams(layoutParams2);
        }
        View finderOlympicView = holder.getFinderOlympicView();
        if (finderOlympicView != null) {
            finderOlympicView.setLayoutParams(layoutParams2);
        }
        View finderThumbSpace = holder.getFinderThumbSpace();
        if (finderThumbSpace == null) {
            return;
        }
        finderThumbSpace.setLayoutParams(layoutParams2);
    }

    public final boolean d(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.j()) || rn0.q.u(i8Var.j()) == null) {
            return true;
        }
        s12 s12Var = ((pp2.c) rn0.q.u(i8Var.j()).x(pp2.c.class)).f329411b;
        s00.b1 b1Var = (s00.b1) bv4.n0.c(s00.b1.class);
        jp1 jp1Var = (jp1) s12Var.getCustom(24);
        int integer = jp1Var != null ? jp1Var.getInteger(55) : 0;
        ((com.tencent.mm.feature.finder.live.j6) b1Var).getClass();
        return md2.k4.f304092a.p(integer);
    }

    public final void e(ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder holder, s12 shareObject, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        MMFragmentActivity mMFragmentActivity;
        Long lH;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        String string = shareObject.getString(0);
        long jLongValue = (string == null || (lH = wk5.h0.h(string)) == null) ? 0L : lH.longValue();
        o oVar = new o(holder, shareObject, jLongValue, ui6, msg);
        if (ui6.g() instanceof MMFragmentActivity) {
            Activity activityG = ui6.g();
            kotlin.jvm.internal.o.e(activityG, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            mMFragmentActivity = (MMFragmentActivity) activityG;
        } else {
            mMFragmentActivity = null;
        }
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        xb5.d dVar = xb5.d.f422270e;
        s00.x0.g9((s00.x0) mVarC, jLongValue, false, mMFragmentActivity, oVar, 1, null, null, null, 224, null);
    }

    public final void f(boolean z16, TextView descTv, s12 shareObject) {
        kotlin.jvm.internal.o.g(descTv, "descTv");
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        if (z16) {
            String string = shareObject.getString(4);
            if (!(string == null || string.length() == 0) && ((r00.i) ((ac.e) bv4.n0.c(ac.e.class))).aa()) {
                descTv.setVisibility(0);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = descTv.getContext();
                String string2 = shareObject.getString(4);
                ((w90.e) xVar).getClass();
                descTv.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2));
                return;
            }
        }
        descTv.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03be  */
    /* JADX WARN: Type inference failed for: r1v32, types: [ph5.p0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(long r47, long r49, android.view.View r51, pp2.c r52, nx4.c r53, com.tencent.mm.storage.i8 r54, boolean r55, long r56, java.lang.String r58, wq4.n00 r59, android.content.Intent r60) {
        /*
            Method dump skipped, instructions count: 1308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.x.g(long, long, android.view.View, pp2.c, nx4.c, com.tencent.mm.storage.i8, boolean, long, java.lang.String, wq4.n00, android.content.Intent):void");
    }

    public final void h(View view, s12 finderObject, nx4.c ui6, String userName, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(userName, "userName");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(view);
        try {
            String string = finderObject.getString(0);
            long j16 = string != null ? Long.parseLong(string) : -1L;
            try {
                if (k(finderObject, (jp1) finderObject.getCustom(24))) {
                    return;
                }
                kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                f0Var.f292775d = -1;
                f0Var.f292775d = ui6.B() ? 1 : 0;
                kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                aVar.pe(view, "live_room_card");
                oh5.l[] lVarArr = new oh5.l[5];
                String string2 = finderObject.getString(2);
                if (string2 == null) {
                    string2 = "";
                }
                lVarArr[0] = new oh5.l("feed_id", string2);
                String string3 = finderObject.getString(0);
                if (string3 == null) {
                    string3 = "";
                }
                lVarArr[1] = new oh5.l("live_id", string3);
                ((n40.n) ((o40.j) bv4.n0.c(o40.j.class))).getClass();
                yc2.m1 m1Var = yc2.m1.f434097d;
                lVarArr[2] = new oh5.l("comment_scene", "temp_6");
                String string4 = finderObject.getString(1);
                if (string4 == null) {
                    string4 = "";
                }
                lVarArr[3] = new oh5.l("finder_username", string4);
                lVarArr[4] = new oh5.l("session_buffer", "");
                aVar.Xd(view, ph5.c1.j(lVarArr));
                aVar.da(view, new p(finderObject, f0Var, userName));
                if (z16) {
                    ux1.o.f376758a.e(String.valueOf(finderObject.getString(0)), null);
                }
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Cd(view, 40, new q(finderObject, view, j16));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }

    public final View i(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return view.findViewById(R.id.f7y);
    }

    public final boolean j(String str, jp1 jp1Var, View view, long j16) {
        kotlin.jvm.internal.o.g(view, "view");
        return ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ca(str, view.findViewById(R.id.f4x), i(view), j16);
    }

    public final boolean k(s12 shareObject, jp1 jp1Var) {
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        if (jp1Var == null) {
            return ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ma(shareObject);
        }
        return ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(shareObject.getString(1), jp1Var);
    }

    public final boolean l(a0 a0Var, View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg, String str) {
        pp2.c cVar;
        kotlinx.coroutines.x0 x0VarB;
        com.tencent.mm.ui.chatting.adapter.q qVar;
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        rn0.q qVarU = rn0.q.u(msg.X1());
        h0Var.f292782d = qVarU;
        if (qVarU == null || (cVar = (pp2.c) qVarU.x(pp2.c.class)) == null) {
            return false;
        }
        long jY = ah0.v.Y(cVar.f329411b.getString(2));
        long jY2 = ah0.v.Y(cVar.f329411b.getString(0));
        Object tag = v16.getTag();
        gt gtVar = tag instanceof gt ? (gt) tag : null;
        if (gtVar == null || (qVar = gtVar.f191146d) == null || (x0VarB = qVar.getViewHolderScope()) == null) {
            x0VarB = kotlinx.coroutines.y0.b();
        }
        kotlinx.coroutines.x0 x0Var = x0VarB;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new u(cVar, a0Var, jY, v16, str, ui6, jY2, msg, jElapsedRealtime, h0Var, null), 2, null);
        return false;
    }

    public final void m(s12 shareObject, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        long jY = ah0.v.Y(shareObject.getString(2));
        int i16 = xb5.g.f422276a;
        int integer = shareObject.getInteger(22);
        ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ba(true, jY, oa.a.SHARE, ((integer == 2 || integer == 8 || integer == 16) || shareObject.getInteger(22) == 6) ? 1 : 2, z16 ? 2 : 1);
    }

    public final void n(com.tencent.mm.storage.i8 i8Var) {
        s12 s12Var = null;
        s12Var = null;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(i8Var != null ? i8Var.j() : null)) {
            rn0.q qVarU = rn0.q.u(i8Var != null ? i8Var.X1() : null);
            if (qVarU != null) {
                boolean zE4 = com.tencent.mm.storage.d3.E4(i8Var != null ? i8Var.V0() : null);
                s12Var = ((pp2.c) qVarU.x(pp2.c.class)).f329411b;
                s12Var.set(44, Integer.valueOf(zE4 ? 4 : 3));
            }
        }
        if (s12Var != null) {
            m00.i0 i0Var = (m00.i0) bv4.n0.c(m00.i0.class);
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("share_scene", String.valueOf(s12Var.getInteger(44)));
            lVarArr[1] = new oh5.l("liveid", String.valueOf(s12Var.getString(0)));
            String string = s12Var.getString(2);
            if (string == null) {
                string = "";
            }
            lVarArr[2] = new oh5.l("feedid", string);
            ((f12.y0) i0Var).aa(true, ph5.c1.h(lVarArr));
        }
    }

    public final void o(nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (com.tencent.mm.sdk.platformtools.x8.K0(msg.j()) || (qVarU = rn0.q.u(msg.X1())) == null) {
            return;
        }
        boolean zE4 = com.tencent.mm.storage.d3.E4(msg.V0());
        s12 s12Var = ((pp2.c) qVarU.x(pp2.c.class)).f329411b;
        s12Var.set(44, Integer.valueOf(zE4 ? 4 : 3));
        Intent intent = new Intent(ui6.g(), (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_Id", msg.getMsgId());
        intent.putExtra("Retr_MsgTalker", msg.V0());
        int i16 = qVarU.f347435i;
        if (i16 == 63) {
            intent.putExtra("Retr_Msg_Type", 23);
        } else if (i16 == 88) {
            intent.putExtra("Retr_Msg_Type", 31);
        }
        intent.putExtra("scene_from", 17);
        m00.i0 i0Var = (m00.i0) bv4.n0.c(m00.i0.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("share_scene", String.valueOf(s12Var.getInteger(44)));
        lVarArr[1] = new oh5.l("liveid", String.valueOf(s12Var.getString(0)));
        String string = s12Var.getString(2);
        if (string == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("feedid", string);
        ((f12.y0) i0Var).aa(false, ph5.c1.h(lVarArr));
        com.tencent.mm.sdk.platformtools.m2.j("ChatingItemAppMsgFinderLiveFeed", "retransmit content.type:" + qVarU.f347435i, null);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        ((pp2.w9) bv4.n0.c(pp2.w9.class)).getClass();
        oq4.l.q(ui6.f315256d, intent, 1001, new v(zE4, s12Var));
    }

    public final void p(ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder holder, s12 shareObject) {
        String string;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        vp3 vp3Var = (vp3) shareObject.getCustom(43);
        if (vp3Var == null || (string = vp3Var.getString(1)) == null) {
            string = "";
        }
        ImageView instantDiscountMask = holder.getInstantDiscountMask();
        if (instantDiscountMask != null) {
            if (!(string.length() > 0)) {
                instantDiscountMask.setVisibility(8);
            } else {
                instantDiscountMask.setVisibility(0);
                new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).aa(string, f40.f119622f)).c(instantDiscountMask);
            }
        }
    }

    public final boolean q(nx4.c ui6, g0 tag, s12 shareObject, jp1 jp1Var, a21 a21Var, com.tencent.mm.storage.i8 i8Var) {
        jp1 jp1Var2;
        String string;
        vh1 vh1Var;
        vh1 vh1Var2;
        String str;
        String string2;
        vh1 vh1Var3;
        vh1 vh1Var4;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder = (ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder) tag;
        xb5.n nVarCd = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Cd(shareObject, false);
        StringBuilder sb6 = new StringBuilder("liveCardState:");
        sb6.append(nVarCd);
        sb6.append(", liveFlag, ");
        sb6.append(jp1Var != null ? Integer.valueOf(jp1Var.getInteger(37)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("ChatingItemAppMsgFinderLiveFeed", sb6.toString(), null);
        oh5.l lVarYc = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).yc(jp1Var != null ? jp1Var.getLong(0) : 0L);
        Integer num = lVarYc != null ? (Integer) lVarYc.f319907d : null;
        int iOrdinal = nVarCd.ordinal();
        if (iOrdinal != 0) {
            x xVar = z.f193157a;
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            if (iOrdinal == 5) {
                                s(shareObject, jp1Var, a21Var, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder, nVarCd);
                            }
                            return true;
                        }
                    }
                    s(shareObject, jp1Var, a21Var, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder, nVarCd);
                }
                View liveTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag();
                if (liveTag != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(liveTag, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    liveTag.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(liveTag, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View liveEndTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTag();
                if (liveEndTag != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(liveEndTag, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    liveEndTag.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(liveEndTag, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View finderOlympicView = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderOlympicView();
                if (finderOlympicView != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(finderOlympicView, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    finderOlympicView.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(finderOlympicView, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ImageView activityInfoIcon = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getActivityInfoIcon();
                if (activityInfoIcon != null) {
                    activityInfoIcon.setVisibility(8);
                }
                TextView reasonTv = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getReasonTv();
                if (reasonTv != null) {
                    reasonTv.setVisibility(8);
                }
                TextView finderBansTv = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
                if (finderBansTv != null) {
                    finderBansTv.setVisibility(8);
                }
                TextView finderDesc = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderDesc();
                if (finderDesc != null) {
                    xVar.f(false, finderDesc, shareObject);
                }
                oh5.l lVarYc2 = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).yc(jp1Var != null ? jp1Var.getLong(0) : 0L);
                Integer num2 = lVarYc2 != null ? (Integer) lVarYc2.f319907d : null;
                if (ah0.v.y(num2 != null ? num2.intValue() : 0, 4)) {
                    View liveEndNewTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndNewTag();
                    if (liveEndNewTag != null) {
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(liveEndNewTag, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        liveEndNewTag.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(liveEndNewTag, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View liveEndTagV3 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTagV3();
                    if (liveEndTagV3 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal5 = je0.c.f279565a;
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        ie0.a.d(liveEndTagV3, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        liveEndTagV3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(liveEndTagV3, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    bv4.m mVarC = bv4.n0.c(s00.x0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    str = "getService(...)";
                    s00.x0.k5((s00.x0) mVarC, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTagV3(), nVarCd, false, shareObject, 4, null);
                } else {
                    str = "getService(...)";
                    View liveEndNewTag2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndNewTag();
                    if (liveEndNewTag2 != null) {
                        ArrayList arrayList6 = new ArrayList();
                        ThreadLocal threadLocal6 = je0.c.f279565a;
                        arrayList6.add(0);
                        Collections.reverse(arrayList6);
                        ie0.a.d(liveEndNewTag2, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        liveEndNewTag2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(liveEndNewTag2, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View liveEndTagV32 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTagV3();
                    if (liveEndTagV32 != null) {
                        ArrayList arrayList7 = new ArrayList();
                        ThreadLocal threadLocal7 = je0.c.f279565a;
                        arrayList7.add(8);
                        Collections.reverse(arrayList7);
                        ie0.a.d(liveEndTagV32, arrayList7.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        liveEndTagV32.setVisibility(((Integer) arrayList7.get(0)).intValue());
                        ie0.a.f(liveEndTagV32, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showEndFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    bv4.m mVarC2 = bv4.n0.c(s00.x0.class);
                    kotlin.jvm.internal.o.f(mVarC2, str);
                    s00.x0.k5((s00.x0) mVarC2, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndNewTag(), nVarCd, false, shareObject, 4, null);
                }
                if ((jp1Var == null || (vh1Var4 = (vh1) jp1Var.getCustom(43)) == null || vh1Var4.getInteger(0) != 1) ? false : true) {
                    w wVarR = r(a21Var, shareObject);
                    bv4.m mVarC3 = bv4.n0.c(v52.d5.class);
                    kotlin.jvm.internal.o.f(mVarC3, str);
                    v52.d5.k6((v52.d5) mVarC3, wVarR.f192928a, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderThumb(), wVarR.f192929b, null, 8, null);
                    TextView finderBansTv2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
                    if (finderBansTv2 != null) {
                        if (jp1Var == null || (vh1Var3 = (vh1) jp1Var.getCustom(43)) == null || (string2 = vh1Var3.getString(1)) == null) {
                            string2 = "";
                        }
                        finderBansTv2.setText(string2);
                    }
                    TextView finderBansTv3 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
                    if (finderBansTv3 != null) {
                        finderBansTv3.setVisibility(0);
                    }
                } else {
                    w wVarR2 = r(a21Var, shareObject);
                    ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).fa(wVarR2.f192928a, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderThumb(), wVarR2.f192929b, oe2.o1.E);
                    TextView finderBansTv4 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
                    if (finderBansTv4 != null) {
                        finderBansTv4.setVisibility(8);
                    }
                }
            } else if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Je(jp1Var, "chat")) {
                if (ah0.v.y(num != null ? num.intValue() : 0, 2)) {
                    s(shareObject, jp1Var, a21Var, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder, nVarCd);
                    jp1Var2 = null;
                } else {
                    View liveTag2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag();
                    if (liveTag2 != null) {
                        ArrayList arrayList8 = new ArrayList();
                        ThreadLocal threadLocal8 = je0.c.f279565a;
                        arrayList8.add(0);
                        Collections.reverse(arrayList8);
                        ie0.a.d(liveTag2, arrayList8.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        liveTag2.setVisibility(((Integer) arrayList8.get(0)).intValue());
                        ie0.a.f(liveTag2, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View liveTag3 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag();
                    FinderLiveOnliveWidget finderLiveOnliveWidget = liveTag3 instanceof FinderLiveOnliveWidget ? (FinderLiveOnliveWidget) liveTag3 : null;
                    if (finderLiveOnliveWidget != null) {
                        jp1Var2 = null;
                        Drawable drawable = finderLiveOnliveWidget.getContext().getResources().getDrawable(R.drawable.a4z, null);
                        finderLiveOnliveWidget.f123405f = drawable;
                        finderLiveOnliveWidget.f123404e = 6;
                        finderLiveOnliveWidget.setBackground(drawable);
                    } else {
                        jp1Var2 = null;
                    }
                    View liveEndTag2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTag();
                    if (liveEndTag2 != null) {
                        ArrayList arrayList9 = new ArrayList();
                        ThreadLocal threadLocal9 = je0.c.f279565a;
                        arrayList9.add(8);
                        Collections.reverse(arrayList9);
                        ie0.a.d(liveEndTag2, arrayList9.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        liveEndTag2.setVisibility(((Integer) arrayList9.get(0)).intValue());
                        ie0.a.f(liveEndTag2, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View liveEndNewTag3 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndNewTag();
                    if (liveEndNewTag3 != null) {
                        ArrayList arrayList10 = new ArrayList();
                        ThreadLocal threadLocal10 = je0.c.f279565a;
                        arrayList10.add(8);
                        Collections.reverse(arrayList10);
                        ie0.a.d(liveEndNewTag3, arrayList10.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        liveEndNewTag3.setVisibility(((Integer) arrayList10.get(0)).intValue());
                        ie0.a.f(liveEndNewTag3, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View liveEndTagV33 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveEndTagV3();
                    if (liveEndTagV33 != null) {
                        ArrayList arrayList11 = new ArrayList();
                        ThreadLocal threadLocal11 = je0.c.f279565a;
                        arrayList11.add(8);
                        Collections.reverse(arrayList11);
                        ie0.a.d(liveEndTagV33, arrayList11.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        liveEndTagV33.setVisibility(((Integer) arrayList11.get(0)).intValue());
                        ie0.a.f(liveEndTagV33, "com/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$Companion", "updateLiveTag$showFeedTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;Lcom/tencent/mm/ui/chatting/viewitems/ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    bv4.m mVarC4 = bv4.n0.c(s00.x0.class);
                    kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                    s00.x0.k5((s00.x0) mVarC4, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveTag(), nVarCd, false, shareObject, 4, null);
                    TextView finderDesc2 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderDesc();
                    if (finderDesc2 != null) {
                        xVar.f(true, finderDesc2, shareObject);
                    }
                    if ((jp1Var == null || (vh1Var2 = (vh1) jp1Var.getCustom(43)) == null || vh1Var2.getInteger(0) != 1) ? false : true) {
                        w wVarR3 = r(a21Var, shareObject);
                        bv4.m mVarC5 = bv4.n0.c(v52.d5.class);
                        kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                        v52.d5.k6((v52.d5) mVarC5, wVarR3.f192928a, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderThumb(), wVarR3.f192929b, null, 8, null);
                        TextView finderBansTv5 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
                        if (finderBansTv5 != null) {
                            if (jp1Var == null || (vh1Var = (vh1) jp1Var.getCustom(43)) == null || (string = vh1Var.getString(1)) == null) {
                                string = "";
                            }
                            finderBansTv5.setText(string);
                        }
                        TextView finderBansTv6 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
                        if (finderBansTv6 != null) {
                            finderBansTv6.setVisibility(0);
                        }
                    } else {
                        w wVarR4 = r(a21Var, shareObject);
                        ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).fa(wVarR4.f192928a, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderThumb(), wVarR4.f192929b, oe2.o1.E);
                        TextView finderBansTv7 = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderBansTv();
                        if (finderBansTv7 != null) {
                            finderBansTv7.setVisibility(8);
                        }
                    }
                }
                pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                if (a21Var != null) {
                    jp1Var2 = (jp1) a21Var.getCustom(1);
                }
                ((dz0.w6) f5Var).Ka(jp1Var2, 4);
            } else {
                s(shareObject, jp1Var, a21Var, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder, nVarCd);
            }
        } else {
            s(shareObject, jp1Var, a21Var, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder, nVarCd);
        }
        return true;
    }
}
