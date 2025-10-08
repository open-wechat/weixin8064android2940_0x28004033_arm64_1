package cr3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;
import wq4.wv;
import wq4.xv;

/* loaded from: classes4.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f205572d;

    /* renamed from: e */
    public final /* synthetic */ a f205573e;

    /* renamed from: f */
    public final /* synthetic */ SnsInfo f205574f;

    /* renamed from: g */
    public final /* synthetic */ k f205575g;

    /* renamed from: h */
    public final /* synthetic */ View f205576h;

    /* renamed from: i */
    public final /* synthetic */ View f205577i;

    /* renamed from: m */
    public final /* synthetic */ int f205578m;

    /* renamed from: n */
    public final /* synthetic */ int f205579n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, SnsInfo snsInfo, k kVar, View view, View view2, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f205573e = aVar;
        this.f205574f = snsInfo;
        this.f205575g = kVar;
        this.f205576h = view;
        this.f205577i = view2;
        this.f205578m = i16;
        this.f205579n = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
        f fVar = new f(this.f205573e, this.f205574f, this.f205575g, this.f205576h, this.f205577i, this.f205578m, this.f205579n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
        Object objInvokeSuspend = ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        boolean zC;
        String str;
        ComplianceManagementView complianceManagementViewC;
        ComplianceManagementView complianceManagementViewC2;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205572d;
        a adCheckDownloadAppInfo = this.f205573e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("doRequestDownloadInfo, packageName is ");
            sb6.append(adCheckDownloadAppInfo.l());
            sb6.append(", channelId is ");
            SnsMethodCalculate.markStartTimeMs("getChannelId", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
            SnsMethodCalculate.markEndTimeMs("getChannelId", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
            String str2 = adCheckDownloadAppInfo.f205541c;
            sb6.append(str2);
            sb6.append(", useGameDownloadWidget is ");
            sb6.append(adCheckDownloadAppInfo.p());
            sb6.append(", openSdkAppIdAndroid is ");
            sb6.append(adCheckDownloadAppInfo.k());
            m2.j("AdDownloadHelper", sb6.toString(), null);
            wv wvVar = new wv();
            wvVar.f413764h = adCheckDownloadAppInfo.k();
            wvVar.f413760d = adCheckDownloadAppInfo.l();
            SnsMethodCalculate.markStartTimeMs("getChannelId", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
            SnsMethodCalculate.markEndTimeMs("getChannelId", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
            wvVar.f413761e = str2;
            wvVar.f413763g = kotlin.jvm.internal.o.b(adCheckDownloadAppInfo.p(), Boolean.TRUE) ? 1 : 0;
            wvVar.f413762f = com.tencent.mm.sdk.platformtools.a0.c();
            e eVar = new e(wvVar, 1210, "/cgi-bin/mmoc-bin/adplayinfo/channelpkginfo", null);
            this.f205572d = 1;
            objC = y3.c(20000L, eVar, this);
            if (objC == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        ot3.b bVar = (ot3.b) objC;
        String strV = pw3.x0.V(this.f205574f);
        k kVar = this.f205575g;
        View viewD = kVar.d();
        Object tag = viewD != null ? viewD.getTag(R.id.nug) : null;
        m2.j("AdDownloadHelper", "do request download result, snsId is " + strV + ", tagSnsId is " + tag, null);
        if ((bVar != null && bVar.a() == 0) && bVar.b() == 0 && bVar.c() != null) {
            kotlin.jvm.internal.o.f(adCheckDownloadAppInfo, "$adCheckDownloadAppInfo");
            xv xvVar = (xv) bVar.c();
            SnsMethodCalculate.markStartTimeMs("access$updateCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            SnsMethodCalculate.markStartTimeMs("updateCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            if (x8.K0(strV)) {
                SnsMethodCalculate.markEndTimeMs("updateCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                zC = false;
            } else {
                b bVar2 = k.f205599h;
                bVar2.f(adCheckDownloadAppInfo, xvVar);
                m2.j("AdDownloadHelper", "updateCheckDownloadAppInfo, useGameDownloadWidget is " + adCheckDownloadAppInfo.p() + ", appName is " + adCheckDownloadAppInfo.d() + ", appIcon is " + adCheckDownloadAppInfo.c() + ", md5 is " + adCheckDownloadAppInfo.j() + ", downloadUrl is " + adCheckDownloadAppInfo.i() + ", appVersion is " + adCheckDownloadAppInfo.e() + ", developer is " + adCheckDownloadAppInfo.h() + ", appDescUrl is " + adCheckDownloadAppInfo.b() + ", authorityUrl is " + adCheckDownloadAppInfo.g() + ", agreementUrl is " + adCheckDownloadAppInfo.a() + ", recordNumber is " + adCheckDownloadAppInfo.m() + ", suitableAge is " + adCheckDownloadAppInfo.o() + ", authorName is " + adCheckDownloadAppInfo.f(), null);
                mt3.c cVarH = mt3.i.f306687d.h();
                kotlin.jvm.internal.o.d(strV);
                cVarH.b(strV, adCheckDownloadAppInfo);
                zC = bVar2.c(adCheckDownloadAppInfo);
                SnsMethodCalculate.markEndTimeMs("updateCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            }
            SnsMethodCalculate.markEndTimeMs("access$updateCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        } else {
            zC = false;
        }
        if (tag instanceof String) {
            if (!x8.N0(strV, tag) && ((String) tag).equals(strV)) {
                boolean z16 = bVar != null && bVar.a() == 0;
                View view = this.f205576h;
                if (!z16 || bVar.b() != 0 || bVar.c() == null) {
                    if (view != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper$doRequestDownloadInfo$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper$doRequestDownloadInfo$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (kVar.c() != null && (complianceManagementViewC = kVar.c()) != null) {
                        complianceManagementViewC.setVisibility(8);
                    }
                    StringBuilder sb7 = new StringBuilder("do request download result not ok ! ");
                    sb7.append(bVar != null ? new Integer(bVar.a()) : null);
                    sb7.append(", ");
                    sb7.append(bVar != null ? new Integer(bVar.b()) : null);
                    sb7.append(", ");
                    if (bVar != null) {
                        SnsMethodCalculate.markStartTimeMs("getErrMsg", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
                        SnsMethodCalculate.markEndTimeMs("getErrMsg", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
                        str = bVar.f322332c;
                    } else {
                        str = null;
                    }
                    sb7.append(str);
                    m2.e("AdDownloadHelper", sb7.toString(), null);
                } else if (zC) {
                    k.a(this.f205575g, this.f205576h, this.f205577i, this.f205573e, this.f205578m, this.f205579n);
                } else {
                    if (view != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper$doRequestDownloadInfo$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper$doRequestDownloadInfo$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (kVar.c() != null && (complianceManagementViewC2 = kVar.c()) != null) {
                        complianceManagementViewC2.setVisibility(8);
                    }
                }
            }
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1");
        return f0Var;
    }
}
