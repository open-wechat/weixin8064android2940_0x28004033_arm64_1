package com.tencent.mm.plugin.sns.ui.listener;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159836d;

    public o(i iVar) {
        this.f159836d = iVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public void a(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$13");
        Object tag = view.getTag();
        boolean z16 = tag instanceof BaseTimeLineItem.BaseViewHolder;
        if (z16 || (tag instanceof SnsInfo)) {
            SnsInfo snsInfoA = z16 ? com.tencent.mm.plugin.sns.storage.g1.a(((BaseTimeLineItem.BaseViewHolder) tag).f159360d) : tag instanceof SnsInfo ? (SnsInfo) tag : null;
            oq4.l.g("favorite");
            ADXml adXml = snsInfoA.getAdXml();
            ADInfo aDInfoU = i.u(this.f159836d, snsInfoA);
            if (adXml.isLinkAd()) {
                if (adXml.isLandingPagesAd()) {
                    contextMenu.add(0, 2, 0, view.getContext().getString(R.string.hjg));
                } else if (aDInfoU.adActionType == 0) {
                    contextMenu.add(0, 3, 0, view.getContext().getString(R.string.hjg));
                }
            }
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            exDeviceHaveBindNetworkDeviceEvent.f51489g.f212579c = snsInfoA.getLocalid();
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                contextMenu.add(0, 18, 0, view.getContext().getString(R.string.f46479x2));
            }
            if (snsInfoA != null) {
                com.tencent.mm.plugin.sns.abtest.a.b(contextMenu, snsInfoA);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$13");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$13");
        if (!(view.getTag() instanceof BaseTimeLineItem.BaseViewHolder) && !(view.getTag() instanceof SnsInfo)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$13");
            return false;
        }
        Object tag = view.getTag();
        SnsInfo snsInfoA = tag instanceof BaseTimeLineItem.BaseViewHolder ? com.tencent.mm.plugin.sns.storage.g1.a(((BaseTimeLineItem.BaseViewHolder) view.getTag()).f159360d) : tag instanceof SnsInfo ? (SnsInfo) tag : null;
        if (snsInfoA != null) {
            this.f159836d.f159803k.c(view, snsInfoA.getLocalid(), snsInfoA.getTimeLine());
        }
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$13");
        return true;
    }
}
