package jz3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.memory.ui.QPictureView;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.ad;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import h21.b5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.coroutines.Continuation;
import wq4.ev6;
import wq4.r50;

/* loaded from: classes4.dex */
public final class h3 extends i2 {

    /* renamed from: x1, reason: collision with root package name */
    public static final /* synthetic */ int f284991x1 = 0;

    /* renamed from: p1, reason: collision with root package name */
    public ViewGroup f284992p1;

    /* renamed from: q1, reason: collision with root package name */
    public TagImageView f284993q1;

    /* renamed from: r1, reason: collision with root package name */
    public ImageView f284994r1;

    /* renamed from: s1, reason: collision with root package name */
    public TextView f284995s1;

    /* renamed from: t1, reason: collision with root package name */
    public TextView f284996t1;

    /* renamed from: u1, reason: collision with root package name */
    public final int f284997u1;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f284998v1;

    /* renamed from: w1, reason: collision with root package name */
    public String f284999w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f284997u1 = 2;
        this.f284999w1 = "";
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new g3(this, null), continuation);
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        return objG;
    }

    @Override // kz3.f1, jz3.s0
    public Object c(c75.s0 s0Var, pz3.a aVar, int i16, boolean z16, Continuation continuation) {
        String str;
        kz3.g gVar;
        SnsInfo snsInfoG1;
        r50 r50Var;
        LinkedList linkedList;
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        Iterator it = kz3.f1.J(this).iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                gVar = null;
                break;
            }
            gVar = (kz3.g) it.next();
            if (gVar instanceof kz3.z0) {
                break;
            }
        }
        if (gVar == null) {
            ArrayList<kz3.g> clickInstanceList = getClickInstanceList();
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kz3.z0 z0Var = new kz3.z0(context);
            kz3.g.l(z0Var, this.f284992p1, false, true, false, 10, null);
            clickInstanceList.add(z0Var);
        }
        this.f284999w1 = aVar.k().f1();
        SnsMethodCalculate.markStartTimeMs("reportSth", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        pz3.a data = getData();
        nz3.p pVarK2 = data != null ? data.k() : null;
        pz3.a data2 = getData();
        TimeLineObject timeLineObjectM1 = (data2 == null || (pVarK = data2.k()) == null) ? null : pVarK.m1();
        if ((timeLineObjectM1 == null || (r50Var = timeLineObjectM1.ContentObj) == null || (linkedList = r50Var.f408750h) == null || !(linkedList.isEmpty() ^ true)) ? false : true) {
            r50 r50Var2 = timeLineObjectM1.ContentObj;
            if (r50Var2 != null && r50Var2.f408747e == 30) {
                z4 z4Var = (z4) bv4.n0.c(z4.class);
                ev6 ev6Var = timeLineObjectM1.weappInfo;
                b5 b5VarDa = ((h21.m3) z4Var).da(ev6Var != null ? ev6Var.f398540d : null);
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                String str2 = b5VarDa != null ? b5VarDa.field_appId : null;
                if (str2 == null) {
                    str2 = "";
                }
                kq1.a aVar2 = (kq1.a) vVar;
                aVar2.pe(this.f284992p1, "sns_app_brand_card");
                ViewGroup viewGroup = this.f284992p1;
                oh5.l[] lVarArr = new oh5.l[6];
                lVarArr[0] = new oh5.l("card_id", timeLineObjectM1.Id);
                lVarArr[1] = new oh5.l("card_type", "3");
                lVarArr[2] = new oh5.l("appid", str2);
                ev6 ev6Var2 = timeLineObjectM1.weappInfo;
                lVarArr[3] = new oh5.l("pagepath", ev6Var2 != null ? ev6Var2.f398541e : null);
                lVarArr[4] = new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "3");
                if (pVarK2 != null && (snsInfoG1 = pVarK2.g1()) != null) {
                    str = snsInfoG1.field_userName;
                }
                lVarArr[5] = new oh5.l("share_username", str);
                Map mapJ = ph5.c1.j(lVarArr);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapJ.entrySet()) {
                    if (((String) entry.getValue()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                aVar2.Xd(viewGroup, linkedHashMap);
                aVar2.xd(this.f284992p1, 40, 12, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportSth", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        Object objC = super.c(s0Var, aVar, i16, z16, continuation);
        if (objC == uh5.a.f373049d) {
            SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
            gr1.e.f255482a.e(12076, "BrowseOtherFeedCount", this.f284999w1);
            return objC;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        return f0Var;
    }

    @Override // jz3.c2
    public QPictureView getTagImgView() {
        SnsMethodCalculate.markStartTimeMs("getTagImgView", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        TagImageView tagImageView = this.f284993q1;
        SnsMethodCalculate.markEndTimeMs("getTagImgView", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        return tagImageView;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        return 1;
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        View viewInflate = ad.b(getContext()).inflate(R.layout.csy, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f284992p1 = viewGroup;
        this.f284993q1 = (TagImageView) viewGroup.findViewById(R.id.h9t);
        this.f284994r1 = (ImageView) viewGroup.findViewById(R.id.nh7);
        this.f284995s1 = (TextView) viewGroup.findViewById(R.id.m4o);
        this.f284996t1 = (TextView) viewGroup.findViewById(R.id.odj);
        ViewGroup viewGroup2 = this.f284992p1;
        if (viewGroup2 != null) {
            viewGroup2.setTag(R.id.h9t, this.f284993q1);
        }
        ViewGroup viewGroup3 = this.f284992p1;
        if (viewGroup3 != null) {
            viewGroup3.setTag(R.id.nh7, this.f284994r1);
        }
        ViewGroup viewGroup4 = this.f284992p1;
        if (viewGroup4 != null) {
            viewGroup4.setTag(R.id.m4o, this.f284995s1);
        }
        ViewGroup viewGroup5 = this.f284992p1;
        if (viewGroup5 != null) {
            viewGroup5.setTag(R.id.odj, this.f284996t1);
        }
        TextView textView = this.f284996t1;
        if (textView != null) {
            textView.setTextColor(is4.a.d(getContext(), R.color.a0c));
        }
        pw3.x0.A0(this.f284993q1, getContext());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams.f6583s = 0;
        ViewGroup viewGroup6 = this.f284992p1;
        kotlin.jvm.internal.o.d(viewGroup6);
        oh5.l lVar = new oh5.l(viewGroup6, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.OtherImproveTimelineItem");
        return "OtherImproveTimelineItem";
    }
}
