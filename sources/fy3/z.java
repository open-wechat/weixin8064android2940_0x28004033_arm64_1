package fy3;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.w4;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vending.base.Vending;
import com.tencent.mm.vfs.w6;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import r53.i3;
import rg0.j1;
import rj1.c1;
import s00.x0;
import wq4.d8;
import wq4.q64;
import wq4.r50;
import wq4.s12;
import yt.r2;

/* loaded from: classes4.dex */
public class z extends BaseAdapter implements w4 {

    /* renamed from: i */
    public static final HashMap f234238i = new HashMap();

    /* renamed from: m */
    public static boolean f234239m = false;

    /* renamed from: n */
    public static final int f234240n = 2;

    /* renamed from: d */
    public final pp f234241d;

    /* renamed from: e */
    public final hy3.b f234242e;

    /* renamed from: f */
    public boolean f234243f = false;

    /* renamed from: g */
    public boolean f234244g;

    /* renamed from: h */
    public final ur3.g f234245h;

    public z(MMActivity mMActivity, ListView listView, com.tencent.mm.plugin.sns.ui.listener.i iVar, l1 l1Var, int i16, String str, hy3.b bVar, com.tencent.mm.vending.base.p pVar) {
        new SparseArray();
        pp ppVar = new pp(mMActivity, listView, iVar, l1Var, i16, this);
        this.f234241d = ppVar;
        this.f234245h = new ur3.g(mMActivity, l1Var.m(), ppVar);
        SnsMethodCalculate.markStartTimeMs("setIsFromMainTimeline", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        ppVar.f160247e = true;
        SnsMethodCalculate.markEndTimeMs("setIsFromMainTimeline", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        hy3.b cVar = bVar == null ? new hy3.c() : bVar;
        this.f234242e = cVar;
        hy3.a aVar = (hy3.a) cVar;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        aVar.f265695p = mMActivity;
        aVar.f265694o = ppVar;
        aVar.f265697r = str;
        j1.i();
        aVar.f265698s = ((u1) ((i3) j1.s(i3.class))).fa();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        d65.b.b("Vending.ForwardVending", "Vending.setRangeSize(%s)", 10);
        cVar.f199332d = 10;
        cVar.addVendingDataChangedCallback(pVar);
    }

    public static /* synthetic */ HashMap a() {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        HashMap map = f234238i;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return map;
    }

    public static void c(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("addClickInfo", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        l4.xd().post(new b0(snsInfo));
        SnsMethodCalculate.markEndTimeMs("addClickInfo", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
    }

    public static void d(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("addToPreauth", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        r50 r50Var = timeLineObject.ContentObj;
        if (r50Var == null || TextUtils.isEmpty(r50Var.f408749g)) {
            SnsMethodCalculate.markEndTimeMs("addToPreauth", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            return;
        }
        sj1.f0 f0Var = (sj1.f0) j1.s(sj1.f0.class);
        r50 r50Var2 = timeLineObject.ContentObj;
        String str = r50Var2.f408749g;
        int i16 = f234240n;
        d8 d8Var = timeLineObject.AppInfo;
        ((c1) f0Var).e(str, i16, d8Var != null ? d8Var.f397209d : "", r50Var2.f408748f, r50Var2.f408746d, "timeline", 1);
        SnsMethodCalculate.markEndTimeMs("addToPreauth", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
    }

    public static void f(TimeLineObject timeLineObject) {
        q64 q64Var;
        SnsMethodCalculate.markStartTimeMs("addToPreload", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        if (TextUtils.isEmpty(timeLineObject.ContentObj.f408749g) || !timeLineObject.ContentObj.f408749g.contains(w9.a(R.string.fy9))) {
            SnsMethodCalculate.markEndTimeMs("addToPreload", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            return;
        }
        q64 q64Var2 = timeLineObject.ContentObj.f408753n;
        int i16 = q64Var2 != null ? q64Var2.f408056d : -1;
        sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
        String str = timeLineObject.ContentObj.f408749g;
        int i17 = f234240n;
        ((rj1.f0) uVar).c(str, i16, i17, timeLineObject.publicUserName, timeLineObject.Id, null, null, timeLineObject.UserName, Integer.valueOf(timeLineObject.CreateTime), Long.valueOf(((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).g("__sns_timeline__")));
        if (!f234239m && i16 != -1) {
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            if (p1.e(24)) {
                f234239m = true;
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).v(i17);
            }
        }
        if (i16 == 16 && (q64Var = timeLineObject.ContentObj.f408753n) != null && !x8.K0(q64Var.f408065p)) {
            r2 r2Var = (r2) n0.c(r2.class);
            String str2 = timeLineObject.ContentObj.f408753n.f408065p;
            ((xt.k) r2Var).getClass();
            String strB = vj.c.b(str2, 4, true);
            String strB2 = au.a.b(strB);
            if (!w6.k(strB2)) {
                wu0.f fVar = new wu0.f();
                fVar.f417281b = true;
                fVar.f417285f = strB2;
                vu0.a.b().d(strB, fVar.a(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("addToPreload", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
    }

    public static void l(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("recordScan", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        l4.xd().post(new d0(snsInfo, i16));
        SnsMethodCalculate.markEndTimeMs("recordScan", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
    }

    public static void m(List list, int i16) {
        SnsMethodCalculate.markStartTimeMs("useSdkRouteReport", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("useSdkRouteReport", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            return;
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                Map mapH = ux1.o.f376758a.h((Map) map.get("event_params"), i16);
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ld(((Long) map.get("event_time")).longValue(), (String) map.get("event_id"), mapH, 26236, false);
            }
        } catch (Exception e16) {
            m2.j("MicroMsg.SnsTimeLineVendingAdapter", "err !!!" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("useSdkRouteReport", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public void a2(String str) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        this.f234242e.notifyVendingDataChange();
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
    }

    public pp g() {
        SnsMethodCalculate.markStartTimeMs("getBaseAdapter", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        SnsMethodCalculate.markEndTimeMs("getBaseAdapter", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return this.f234241d;
    }

    @Override // android.widget.Adapter, com.tencent.mm.plugin.sns.ui.w4
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        int i16 = this.f234242e.f199333e;
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return i16;
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        SnsInfo item = getItem(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return item;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        pp ppVar = this.f234241d;
        SnsInfo snsInfoI = ppVar.i(i16);
        if (snsInfoI.isAd()) {
            int iA = this.f234245h.a(i16, snsInfoI);
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            return iA;
        }
        int iJ = ppVar.j(i16);
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return iJ;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        String str;
        String str2;
        String str3;
        int iJ;
        SnsInfo snsInfoI;
        TimeLineObject timeLine;
        r50 r50Var;
        s12 s12Var;
        View view2;
        String str4;
        yr3.d dVar;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        vs vsVarL1 = l1(i16);
        View viewC = null;
        if (vsVarL1.f160863q) {
            ur3.g gVar = this.f234245h;
            gVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
            if (view != null && !(view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a)) {
                m2.s("MicroMsg.Improve.SnsAdTimelineImproveAdapter", "convertView !is AbstractAdItem", null);
                SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
            } else if (vsVarL1.f160842a == null) {
                m2.e("MicroMsg.Improve.SnsAdTimelineImproveAdapter", "getView, snsInfo==null", null);
                SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
            } else {
                if (gVar.f375272c) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 1);
                    SnsMethodCalculate.markStartTimeMs("preHandleStruct", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
                    System.currentTimeMillis();
                    ArrayList arrayListF = pp.f(vsVarL1.f160842a.getSnsId());
                    vsVarL1.f160849d0 = i16;
                    ArrayList arrayList = vsVarL1.f160851e0;
                    arrayList.clear();
                    arrayList.addAll(arrayListF);
                    System.currentTimeMillis();
                    SnsMethodCalculate.markEndTimeMs("preHandleStruct", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
                    int iA = gVar.a(i16, vsVarL1.f160842a);
                    if (view == null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SnsMethodCalculate.markStartTimeMs("getItemViewByType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
                        str3 = "";
                        if (iA == 45) {
                            str2 = "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter";
                            pp ppVar = gVar.f375271b;
                            str4 = "getView";
                            dVar = new yr3.d(gVar.f375270a, new ur3.b(ppVar), new ur3.a(ppVar), new ur3.f());
                        } else {
                            str4 = "getView";
                            str2 = "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter";
                            dVar = null;
                        }
                        SnsMethodCalculate.markEndTimeMs("getItemViewByType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
                        if (dVar != null) {
                            dVar.c();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            gVar.b(i16, dVar, vsVarL1, iA);
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                            e04.b bVar = e04.b.f217659a;
                            bVar.c(i16, false);
                            bVar.a(i16, jCurrentTimeMillis2);
                            bVar.b(i16, jCurrentTimeMillis3);
                            String strA = dVar.a();
                            if (strA == null) {
                                strA = str3;
                            }
                            bVar.f(i16, strA);
                            bVar.e(i16, true);
                            bVar.d(i16);
                            m2.j("MicroMsg.Improve.SnsAdTimelineImproveAdapter", "getView, create pos=" + i16 + ", viewType=" + iA + ", createCost=" + jCurrentTimeMillis2 + ", getViewCost=" + jCurrentTimeMillis3 + ", view=" + dVar.a() + ", hash=" + Integer.valueOf(dVar.hashCode()), null);
                        }
                        str = str4;
                        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
                        viewC = dVar;
                    } else {
                        str = "getView";
                        str2 = "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter";
                        str3 = "";
                        if (view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) {
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            com.tencent.mm.plugin.sns.ad.improve.base.item.a aVar = (com.tencent.mm.plugin.sns.ad.improve.base.item.a) view;
                            gVar.b(i16, aVar, vsVarL1, iA);
                            long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis4;
                            e04.b bVar2 = e04.b.f217659a;
                            bVar2.c(i16, true);
                            bVar2.a(i16, jCurrentTimeMillis5);
                            bVar2.b(i16, jCurrentTimeMillis5);
                            String strA2 = aVar.a();
                            bVar2.f(i16, strA2 == null ? str3 : strA2);
                            bVar2.e(i16, true);
                            bVar2.d(i16);
                            m2.j("MicroMsg.Improve.SnsAdTimelineImproveAdapter", "getView, reuse " + i16 + ", viewType=" + iA + ", getViewCost=" + jCurrentTimeMillis5 + ", view=" + aVar.a() + ", hash=" + aVar.hashCode(), null);
                            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
                            viewC = view;
                        } else {
                            view2 = null;
                        }
                    }
                } else {
                    str = "getView";
                    str2 = "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter";
                    str3 = "";
                    view2 = null;
                    if (gVar.f375273d == -1) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 8);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 2);
                    }
                }
                Objects.toString(view);
                SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.adapter.list.SnsAdTimelineImproveAdapter");
                viewC = view2;
            }
            str = "getView";
            str2 = "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter";
            str3 = "";
        } else {
            str = "getView";
            str2 = "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter";
            str3 = "";
        }
        pp ppVar2 = this.f234241d;
        if (viewC != null) {
            com.tencent.mm.plugin.sns.statistics.o oVarA = ppVar2.f160244b.f159689d.a();
            SnsInfo snsInfo = vsVarL1.f160842a;
            oVarA.b(snsInfo, snsInfo.getTimeLine(), i16);
            ppVar2.f160263u.put(Integer.valueOf(i16), viewC);
        } else {
            viewC = ppVar2.c(i16, view);
        }
        String str5 = str2;
        SnsMethodCalculate.markStartTimeMs("reportSdkSnsLive", str5);
        if (viewC != null && ppVar2 != null && (((iJ = ppVar2.j(i16)) == 20 || iJ == 33) && (snsInfoI = ppVar2.i(i16)) != null && (r50Var = (timeLine = snsInfoI.getTimeLine()).ContentObj) != null && (s12Var = r50Var.f408758s) != null)) {
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Wc(viewC);
            if (!((v4) ((x0) n0.c(x0.class))).pe(s12Var)) {
                HashMap map = new HashMap();
                map.put("feed_id", s12Var.getString(2));
                map.put("live_id", s12Var.getString(0));
                map.put("comment_scene", "temp_6");
                map.put("finder_username", s12Var.getString(1));
                map.put("session_buffer", str3);
                kq1.a aVar2 = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
                aVar2.pe(viewC, "live_room_card_item");
                aVar2.Xd(viewC, map);
                aVar2.da(viewC, new a0(this, s12Var, timeLine));
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportSdkSnsLive", str5);
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        viewC.setTag(R.id.n8b, Integer.valueOf(vsVarL1.f160842a.field_type));
        viewC.setTag(R.id.n8a, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs(str, str5);
        return viewC;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        SnsMethodCalculate.markStartTimeMs("getViewTypeCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        SnsMethodCalculate.markEndTimeMs("getViewTypeCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return 48;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003b A[EDGE_INSN: B:51:0x003b->B:47:0x003b BREAK  A[LOOP:0: B:30:0x0009->B:53:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long h(boolean r10) {
        /*
            r9 = this;
            java.lang.String r0 = "getCurFirstSnsId"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            r3 = r2
        L9:
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = r9.getItem(r2)
            r5 = 0
            if (r10 == 0) goto L1b
            if (r4 == 0) goto L2c
            long r7 = r4.field_snsId
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 == 0) goto L2c
        L19:
            r5 = r7
            goto L3b
        L1b:
            if (r4 == 0) goto L2c
            r7 = 32
            boolean r7 = r4.isSourceExist(r7)
            if (r7 != 0) goto L2c
            long r7 = r4.field_snsId
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 == 0) goto L2c
            goto L19
        L2c:
            int r3 = r3 + 1
            int r2 = r2 + 1
            int r4 = r9.getCount()
            if (r2 < r4) goto L37
            goto L3b
        L37:
            r4 = 500(0x1f4, float:7.0E-43)
            if (r3 <= r4) goto L9
        L3b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fy3.z.h(boolean):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long j() {
        /*
            r9 = this;
            java.lang.String r0 = "getCurLastSnsId"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r9.getCount()
            int r2 = r2 + (-1)
            r3 = 0
        Le:
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = r9.getItem(r2)
            r5 = 0
            if (r4 == 0) goto L26
            r7 = 32
            boolean r7 = r4.isSourceExist(r7)
            if (r7 != 0) goto L26
            long r7 = r4.field_snsId
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 == 0) goto L26
            r5 = r7
            goto L31
        L26:
            int r3 = r3 + 1
            int r2 = r2 + (-1)
            if (r2 >= 0) goto L2d
            goto L31
        L2d:
            r4 = 500(0x1f4, float:7.0E-43)
            if (r3 <= r4) goto Le
        L31:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fy3.z.j():long");
    }

    public hy3.b k() {
        SnsMethodCalculate.markStartTimeMs("getVending", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        SnsMethodCalculate.markEndTimeMs("getVending", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return this.f234242e;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public vs l1(int i16) {
        SnsMethodCalculate.markStartTimeMs("genStruct", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        vs vsVar = (vs) k().a(i16);
        SnsMethodCalculate.markEndTimeMs("genStruct", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return vsVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public /* bridge */ /* synthetic */ Vending s1() {
        SnsMethodCalculate.markStartTimeMs("getVending", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        hy3.b bVarK = k();
        SnsMethodCalculate.markEndTimeMs("getVending", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return bVarK;
    }

    @Override // android.widget.Adapter, com.tencent.mm.plugin.sns.ui.w4
    public SnsInfo getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        vs vsVar = (vs) this.f234242e.a(i16);
        if (vsVar == null) {
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            return null;
        }
        SnsInfo snsInfo = vsVar.f160842a;
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        return snsInfo;
    }
}
