package com.tencent.mm.plugin.sns.ui.item;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import pp2.f5;
import v52.d5;
import v52.y4;
import wq4.a21;
import wq4.ay1;
import wq4.hp1;
import wq4.jp1;
import wq4.qx3;
import wq4.r50;
import wq4.s12;
import wq4.vh1;

/* loaded from: classes4.dex */
public class s extends BaseTimeLineItem {

    /* renamed from: t, reason: collision with root package name */
    public final String f159501t = "FinderLiveTimeLineItem";

    /* renamed from: u, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f159502u = kotlinx.coroutines.y0.b();

    /* renamed from: v, reason: collision with root package name */
    public q2 f159503v;

    public static final /* synthetic */ String G(s sVar) {
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        String str = sVar.f159501t;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        return str;
    }

    public static final boolean K(p pVar, ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateLiveTag$checkIsImageLoaded", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        if (imageView == null) {
            SnsMethodCalculate.markEndTimeMs("updateLiveTag$checkIsImageLoaded", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            return false;
        }
        ImageView imageViewD = pVar.d();
        boolean zB = kotlin.jvm.internal.o.b(imageViewD != null ? imageViewD.getTag(R.id.n8h) : null, str + i16);
        SnsMethodCalculate.markEndTimeMs("updateLiveTag$checkIsImageLoaded", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        return zB;
    }

    public static final void L(ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateLiveTag$setLoadedImageTagAndClearOther", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        if (imageView != null) {
            imageView.setTag(R.id.n8h, str + i16);
        }
        SnsMethodCalculate.markEndTimeMs("updateLiveTag$setLoadedImageTagAndClearOther", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
    }

    public static final void M(p pVar, p pVar2, jp1 jp1Var, uz3.l lVar, int i16) {
        String string;
        vh1 vh1Var;
        vh1 vh1Var2;
        SnsMethodCalculate.markStartTimeMs("updateLiveTag$showEndTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        View viewG = pVar2.g();
        if (viewG != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showEndTag", "(Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewG, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showEndTag", "(Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewF = pVar2.f();
        if (viewF != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewF, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showEndTag", "(Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showEndTag", "(Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0.tc((s00.x0) mVarC, pVar2.f(), true, i16, null, 8, null);
        if ((jp1Var == null || (vh1Var2 = (vh1) jp1Var.getCustom(43)) == null || vh1Var2.getInteger(0) != 1) ? false : true) {
            if (!K(pVar, pVar2.d(), lVar.a(), 1)) {
                bv4.m mVarC2 = bv4.n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                d5.k6((d5) mVarC2, lVar.b(), pVar2.d(), lVar.a(), null, 8, null);
                L(pVar2.d(), lVar.a(), 1);
            }
            TextView textViewE = pVar2.e();
            if (textViewE != null) {
                if (jp1Var == null || (vh1Var = (vh1) jp1Var.getCustom(43)) == null || (string = vh1Var.getString(1)) == null) {
                    string = "";
                }
                textViewE.setText(string);
            }
            TextView textViewE2 = pVar2.e();
            if (textViewE2 != null) {
                textViewE2.setVisibility(0);
            }
        } else {
            if (!K(pVar, pVar2.d(), lVar.a(), 0)) {
                bv4.m mVarC3 = bv4.n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                d5.Z8((d5) mVarC3, lVar.b(), pVar2.d(), lVar.a(), null, 8, null);
                L(pVar2.d(), lVar.a(), 0);
            }
            TextView textViewE3 = pVar2.e();
            if (textViewE3 != null) {
                textViewE3.setVisibility(8);
            }
        }
        ImageView imageViewD = pVar2.d();
        if (imageViewD != null) {
            imageViewD.setVisibility(0);
        }
        View viewI = pVar2.i();
        if (viewI != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewI, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showEndTag", "(Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewI, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showEndTag", "(Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("updateLiveTag$showEndTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
    }

    public static final void N(s12 s12Var, p pVar, p pVar2, jp1 jp1Var, uz3.l lVar, int i16, a21 a21Var) {
        String string;
        vh1 vh1Var;
        vh1 vh1Var2;
        SnsMethodCalculate.markStartTimeMs("updateLiveTag$showLiveTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        View viewG = pVar2.g();
        if (viewG != null) {
            viewG.setContentDescription(pVar2.b());
        }
        if (((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Je(jp1Var, "timelineold") && i16 == 4) {
            View viewG2 = pVar2.g();
            if (viewG2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewG2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewG2, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewF = pVar2.f();
            if (viewF != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewF, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewF.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            bv4.m mVarC = bv4.n0.c(s00.x0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            s00.x0.tc((s00.x0) mVarC, pVar2.f(), false, i16, null, 8, null);
            ((w6) ((f5) bv4.n0.c(f5.class))).Ka(a21Var != null ? (jp1) a21Var.getCustom(1) : null, 37);
        } else {
            View viewG3 = pVar2.g();
            if (viewG3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewG3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewG3, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewF2 = pVar2.f();
            if (viewF2 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewF2, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewF2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewF2, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "updateLiveTag$showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$FinderLiveViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem$updateLiveTag$UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).gf(pVar2.g(), false, i16, s12Var);
        }
        if ((jp1Var == null || (vh1Var2 = (vh1) jp1Var.getCustom(43)) == null || vh1Var2.getInteger(0) != 1) ? false : true) {
            if (!K(pVar, pVar2.d(), lVar.a(), 1)) {
                bv4.m mVarC2 = bv4.n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                d5.k6((d5) mVarC2, lVar.b(), pVar2.d(), lVar.a(), null, 8, null);
                L(pVar2.d(), lVar.a(), 1);
            }
            TextView textViewE = pVar2.e();
            if (textViewE != null) {
                if (jp1Var == null || (vh1Var = (vh1) jp1Var.getCustom(43)) == null || (string = vh1Var.getString(1)) == null) {
                    string = "";
                }
                textViewE.setText(string);
            }
            TextView textViewE2 = pVar2.e();
            if (textViewE2 != null) {
                textViewE2.setVisibility(0);
            }
        } else {
            if (!K(pVar, pVar2.d(), lVar.a(), 0)) {
                bv4.m mVarC3 = bv4.n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                d5.Z8((d5) mVarC3, lVar.b(), pVar2.d(), lVar.a(), null, 8, null);
                L(pVar2.d(), lVar.a(), 0);
            }
            TextView textViewE3 = pVar2.e();
            if (textViewE3 != null) {
                textViewE3.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateLiveTag$showLiveTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
    }

    public final boolean H(String str, View view, long j16) {
        SnsMethodCalculate.markStartTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            return false;
        }
        boolean zCa = ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ca(str, view.findViewById(R.id.f4x), view.findViewById(R.id.f7y), j16);
        SnsMethodCalculate.markEndTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        return zCa;
    }

    public final boolean I(s12 shareObject, jp1 jp1Var) {
        boolean zMa;
        SnsMethodCalculate.markStartTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        if (jp1Var != null) {
            zMa = ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(shareObject.getString(1), jp1Var);
        } else {
            zMa = ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ma(shareObject);
        }
        SnsMethodCalculate.markEndTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        return zMa;
    }

    public final boolean J(p holder, TimeLineObject tlObj, s12 shareObject, int i16, jp1 jp1Var, a21 a21Var) {
        hp1 hp1Var;
        boolean zAe;
        LinkedList list;
        Object next;
        SnsMethodCalculate.markStartTimeMs("updateLiveTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(tlObj, "tlObj");
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        SnsMethodCalculate.markStartTimeMs("updateLiveTag$getCoverUrl", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        qx3 qx3Var = a21Var != null ? (qx3) a21Var.getCustom(9) : null;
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
        uz3.l lVar = new uz3.l();
        String string = hp1Var != null ? hp1Var.getString(0) : null;
        if (string == null || string.length() == 0) {
            String string2 = qx3Var != null ? qx3Var.getString(0) : null;
            if (string2 == null || string2.length() == 0) {
                String string3 = shareObject.getString(5);
                if (string3 == null || string3.length() == 0) {
                    String string4 = shareObject.getString(11);
                    if (!(string4 == null || string4.length() == 0)) {
                        String string5 = shareObject.getString(11);
                        lVar.d(string5 != null ? string5 : "");
                        lVar.c(lVar.b());
                    }
                } else {
                    String string6 = shareObject.getString(5);
                    if (string6 == null) {
                        string6 = "";
                    }
                    lVar.d(string6);
                    String input = lVar.b();
                    SnsMethodCalculate.markStartTimeMs("updateLiveTag$getCoverUrl$removeParam", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
                    Pattern patternCompile = Pattern.compile("&?token=[^&]*");
                    kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                    kotlin.jvm.internal.o.g(input, "input");
                    String strReplaceAll = patternCompile.matcher(input).replaceAll("");
                    kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
                    SnsMethodCalculate.markEndTimeMs("updateLiveTag$getCoverUrl$removeParam", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
                    lVar.c(strReplaceAll);
                }
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(qx3Var != null ? qx3Var.getString(0) : null);
                String string7 = qx3Var != null ? qx3Var.getString(1) : null;
                boolean z16 = x8.f182599a;
                if (string7 == null) {
                    string7 = "";
                }
                sb6.append(string7);
                lVar.d(sb6.toString());
                String string8 = qx3Var != null ? qx3Var.getString(0) : null;
                lVar.c(string8 != null ? string8 : "");
            }
        } else {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(hp1Var != null ? hp1Var.getString(0) : null);
            String string9 = hp1Var != null ? hp1Var.getString(1) : null;
            boolean z17 = x8.f182599a;
            if (string9 == null) {
                string9 = "";
            }
            sb7.append(string9);
            lVar.d(sb7.toString());
            String string10 = hp1Var != null ? hp1Var.getString(0) : null;
            lVar.c(string10 != null ? string10 : "");
        }
        SnsMethodCalculate.markEndTimeMs("updateLiveTag$getCoverUrl", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        SnsMethodCalculate.markStartTimeMs("updateLiveTag$isChargeLive", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        if (jp1Var != null) {
            zAe = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(jp1Var);
        } else {
            int i17 = xb5.g.f422276a;
            int integer = shareObject.getInteger(22);
            zAe = integer == 2 || integer == 8 || integer == 16;
        }
        SnsMethodCalculate.markEndTimeMs("updateLiveTag$isChargeLive", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        SnsMethodCalculate.markStartTimeMs("updateLiveTag$isLiveReplay", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        boolean zIa = jp1Var != null ? ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(shareObject.getString(1), jp1Var) : ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ma(shareObject);
        SnsMethodCalculate.markEndTimeMs("updateLiveTag$isLiveReplay", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        boolean zSa = ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).sa(jp1Var);
        StringBuilder sb8 = new StringBuilder("updateLiveTag live:");
        sb8.append(shareObject.getString(0));
        sb8.append('(');
        sb8.append(shareObject.getString(3));
        sb8.append("),liveStatus:");
        sb8.append(i16);
        sb8.append('(');
        sb8.append(jp1Var != null ? Integer.valueOf(jp1Var.getInteger(2)) : null);
        sb8.append("),chargFlag:");
        sb8.append(shareObject.getInteger(22));
        sb8.append(",isChargeLive:");
        sb8.append(zAe);
        sb8.append(",isLiveReplay:");
        sb8.append(zIa);
        sb8.append(",producingReplay:");
        sb8.append(zSa);
        sb8.append(",liveInfo null:");
        sb8.append(jp1Var == null);
        sb8.append(",purchaseInfo null:");
        sb8.append((jp1Var != null ? (ay1) jp1Var.getCustom(28) : null) == null);
        m2.j(this.f159501t, sb8.toString(), null);
        if (zAe) {
            N(shareObject, holder, holder, jp1Var, lVar, 2, a21Var);
        } else if (zIa) {
            N(shareObject, holder, holder, jp1Var, lVar, 4, a21Var);
        } else if (zSa) {
            M(holder, holder, jp1Var, lVar, 3);
        } else if (i16 == 1) {
            N(shareObject, holder, holder, jp1Var, lVar, 0, a21Var);
        } else {
            M(holder, holder, jp1Var, lVar, 0);
        }
        SnsMethodCalculate.markEndTimeMs("updateLiveTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        kotlin.jvm.internal.o.e(baseViewHolder, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem.FinderLiveViewHolder");
        p pVar = (p) baseViewHolder;
        if (BaseTimeLineItem.s(baseViewHolder) == null || BaseTimeLineItem.s(baseViewHolder).getParent() == null) {
            View viewFindViewById = pVar.f159370i.findViewById(R.id.n8j);
            SnsMethodCalculate.markStartTimeMs("setFinderMediaRoot", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            pVar.I0 = viewFindViewById;
            SnsMethodCalculate.markEndTimeMs("setFinderMediaRoot", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            SnsMethodCalculate.markStartTimeMs("setFinderMediaStubHas", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            pVar.H0 = true;
            SnsMethodCalculate.markEndTimeMs("setFinderMediaStubHas", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        } else {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.crm);
            SnsMethodCalculate.markStartTimeMs("getFinderMediaStubHas", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            boolean z16 = pVar.H0;
            SnsMethodCalculate.markEndTimeMs("getFinderMediaStubHas", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            if (!z16) {
                View viewInflate = BaseTimeLineItem.s(baseViewHolder).inflate();
                SnsMethodCalculate.markStartTimeMs("setFinderMediaRoot", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
                pVar.I0 = viewInflate;
                SnsMethodCalculate.markEndTimeMs("setFinderMediaRoot", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
                SnsMethodCalculate.markStartTimeMs("setFinderMediaStubHas", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
                pVar.H0 = true;
                SnsMethodCalculate.markEndTimeMs("setFinderMediaStubHas", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            }
        }
        View viewH = pVar.h();
        ImageView imageView = viewH != null ? (ImageView) viewH.findViewById(R.id.n8n) : null;
        SnsMethodCalculate.markStartTimeMs("setCoverIv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        pVar.K0 = imageView;
        SnsMethodCalculate.markEndTimeMs("setCoverIv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View viewH2 = pVar.h();
        View viewFindViewById2 = viewH2 != null ? viewH2.findViewById(R.id.f4x) : null;
        SnsMethodCalculate.markStartTimeMs("setFinderLiveTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        pVar.L0 = viewFindViewById2;
        SnsMethodCalculate.markEndTimeMs("setFinderLiveTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View viewH3 = pVar.h();
        View viewFindViewById3 = viewH3 != null ? viewH3.findViewById(R.id.f7y) : null;
        SnsMethodCalculate.markStartTimeMs("setFinderLiveFeedTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        pVar.Q0 = viewFindViewById3;
        SnsMethodCalculate.markEndTimeMs("setFinderLiveFeedTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View viewH4 = pVar.h();
        ImageView imageView2 = viewH4 != null ? (ImageView) viewH4.findViewById(R.id.hmm) : null;
        SnsMethodCalculate.markStartTimeMs("setActivityInfoIcon", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        pVar.M0 = imageView2;
        SnsMethodCalculate.markEndTimeMs("setActivityInfoIcon", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View viewH5 = pVar.h();
        TextView textView = viewH5 != null ? (TextView) viewH5.findViewById(R.id.e_l) : null;
        SnsMethodCalculate.markStartTimeMs("setFinderBansTv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        pVar.N0 = textView;
        SnsMethodCalculate.markEndTimeMs("setFinderBansTv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View viewH6 = pVar.h();
        TextView textView2 = viewH6 != null ? (TextView) viewH6.findViewById(R.id.opa) : null;
        SnsMethodCalculate.markStartTimeMs("setReasonTv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        pVar.O0 = textView2;
        SnsMethodCalculate.markEndTimeMs("setReasonTv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View viewH7 = pVar.h();
        View viewFindViewById4 = viewH7 != null ? viewH7.findViewById(R.id.fvb) : null;
        SnsMethodCalculate.markStartTimeMs("setFinderOlympicView", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        pVar.P0 = viewFindViewById4;
        SnsMethodCalculate.markEndTimeMs("setFinderOlympicView", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) throws Resources.NotFoundException {
        String string;
        SnsTimeLineUI snsTimeLineUI;
        p pVar;
        ImageView imageViewC;
        s12 s12Var;
        String string2;
        s12 s12Var2;
        View viewH;
        int i18;
        Long lH;
        s12 s12Var3;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        if ((timeLineObject != null ? timeLineObject.ContentObj : null) != null && timeLineObject.ContentObj.f408758s != null) {
            kotlin.jvm.internal.o.e(baseViewHolder, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem.FinderLiveViewHolder");
            p pVar2 = (p) baseViewHolder;
            s12 s12Var4 = timeLineObject.ContentObj.f408758s;
            String strValueOf = String.valueOf(s12Var4.getString(3));
            SnsMethodCalculate.markStartTimeMs("setNickName", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            pVar2.J0 = strValueOf;
            SnsMethodCalculate.markEndTimeMs("setNickName", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            r50 r50Var = timeLineObject.ContentObj;
            if (r50Var == null || (s12Var3 = r50Var.f408758s) == null || (string = s12Var3.getString(0)) == null) {
                string = "0";
            }
            long jU = x8.U(string, 0L);
            SnsMethodCalculate.markStartTimeMs("setLiveId", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            pVar2.R0 = jU;
            SnsMethodCalculate.markEndTimeMs("setLiveId", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
            SnsMethodCalculate.markStartTimeMs("updateLiveStatus", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            SnsMethodCalculate.markEndTimeMs("updateLiveStatus", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            View viewH2 = pVar2.h();
            Pair pairI = tv0.y.i(viewH2 != null ? viewH2.getContext() : null);
            View viewH3 = pVar2.h();
            ViewGroup.LayoutParams layoutParams = viewH3 != null ? viewH3.getLayoutParams() : null;
            if (layoutParams != null) {
                Object first = pairI.first;
                kotlin.jvm.internal.o.f(first, "first");
                layoutParams.width = ((Number) first).intValue();
            }
            if (layoutParams != null) {
                Object second = pairI.second;
                kotlin.jvm.internal.o.f(second, "second");
                layoutParams.height = ((Number) second).intValue();
            }
            View viewH4 = pVar2.h();
            if (viewH4 != null) {
                viewH4.setLayoutParams(layoutParams);
            }
            View viewH5 = pVar2.h();
            if (viewH5 != null) {
                viewH5.requestLayout();
            }
            ImageView imageViewC2 = pVar2.c();
            if (imageViewC2 != null) {
                imageViewC2.setVisibility(8);
            }
            TextView textViewK = pVar2.k();
            if (textViewK != null) {
                textViewK.setVisibility(8);
            }
            String strJc = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Jc(pVar2.j());
            if (!(strJc.length() > 0)) {
                strJc = null;
            }
            if (strJc != null) {
                s12Var4.set(5, strJc);
            }
            J(pVar2, timeLineObject, s12Var4, s12Var4.getInteger(13), (jp1) s12Var4.getCustom(24), null);
            SnsInfo snsInfo = vsVar != null ? vsVar.f160842a : null;
            SnsMethodCalculate.markStartTimeMs("checkLiveStatus", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            s12 s12Var5 = timeLineObject.ContentObj.f408758s;
            h0Var.f292782d = s12Var5;
            String string3 = s12Var5.getString(0);
            long jLongValue = (string3 == null || (lH = wk5.h0.h(string3)) == null) ? 0L : lH.longValue();
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            f0Var.f292775d = ((s12) h0Var.f292782d).getInteger(13);
            uz3.k kVar = new uz3.k(pVar2, this, h0Var, snsInfo, jLongValue, timeLineObject, f0Var);
            View viewH6 = pVar2.h();
            if ((viewH6 != null ? viewH6.getContext() : null) instanceof SnsTimeLineUI) {
                View viewH7 = pVar2.h();
                Context context = viewH7 != null ? viewH7.getContext() : null;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                snsTimeLineUI = (SnsTimeLineUI) context;
            } else {
                snsTimeLineUI = null;
            }
            boolean z16 = ((jp1) ((s12) h0Var.f292782d).getCustom(24)) == null;
            bv4.m mVarC = bv4.n0.c(s00.x0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            s00.x0 x0Var = (s00.x0) mVarC;
            xb5.d dVar = xb5.d.f422270e;
            s00.x0.g9(x0Var, jLongValue, z16, snsTimeLineUI, kVar, 2, null, null, null, 224, null);
            SnsMethodCalculate.markEndTimeMs("checkLiveStatus", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            String string4 = s12Var4.getString(28);
            if ((string4 == null || string4.length() == 0) || s12Var4.getInteger(13) == 2) {
                View viewI = pVar2.i();
                if (viewI != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewI, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewI.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewI, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ImageView imageViewD = pVar2.d();
                if (imageViewD != null) {
                    imageViewD.setVisibility(0);
                }
            } else {
                View viewI2 = pVar2.i();
                if (viewI2 != null) {
                    View viewFindViewById = viewI2.findViewById(R.id.fv8);
                    kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                    View viewFindViewById2 = viewI2.findViewById(R.id.fv9);
                    kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                    ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).He((ImageView) viewFindViewById, xb5.y.f422317d, R.drawable.c5e);
                    ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).He((ImageView) viewFindViewById2, xb5.y.f422318e, R.drawable.c5f);
                    View viewFindViewById3 = viewI2.findViewById(R.id.fva);
                    kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                    TextView textView = (TextView) viewFindViewById3;
                    textView.setTextSize(1, 14.0f);
                    View viewFindViewById4 = viewI2.findViewById(R.id.fv_);
                    kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
                    TextView textView2 = (TextView) viewFindViewById4;
                    textView2.setTextSize(1, 14.0f);
                    View viewFindViewById5 = viewI2.findViewById(R.id.fvc);
                    kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
                    TextView textView3 = (TextView) viewFindViewById5;
                    textView3.setTextSize(1, 15.0f);
                    oj.o0(textView.getPaint(), 0.8f);
                    oj.o0(textView2.getPaint(), 0.8f);
                    oj.o0(textView3.getPaint(), 0.8f);
                    String string5 = s12Var4.getString(29);
                    if (string5 == null || string5.length() == 0) {
                        i18 = 8;
                        textView2.setVisibility(8);
                    } else {
                        i18 = 8;
                        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                        Context context2 = a3.f181960a;
                        String string6 = s12Var4.getString(29);
                        ((w90.e) xVar).getClass();
                        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, string6));
                        textView2.setVisibility(0);
                    }
                    String string7 = a3.f181960a.getResources().getString(R.string.esj, s12Var4.getString(28));
                    kotlin.jvm.internal.o.f(string7, "getString(...)");
                    int iIntValue = ((Number) pairI.first).intValue() - (is4.a.b(a3.f181960a, 12) * 2);
                    String strR = wk5.i0.r(string7, "\n", "", false);
                    if (new StaticLayout(strR, 0, strR.length(), textView.getPaint(), iIntValue, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= 1) {
                        string7 = strR;
                    }
                    textView.setText(string7);
                } else {
                    i18 = 8;
                }
                View viewI3 = pVar2.i();
                if (viewI3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewI3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewI3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewI3, "com/tencent/mm/plugin/sns/ui/item/FinderLiveTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ImageView imageViewD2 = pVar2.d();
                if (imageViewD2 != null) {
                    imageViewD2.setVisibility(i18);
                }
            }
            View viewH8 = pVar2.h();
            if (viewH8 != null) {
                viewH8.setTag(timeLineObject);
            }
            View viewH9 = pVar2.h();
            if (viewH9 != null) {
                kotlin.jvm.internal.o.d(ppVar);
                SnsMethodCalculate.markStartTimeMs("getOnClickListener", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
                View.OnClickListener finderLiveListener = ppVar.f160252j.f160493f;
                kotlin.jvm.internal.o.f(finderLiveListener, "finderLiveListener");
                SnsMethodCalculate.markEndTimeMs("getOnClickListener", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
                viewH9.setOnClickListener(finderLiveListener);
            }
            if (I(s12Var4, (jp1) s12Var4.getCustom(24)) || (viewH = pVar2.h()) == null) {
                pVar = pVar2;
            } else {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(viewH);
                if (H(s12Var4.getString(1), viewH, pVar2.j())) {
                    SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
                    return;
                }
                ux1.o.f376758a.e(String.valueOf(s12Var4.getString(0)), null);
                kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                aVar.pe(viewH, "live_room_card");
                pVar = pVar2;
                aVar.Cd(viewH, 40, new q(s12Var4, this, viewH, pVar));
            }
            if (s12Var4.getInteger(13) == 1) {
                r50 r50Var2 = timeLineObject.ContentObj;
                long jY = ah0.v.Y((r50Var2 == null || (s12Var2 = r50Var2.f408758s) == null) ? null : s12Var2.getString(2));
                r50 r50Var3 = timeLineObject.ContentObj;
                String str = (r50Var3 == null || (s12Var = r50Var3.f408758s) == null || (string2 = s12Var.getString(12)) == null) ? "" : string2;
                SnsMethodCalculate.markStartTimeMs("bindActivityIcon", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
                m2.j(this.f159501t, "#bindActivityIcon feedId=".concat(ah0.v.t(jY)), null);
                q2 q2Var = this.f159503v;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                if (((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).de() && (imageViewC = pVar.c()) != null) {
                    this.f159503v = kotlinx.coroutines.l.d(this.f159502u, null, null, new uz3.j(imageViewC, jY, str, null), 3, null);
                }
                SnsMethodCalculate.markEndTimeMs("bindActivityIcon", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            }
            View convertView = pVar.f159370i;
            kotlin.jvm.internal.o.f(convertView, "convertView");
            s65.a1.h(convertView, new r(s12Var4, this, pVar));
        }
        h(vsVar, 1);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
        return "FinderLiveTimeLineItem";
    }
}
