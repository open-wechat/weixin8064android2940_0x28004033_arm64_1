package bu3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import bv3.t0;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.widget.living.i0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class i implements fr3.b {

    /* renamed from: a */
    public final /* synthetic */ r3 f18118a;

    /* renamed from: b */
    public final /* synthetic */ j f18119b;

    /* renamed from: c */
    public final /* synthetic */ String f18120c;

    /* renamed from: d */
    public final /* synthetic */ String f18121d;

    /* renamed from: e */
    public final /* synthetic */ Context f18122e;

    /* renamed from: f */
    public final /* synthetic */ int f18123f;

    /* renamed from: g */
    public final /* synthetic */ SnsInfo f18124g;

    /* renamed from: h */
    public final /* synthetic */ AdClickActionInfo f18125h;

    /* renamed from: i */
    public final /* synthetic */ String f18126i;

    public i(r3 r3Var, j jVar, String str, String str2, Context context, int i16, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, String str3) {
        this.f18118a = r3Var;
        this.f18119b = jVar;
        this.f18120c = str;
        this.f18121d = str2;
        this.f18122e = context;
        this.f18123f = i16;
        this.f18124g = snsInfo;
        this.f18125h = adClickActionInfo;
        this.f18126i = str3;
    }

    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        String str2;
        AdClickActionInfo adClickActionInfo;
        int i18;
        boolean z16;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2$doNoticeLogic$1");
        r3 r3Var = this.f18118a;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        this.f18119b.getClass();
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        StringBuilder sb6 = new StringBuilder("outSnsId is ");
        sb6.append(this.f18120c);
        sb6.append(", snsId is ");
        sb6.append(str);
        sb6.append(", finderUsername is ");
        String str3 = this.f18121d;
        sb6.append(str3);
        sb6.append(", actionType is ");
        sb6.append(i16);
        sb6.append(", errorCode is ");
        sb6.append(i17);
        m2.j("AdFinderLiveNoticeClick2", sb6.toString(), null);
        SnsInfo snsInfo = this.f18124g;
        Context context = this.f18122e;
        if (i17 == 0) {
            i0.g(str, 513);
            com.tencent.mm.plugin.sns.ad.widget.living.b bVar = new com.tencent.mm.plugin.sns.ad.widget.living.b(context);
            int i19 = this.f18123f;
            SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
            if (str == null || (adClickActionInfo = this.f18125h) == null || snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
                str2 = str3;
            } else {
                bVar.f153900i = adClickActionInfo;
                bVar.f153899h = snsInfo;
                bVar.f153901m = i19;
                bVar.f153902n = str;
                if (i19 == 0) {
                    str2 = str3;
                    i18 = 1;
                } else {
                    str2 = str3;
                    i18 = 2;
                }
                bVar.f153907s = new SnsAdClick(i19, i18, snsInfo.field_snsId, 41, 41);
                i1 i1Var = bVar.f153897f;
                String str4 = bVar.f153896e;
                if (i1Var == null) {
                    m2.j(str4, "init finder notice success bottomSheet", null);
                    SnsMethodCalculate.markStartTimeMs("initBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
                    SnsMethodCalculate.markStartTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
                    Context context2 = bVar.f153895d;
                    View viewInflate = LayoutInflater.from(context2).inflate(R.layout.cqt, (ViewGroup) null);
                    kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                    bVar.f153898g = viewInflate;
                    bVar.f153903o = (TextView) viewInflate.findViewById(R.id.kfl);
                    bVar.f153904p = (TextView) viewInflate.findViewById(R.id.fv1);
                    bVar.f153905q = (TextView) viewInflate.findViewById(R.id.osy);
                    bVar.f153906r = (TextView) viewInflate.findViewById(R.id.d2m);
                    View viewFindViewById = viewInflate.findViewById(R.id.bys);
                    kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                    viewFindViewById.setOnClickListener(bVar);
                    Button button = (Button) viewInflate.findViewById(R.id.kfg);
                    if (button != null) {
                        button.setOnClickListener(bVar);
                    }
                    TextView textView = bVar.f153903o;
                    oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
                    TextView textView2 = bVar.f153904p;
                    oj.o0(textView2 != null ? textView2.getPaint() : null, 0.8f);
                    TextView textView3 = bVar.f153905q;
                    oj.o0(textView3 != null ? textView3.getPaint() : null, 0.8f);
                    TextView textView4 = bVar.f153906r;
                    oj.o0(textView4 != null ? textView4.getPaint() : null, 0.8f);
                    SnsMethodCalculate.markEndTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
                    z16 = true;
                    z17 = false;
                    i1 i1Var2 = new i1(context2, true, 0);
                    bVar.f153897f = i1Var2;
                    i1Var2.r(bVar.f153898g, true);
                    i1 i1Var3 = bVar.f153897f;
                    if (i1Var3 != null) {
                        i1Var3.e(true);
                    }
                    i1 i1Var4 = bVar.f153897f;
                    if (i1Var4 != null) {
                        i1Var4.M1 = true;
                    }
                    SnsMethodCalculate.markEndTimeMs("initBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
                    SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
                    TextView textView5 = bVar.f153904p;
                    if (textView5 != null) {
                        AdClickActionInfo adClickActionInfo2 = bVar.f153900i;
                        textView5.setText(adClickActionInfo2 != null ? adClickActionInfo2.f152820a0 : null);
                    }
                    SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
                } else {
                    z16 = true;
                    z17 = false;
                }
                i1 i1Var5 = bVar.f153897f;
                if (i1Var5 != null && !i1Var5.i()) {
                    z17 = z16;
                }
                if (z17) {
                    m2.j(str4, "show finder notice success bottomSheet, snsId is " + bVar.f153902n + ", mSource is " + bVar.f153901m, null);
                    i1 i1Var6 = bVar.f153897f;
                    if (i1Var6 != null) {
                        i1Var6.u();
                    }
                }
                SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
            }
        } else {
            str2 = str3;
            fr3.h.b(context, i17);
        }
        String finderUsername = str2;
        kotlin.jvm.internal.o.f(finderUsername, "$finderUsername");
        String finderLiveNoticeId = this.f18126i;
        kotlin.jvm.internal.o.f(finderLiveNoticeId, "$finderLiveNoticeId");
        SnsMethodCalculate.markStartTimeMs("access$reportResultData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        SnsMethodCalculate.markStartTimeMs("reportResultData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        String str5 = snsInfo.getAdXml().adExtInfo;
        String str6 = snsInfo.getAdInfo(this.f18123f).uxInfo;
        fr3.a aVar = new fr3.a();
        aVar.c(str, str6, str5, finderUsername, finderLiveNoticeId, i17, 3);
        t0.a(aVar);
        SnsMethodCalculate.markEndTimeMs("reportResultData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        SnsMethodCalculate.markEndTimeMs("access$reportResultData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2$doNoticeLogic$1");
    }
}
