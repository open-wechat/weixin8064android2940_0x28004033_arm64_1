package uu3;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView;
import com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout;
import com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView;
import com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d3 {
    public FrameLayout A;
    public float B;
    public final List C;
    public Button D;
    public Button E;
    public Button F;
    public AppCompatImageView G;
    public AppCompatTextView H;
    public final List I;

    /* renamed from: J */
    public ComplianceManagementView f375728J;
    public FrameLayout K;
    public ImageView L;
    public FlexboxLayout M;
    public PromotionBarLayout N;
    public LivingDescBarLayout O;
    public ViewGroup P;
    public LivingDescBarLayout Q;
    public boolean R;
    public com.tencent.mm.plugin.sns.ad.widget.living.j0 S;
    public qu3.p1 T;
    public AdBulletScreenView U;
    public final List V;
    public int W;

    /* renamed from: a */
    public final int f375729a;

    /* renamed from: b */
    public final Context f375730b;

    /* renamed from: c */
    public final SnsInfo f375731c;

    /* renamed from: d */
    public final JSONArray f375732d;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f375733e;

    /* renamed from: f */
    public final oh5.g f375734f;

    /* renamed from: g */
    public final ADXml f375735g;

    /* renamed from: h */
    public final mt3.q f375736h;

    /* renamed from: i */
    public int f375737i;

    /* renamed from: j */
    public int f375738j;

    /* renamed from: k */
    public boolean f375739k;

    /* renamed from: l */
    public boolean f375740l;

    /* renamed from: m */
    public Float f375741m;

    /* renamed from: n */
    public Float f375742n;

    /* renamed from: o */
    public JSONObject f375743o;

    /* renamed from: p */
    public final Map f375744p;

    /* renamed from: q */
    public final Map f375745q;

    /* renamed from: r */
    public final Map f375746r;

    /* renamed from: s */
    public final Map f375747s;

    /* renamed from: t */
    public final List f375748t;

    /* renamed from: u */
    public final List f375749u;

    /* renamed from: v */
    public final List f375750v;

    /* renamed from: w */
    public final List f375751w;

    /* renamed from: x */
    public final List f375752x;

    /* renamed from: y */
    public ViewGroup f375753y;

    /* renamed from: z */
    public ViewGroup f375754z;

    public d3(int i16, Context ctx, SnsInfo snsInfo, JSONArray jSONArray, kotlinx.coroutines.x0 x0Var) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        this.f375729a = i16;
        this.f375730b = ctx;
        this.f375731c = snsInfo;
        this.f375732d = jSONArray;
        this.f375733e = x0Var;
        this.f375734f = oh5.h.a(new c3(this));
        ADXml adXml = snsInfo.getAdXml();
        kotlin.jvm.internal.o.f(adXml, "getAdXml(...)");
        this.f375735g = adXml;
        ADInfo adInfo = snsInfo.getAdInfo();
        adInfo = adInfo == null ? new ADInfo(null) : adInfo;
        TimeLineObject timeLine = snsInfo.getTimeLine();
        kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
        this.f375736h = new mt3.q(adInfo, adXml, timeLine);
        this.f375744p = new LinkedHashMap();
        this.f375745q = new LinkedHashMap();
        this.f375746r = new LinkedHashMap();
        this.f375747s = new LinkedHashMap();
        this.f375748t = new ArrayList();
        this.f375749u = new ArrayList();
        this.f375750v = new ArrayList();
        this.f375751w = new ArrayList();
        this.f375752x = new ArrayList();
        this.B = -1.0f;
        this.C = new ArrayList();
        this.I = new ArrayList();
        this.V = new ArrayList();
    }

    public final void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("genAbsoluteChildren", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        ArrayList arrayList = new ArrayList();
        s3.f376019a.B(jSONObject, b3.f375701d, new a3(jSONObject, arrayList, this));
        if (!arrayList.isEmpty()) {
            this.f375747s.put(jSONObject, arrayList);
        }
        SnsMethodCalculate.markEndTimeMs("genAbsoluteChildren", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
    }

    public final AppCompatImageView b() {
        SnsMethodCalculate.markStartTimeMs("getActionLinkDownloadLogo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        AppCompatImageView appCompatImageView = this.G;
        SnsMethodCalculate.markEndTimeMs("getActionLinkDownloadLogo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return appCompatImageView;
    }

    public final AppCompatTextView c() {
        SnsMethodCalculate.markStartTimeMs("getActionLinkText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        AppCompatTextView appCompatTextView = this.H;
        SnsMethodCalculate.markEndTimeMs("getActionLinkText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return appCompatTextView;
    }

    public final mt3.q d() {
        SnsMethodCalculate.markStartTimeMs("getAdDataModel", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        SnsMethodCalculate.markEndTimeMs("getAdDataModel", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return this.f375736h;
    }

    public final ADXml e() {
        SnsMethodCalculate.markStartTimeMs("getAdxml", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        SnsMethodCalculate.markEndTimeMs("getAdxml", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return this.f375735g;
    }

    public final Button f() {
        SnsMethodCalculate.markStartTimeMs("getClickActionButton", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        Button button = this.D;
        SnsMethodCalculate.markEndTimeMs("getClickActionButton", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return button;
    }

    public final Context g() {
        SnsMethodCalculate.markStartTimeMs("getCtx", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        SnsMethodCalculate.markEndTimeMs("getCtx", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return this.f375730b;
    }

    public final int h() {
        SnsMethodCalculate.markStartTimeMs("getDynamicVersion", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        int i16 = this.f375738j;
        SnsMethodCalculate.markEndTimeMs("getDynamicVersion", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return i16;
    }

    public final ImageView i() {
        SnsMethodCalculate.markStartTimeMs("getEasyBuyImage", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        ImageView imageView = this.L;
        SnsMethodCalculate.markEndTimeMs("getEasyBuyImage", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return imageView;
    }

    public final FlexboxLayout j() {
        SnsMethodCalculate.markStartTimeMs("getGridElementContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        FlexboxLayout flexboxLayout = this.M;
        SnsMethodCalculate.markEndTimeMs("getGridElementContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return flexboxLayout;
    }

    public final String k(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        String strOptString = jSONObject.optString(gl.d4.COL_ID);
        if (strOptString == null) {
            strOptString = "";
        }
        SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return strOptString;
    }

    public final boolean l() {
        SnsMethodCalculate.markStartTimeMs("getInLargeWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        boolean z16 = this.f375739k;
        SnsMethodCalculate.markEndTimeMs("getInLargeWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return z16;
    }

    public final FrameLayout m() {
        SnsMethodCalculate.markStartTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        FrameLayout frameLayout = this.A;
        SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return frameLayout;
    }

    public final ViewGroup n() {
        SnsMethodCalculate.markStartTimeMs("getMainElementContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        ViewGroup viewGroup = this.f375754z;
        SnsMethodCalculate.markEndTimeMs("getMainElementContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return viewGroup;
    }

    public final Map o() {
        SnsMethodCalculate.markStartTimeMs("getObj2ViewMap", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        Map map = this.f375744p;
        SnsMethodCalculate.markEndTimeMs("getObj2ViewMap", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return map;
    }

    public final SnsInfo p() {
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return this.f375731c;
    }

    public final int q() {
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        int i16 = this.f375737i;
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return i16;
    }

    public final FrameLayout r() {
        SnsMethodCalculate.markStartTimeMs("getTagContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        FrameLayout frameLayout = this.K;
        SnsMethodCalculate.markEndTimeMs("getTagContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        return frameLayout;
    }

    public final void s(AppCompatImageView appCompatImageView) {
        SnsMethodCalculate.markStartTimeMs("setActionLinkDownloadLogo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        this.G = appCompatImageView;
        SnsMethodCalculate.markEndTimeMs("setActionLinkDownloadLogo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
    }

    public final void t(AppCompatTextView appCompatTextView) {
        SnsMethodCalculate.markStartTimeMs("setActionLinkText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        this.H = appCompatTextView;
        SnsMethodCalculate.markEndTimeMs("setActionLinkText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
    }
}
