package ur3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.rtmp.TXLiveConstants;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.o;
import rg0.j1;
import vr3.r;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f375270a;

    /* renamed from: b, reason: collision with root package name */
    public final pp f375271b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f375272c;

    /* renamed from: d, reason: collision with root package name */
    public final int f375273d;

    public g(Context context, int i16, pp baseAdapter) {
        o.g(context, "context");
        o.g(baseAdapter, "baseAdapter");
        this.f375270a = context;
        this.f375271b = baseAdapter;
        SnsMethodCalculate.markStartTimeMs("enableAdImproveFeed", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        int iR = j1.u().d().r(y2.USERINFO_SNS_AD_FEED_NEW_INT_SYNC, 0);
        if (iR != 1) {
            if (iR != 2) {
                SnsMethodCalculate.markStartTimeMs("getAdImproveFeedExpValue", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
                int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_ad_improve_feed_enable, -1);
                SnsMethodCalculate.markEndTimeMs("getAdImproveFeedExpValue", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
                z = iSa == 1;
                SnsMethodCalculate.markEndTimeMs("enableAdImproveFeed", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
            }
            this.f375272c = z;
            SnsMethodCalculate.markStartTimeMs("getAdImproveFeedExpValue", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
            int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_ad_improve_feed_enable, -1);
            SnsMethodCalculate.markEndTimeMs("getAdImproveFeedExpValue", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
            this.f375273d = iSa2;
        }
        z = true;
        SnsMethodCalculate.markEndTimeMs("enableAdImproveFeed", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        this.f375272c = z;
        SnsMethodCalculate.markStartTimeMs("getAdImproveFeedExpValue", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        int iSa22 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_ad_improve_feed_enable, -1);
        SnsMethodCalculate.markEndTimeMs("getAdImproveFeedExpValue", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        this.f375273d = iSa22;
    }

    public final int a(int i16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
        pp ppVar = this.f375271b;
        int iJ = ppVar.j(i16);
        SnsInfo snsInfoI = ppVar.i(i16);
        if ((snsInfoI == null || snsInfo == null || snsInfoI.field_snsId != snsInfo.field_snsId) ? false : true) {
            if (!this.f375272c) {
                SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
                return iJ;
            }
            SnsMethodCalculate.markStartTimeMs("transformViewType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter$Companion");
            if (iJ == 19) {
                iJ = 45;
            }
            SnsMethodCalculate.markEndTimeMs("transformViewType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter$Companion");
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
            return iJ;
        }
        g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 7);
        StringBuilder sb6 = new StringBuilder("adapterSnsInfo != struct.snsInfo, pos=");
        sb6.append(i16);
        sb6.append(", adapterSnsInfo=");
        sb6.append(snsInfoI != null ? Long.valueOf(snsInfoI.field_snsId) : null);
        sb6.append(", struct.snsInfo=");
        sb6.append(snsInfo != null ? Long.valueOf(snsInfo.field_snsId) : null);
        m2.e("MicroMsg.Improve.SnsAdTimelineImproveAdapter", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
        return iJ;
    }

    public final void b(int i16, com.tencent.mm.plugin.sns.ad.improve.base.item.a aVar, vs vsVar, int i17) {
        SnsMethodCalculate.markStartTimeMs("updateItemView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("updateItemView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
            return;
        }
        if (vsVar.f160842a == null) {
            SnsMethodCalculate.markEndTimeMs("updateItemView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
            return;
        }
        r baseDataProvider = aVar.getBaseDataProvider();
        o.e(baseDataProvider, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        b bVar = (b) baseDataProvider;
        SnsInfo snsInfoH = bVar.h();
        SnsInfo snsInfo = vsVar.f160842a;
        boolean z16 = true;
        if (snsInfoH != null && snsInfoH.field_snsId == snsInfo.field_snsId && snsInfoH.field_createTime == snsInfo.field_createTime) {
            z16 = false;
        }
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        bVar.f375256b = vsVar;
        bVar.f375257c = i17;
        bVar.f375258d = i16;
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        aVar.b(z16);
        m2.j("MicroMsg.Improve.SnsAdTimelineImproveAdapter", "update struct, adChanged=" + z16 + ", view:" + aVar.a() + ", hash:" + aVar.hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("updateItemView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
    }
}
