package fr3;

import android.content.Context;
import android.text.TextUtils;
import b32.a1;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nr3.u4;
import pp2.f5;
import pw3.x0;

/* loaded from: classes4.dex */
public abstract class i {
    public static boolean a(Context context, String str, String str2, SnsInfo snsInfo, int i16) {
        a1 a1Var;
        String str3;
        SnsMethodCalculate.markStartTimeMs("enterTopicProfileUI", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
        SnsMethodCalculate.markStartTimeMs("enterTopicProfileUI", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
        boolean z16 = false;
        if (context != null) {
            try {
            } catch (Throwable unused) {
                m2.e("SnsAd.FinderTopicRequest", "the enterTopicProfileUI has something wrong!!!", null);
            }
            if (TextUtils.isEmpty(str)) {
                m2.s("SnsAd.FinderTopicRequest", "the encryptedTopicId or topicName is empty or context is null", null);
                SnsMethodCalculate.markEndTimeMs("enterTopicProfileUI", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
            } else {
                SnsMethodCalculate.markStartTimeMs("getFinderUtilApi", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
                if (((f5) n0.c(f5.class)) != null) {
                    a1Var = a1.f11528a;
                    SnsMethodCalculate.markEndTimeMs("getFinderUtilApi", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
                } else {
                    SnsMethodCalculate.markEndTimeMs("getFinderUtilApi", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
                    a1Var = null;
                }
                if (a1Var != null) {
                    SnsMethodCalculate.markStartTimeMs("makeSnsAdExtraString", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
                    if (snsInfo != null) {
                        String strL = u4.l(snsInfo.getUxinfo(), x0.V(snsInfo), 3);
                        SnsMethodCalculate.markEndTimeMs("makeSnsAdExtraString", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
                        str3 = strL;
                    } else {
                        SnsMethodCalculate.markEndTimeMs("makeSnsAdExtraString", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
                        str3 = "";
                    }
                    m mVarC = n0.c(j0.class);
                    o.f(mVarC, "getService(...)");
                    ((j0) mVarC).ga(context, str, str2, str3, i16, "", "", "", 0, null);
                    SnsMethodCalculate.markEndTimeMs("enterTopicProfileUI", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
                    z16 = true;
                } else {
                    m2.s("SnsAd.FinderTopicRequest", "the IFinderUtilApi object is null!!", null);
                    SnsMethodCalculate.markEndTimeMs("enterTopicProfileUI", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
                }
            }
        } else {
            m2.s("SnsAd.FinderTopicRequest", "the encryptedTopicId or topicName is empty or context is null", null);
            SnsMethodCalculate.markEndTimeMs("enterTopicProfileUI", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
        }
        SnsMethodCalculate.markEndTimeMs("enterTopicProfileUI", "com.tencent.mm.plugin.sns.ad.finder.FinderTopicRequest");
        return z16;
    }
}
