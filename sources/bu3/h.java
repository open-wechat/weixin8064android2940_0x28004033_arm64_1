package bu3;

import android.app.Activity;
import android.content.Context;
import bv3.u0;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.widget.living.i0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import nr3.u4;
import pw3.x0;
import tw4.e1;

/* loaded from: classes4.dex */
public final class h implements fr3.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f18108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18109b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f18110c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18112e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f18113f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f18114g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zt3.d f18115h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f18116i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AdClickActionInfo f18117j;

    public h(j jVar, String str, SnsInfo snsInfo, int i16, String str2, String str3, int i17, zt3.d dVar, Context context, AdClickActionInfo adClickActionInfo) {
        this.f18108a = jVar;
        this.f18109b = str;
        this.f18110c = snsInfo;
        this.f18111d = i16;
        this.f18112e = str2;
        this.f18113f = str3;
        this.f18114g = i17;
        this.f18115h = dVar;
        this.f18116i = context;
        this.f18117j = adClickActionInfo;
    }

    @Override // fr3.b
    public final void a(String str, int i16, int i17, Object obj) {
        String str2;
        String str3;
        r3 r3Var;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2$doClick$1");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        j jVar = this.f18108a;
        jVar.getClass();
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
        m2.j("AdFinderLiveNoticeClick2", "requestLivingNoticeState callback, errorCode is  " + i17 + ", snsId is " + str + ", livingStatus is " + obj, null);
        if (i17 == 0) {
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i0.g(str, num != null ? num.intValue() : 0);
            int i18 = this.f18111d;
            Context context = this.f18116i;
            kotlin.jvm.internal.o.f(context, "$context");
            SnsMethodCalculate.markStartTimeMs("access$doFinderJumpLogic", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
            SnsMethodCalculate.markStartTimeMs("doFinderJumpLogic", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
            String str4 = this.f18109b;
            int iC = i0.c(str4, 1);
            SnsInfo snsInfo = this.f18110c;
            String str5 = snsInfo.getAdInfo(i18).uxInfo;
            StringBuilder sb6 = new StringBuilder("finderLivingNoticeStatus is ");
            sb6.append(iC);
            sb6.append(", finderUsername is ");
            String str6 = this.f18112e;
            sb6.append(str6);
            sb6.append(", finderLiveNoticeId is ");
            sb6.append(this.f18113f);
            sb6.append(", snsIdStr is ");
            sb6.append(str4);
            sb6.append(", scene is ");
            int i19 = this.f18114g;
            sb6.append(i19);
            sb6.append(", uxInfo is ");
            sb6.append(str5);
            m2.j("AdFinderLiveNoticeClick2", sb6.toString(), null);
            zt3.d dVar = this.f18115h;
            SnsAdClick snsAdClick = dVar != null ? (SnsAdClick) dVar.a("snsAdClick", null) : null;
            if (iC == 513) {
                u0.a(snsAdClick, 41);
                x0.x0(snsAdClick);
                u4.g(context, str6, str5, str4, i19);
                SnsMethodCalculate.markEndTimeMs("doFinderJumpLogic", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
            } else {
                u0.a(snsAdClick, 43);
                ux1.o.f376758a.f(u4.l(str5, str4, i19), str6);
                AdClickActionInfo adClickActionInfo = this.f18117j;
                if (adClickActionInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("doFinderJumpLogic", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
                } else {
                    x0.x0(snsAdClick);
                    SnsMethodCalculate.markStartTimeMs("doNoticeLogic", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
                    SnsMethodCalculate.markStartTimeMs("showProgressDlg", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
                    if (context instanceof Activity) {
                        r3 r3VarP = e1.P(context, "", context.getString(R.string.gga), true, true, null);
                        SnsMethodCalculate.markEndTimeMs("showProgressDlg", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
                        r3Var = r3VarP;
                    } else {
                        SnsMethodCalculate.markEndTimeMs("showProgressDlg", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
                        r3Var = null;
                    }
                    String strV = x0.V(snsInfo);
                    String str7 = adClickActionInfo.finderUsername;
                    boolean z16 = x8.f182599a;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String str8 = adClickActionInfo.X;
                    String str9 = str8 == null ? "" : str8;
                    fr3.h.f(strV, str7, str9, new i(r3Var, jVar, strV, str7, context, i18, snsInfo, adClickActionInfo, str9));
                    SnsMethodCalculate.markEndTimeMs("doNoticeLogic", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
                    SnsMethodCalculate.markEndTimeMs("doFinderJumpLogic", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
                }
            }
            SnsMethodCalculate.markEndTimeMs("access$doFinderJumpLogic", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2");
            str2 = "onResult";
            str3 = "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2$doClick$1";
        } else {
            str2 = "onResult";
            str3 = "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveNoticeClick2$doClick$1";
        }
        SnsMethodCalculate.markEndTimeMs(str2, str3);
    }
}
