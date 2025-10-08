package uv3;

import android.widget.TextView;
import bv3.m;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import pw3.x0;
import rq3.o;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f376272a = new a(null);

    public static final void a(TextView textView, String str, int i16, int i17, int i18, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("appendImageSpanToTextViewEndPosition", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic");
        SnsMethodCalculate.markStartTimeMs("appendImageSpanToTextViewEndPosition", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("appendImageSpanToTextViewEndPosition", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        } else {
            m2.j("AdHandleImageSpanLogic", "appendImageSpanToTextViewEndPosition, imgUrl is " + str + ", isRefresh is " + z16, null);
            if (str == null || str.length() == 0) {
                SnsMethodCalculate.markEndTimeMs("appendImageSpanToTextViewEndPosition", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
            } else {
                textView.setTag(R.id.n5q, str);
                m.g(str, new b(textView, str, i16, i17, i18, z16));
                SnsMethodCalculate.markEndTimeMs("appendImageSpanToTextViewEndPosition", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
            }
        }
        SnsMethodCalculate.markEndTimeMs("appendImageSpanToTextViewEndPosition", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic");
    }

    public static final String b(SnsInfo snsInfo) {
        String strC;
        ADXml adXml;
        e eVar;
        ADXml adXml2;
        e eVar2;
        ADXml adXml3;
        e eVar3;
        ADXml adXml4;
        e eVar4;
        SnsMethodCalculate.markStartTimeMs("getImgUrlFromReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic");
        a aVar = f376272a;
        SnsMethodCalculate.markStartTimeMs("getImgUrlFromReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        SnsMethodCalculate.markStartTimeMs("getReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        String str = null;
        strC = "";
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        } else {
            String strT0 = x0.t0(snsInfo.field_snsId);
            String strA = aVar.a(strT0 != null ? strT0 : "");
            m2.j("AdHandleImageSpanLogic", "getReadState, snsId is " + strT0 + ", key is " + strA, null);
            strC = o.c(strA);
            SnsMethodCalculate.markEndTimeMs("getReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        }
        if (kotlin.jvm.internal.o.b(strC, "1")) {
            if (oj.C()) {
                if (snsInfo != null && (adXml4 = snsInfo.getAdXml()) != null && (eVar4 = adXml4.adHeadStateInfo) != null) {
                    SnsMethodCalculate.markStartTimeMs("getReadStateDarkImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
                    str = (String) ((n0) eVar4.f376278d).a(eVar4, e.f376274f[3]);
                    SnsMethodCalculate.markEndTimeMs("getReadStateDarkImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
                }
            } else if (snsInfo != null && (adXml3 = snsInfo.getAdXml()) != null && (eVar3 = adXml3.adHeadStateInfo) != null) {
                SnsMethodCalculate.markStartTimeMs("getReadStateImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
                str = (String) ((n0) eVar3.f376277c).a(eVar3, e.f376274f[2]);
                SnsMethodCalculate.markEndTimeMs("getReadStateImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            }
        } else if (oj.C()) {
            if (snsInfo != null && (adXml2 = snsInfo.getAdXml()) != null && (eVar2 = adXml2.adHeadStateInfo) != null) {
                SnsMethodCalculate.markStartTimeMs("getUnreadStateDarkImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
                str = (String) ((n0) eVar2.f376276b).a(eVar2, e.f376274f[1]);
                SnsMethodCalculate.markEndTimeMs("getUnreadStateDarkImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            }
        } else if (snsInfo != null && (adXml = snsInfo.getAdXml()) != null && (eVar = adXml.adHeadStateInfo) != null) {
            SnsMethodCalculate.markStartTimeMs("getUnreadStateImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            str = (String) ((n0) eVar.f376275a).a(eVar, e.f376274f[0]);
            SnsMethodCalculate.markEndTimeMs("getUnreadStateImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
        }
        SnsMethodCalculate.markEndTimeMs("getImgUrlFromReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        SnsMethodCalculate.markEndTimeMs("getImgUrlFromReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic");
        return str;
    }

    public static final void c(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("setReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic");
        a aVar = f376272a;
        SnsMethodCalculate.markStartTimeMs("setReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        if (snsInfo != null && snsInfo.isAd() && snsInfo.isValidAdHeadStateInfo()) {
            String strT0 = x0.t0(snsInfo.field_snsId);
            String strA = aVar.a(strT0 == null ? "" : strT0);
            m2.j("AdHandleImageSpanLogic", "setReadState, snsId is " + strT0 + ", key is " + strA, null);
            o.g(strA, "1");
            SnsMethodCalculate.markEndTimeMs("setReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        } else {
            SnsMethodCalculate.markEndTimeMs("setReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("setReadState", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic");
    }
}
