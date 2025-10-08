package com.tencent.mm.plugin.sns.ui.item;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.item.c1;
import com.tencent.mm.plugin.sns.ui.item.d1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.wy;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.sy5;

/* loaded from: classes4.dex */
public class d1 extends BaseTimeLineItem {

    /* renamed from: t, reason: collision with root package name */
    public String f159426t = "";

    /* renamed from: u, reason: collision with root package name */
    public boolean f159427u = false;

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.WsFoldTimeLineItem");
        c1 c1Var = (c1) baseViewHolder;
        if (BaseTimeLineItem.s(baseViewHolder) == null || BaseTimeLineItem.s(baseViewHolder).getParent() == null) {
            c1Var.I0 = (LinearLayout) baseViewHolder.f159370i.findViewById(R.id.ncw);
            c1Var.H0 = true;
        } else {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.f45528cv1);
            if (!c1Var.H0) {
                c1Var.I0 = (LinearLayout) BaseTimeLineItem.s(baseViewHolder).inflate();
                c1Var.H0 = true;
            }
        }
        c1Var.J0 = (TextView) c1Var.I0.findViewById(R.id.f43272nd3);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.WsFoldTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) throws Resources.NotFoundException {
        int i18;
        sy5 sy5Var;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.WsFoldTimeLineItem");
        final c1 c1Var = (c1) baseViewHolder;
        if (vsVar.f160845b0 == null || (sy5Var = vsVar.f160847c0) == null || x8.L0(sy5Var.f410291d)) {
            i18 = 1;
        } else {
            int size = vsVar.f160847c0.f410291d.size();
            uz3.e0 e0Var = uz3.e0.f377124a;
            final String strA = "";
            if (size == 1) {
                if (x8.K0(vsVar.f160847c0.f410292e)) {
                    SnsInfo snsInfoE1 = l4.ic().e1(((Long) vsVar.f160847c0.f410291d.get(0)).longValue());
                    if (snsInfoE1 != null) {
                        strA = e0Var.a(snsInfoE1.getTimeLine().ContentObj.f408747e, vsVar.f160847c0.f410291d.size());
                    }
                } else {
                    strA = vsVar.f160847c0.f410292e;
                }
            } else if (vsVar.f160847c0.f410291d.size() > 1) {
                if (x8.K0(vsVar.f160847c0.f410292e)) {
                    SnsInfo snsInfoE12 = l4.ic().e1(((Long) vsVar.f160847c0.f410291d.get(0)).longValue());
                    if (snsInfoE12 != null) {
                        strA = e0Var.a(snsInfoE12.getTimeLine().ContentObj.f408747e, vsVar.f160847c0.f410291d.size());
                    }
                } else {
                    strA = vsVar.f160847c0.f410292e;
                    this.f159426t = a3.f181960a.getResources().getString(R.string.jay, Integer.valueOf(vsVar.f160847c0.f410291d.size()));
                    this.f159427u = true;
                }
            }
            if (!this.f159427u) {
                TextView textView = c1Var.J0;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = c1Var.J0.getContext();
                float textSize = c1Var.J0.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strA, textSize));
            }
            if (this.f159427u) {
                c1Var.J0.post(new Runnable() { // from class: uz3.d0$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        d1 d1Var = this.f377119d;
                        d1Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("lambda$fillItem$0", "com.tencent.mm.plugin.sns.ui.item.WsFoldTimeLineItem");
                        c1 c1Var2 = c1Var;
                        float textSize2 = c1Var2.J0.getTextSize();
                        int width = c1Var2.I0.getWidth() - (a.h(c1Var2.J0.getContext(), R.dimen.f36506cn) * 2);
                        int i19 = (int) (width / textSize2);
                        String str = strA;
                        int length = str.length();
                        int length2 = d1Var.f159426t.length();
                        int i26 = i19 - length2;
                        int iMin = Math.min(i26, length);
                        m2.j("MicroMsg.BaseTimeLineItem", "finalDesc = " + str + ", suffix = " + d1Var.f159426t, null);
                        m2.j("MicroMsg.BaseTimeLineItem", "textSize = " + textSize2 + ", width = " + width + ", textNumber = " + i19 + ", descLen = " + length + ", suffixLen = " + length2 + ", maxDescLen = " + i26, null);
                        if (iMin > 0) {
                            String str2 = str.substring(0, iMin) + d1Var.f159426t;
                            x90.x xVar2 = (x90.x) n0.c(x90.x.class);
                            Context context2 = c1Var2.J0.getContext();
                            float textSize3 = c1Var2.J0.getTextSize();
                            ((w90.e) xVar2).getClass();
                            c1Var2.J0.setText(a0.j(context2, str2, textSize3));
                        }
                        SnsMethodCalculate.markEndTimeMs("lambda$fillItem$0", "com.tencent.mm.plugin.sns.ui.item.WsFoldTimeLineItem");
                    }
                });
            }
            c1Var.f159378m.setVisibility(8);
            c1Var.L.setVisibility(8);
            c1Var.H.setVisibility(8);
            c1Var.f159353J.setVisibility(8);
            View view = c1Var.K;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/WsFoldTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/item/WsFoldTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wy wyVar = new wy();
            wyVar.f161601a = timeLineObject.UserName;
            wyVar.f161603c = ((Long) vsVar.f160847c0.f410291d.get(0)).longValue();
            LinkedList linkedList = vsVar.f160847c0.f410291d;
            wyVar.f161604d = ((Long) linkedList.get(linkedList.size() - 1)).longValue();
            wyVar.f161602b = vsVar.f160845b0.field_groupId;
            ((ArrayList) wyVar.f161605e).addAll(vsVar.f160847c0.f410291d);
            c1Var.I0.setTag(wyVar);
            c1Var.I0.setOnClickListener(ppVar.f160252j.f160496i);
            vsVar.V = null;
            vsVar.W = null;
            vsVar.G = false;
            vsVar.E = null;
            vsVar.N = false;
            i18 = 1;
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.d0(vsVar.f160856j, true, i16);
        }
        h(vsVar, i18);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.WsFoldTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.WsFoldTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.WsFoldTimeLineItem");
        return "WsFoldTimeLineItem";
    }
}
