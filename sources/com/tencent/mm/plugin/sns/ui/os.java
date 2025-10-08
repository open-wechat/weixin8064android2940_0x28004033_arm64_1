package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.os.Vibrator;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;
import java.util.regex.Matcher;
import wq4.mv5;
import wq4.uu5;
import wq4.vu5;

/* loaded from: classes4.dex */
public class os implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f160152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f160153e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f160154f;

    public os(com.tencent.mm.modelbase.n1 n1Var, Context context, long j16) {
        this.f160152d = n1Var;
        this.f160153e = context;
        this.f160154f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsInfo snsInfo;
        uu5 uu5Var;
        SnsObject snsObject;
        SnsInfo snsInfoE1;
        AdSnsInfo adSnsInfoX0;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$75");
        com.tencent.mm.modelbase.n1 n1Var = this.f160152d;
        mv5 mv5Var = null;
        if (n1Var instanceof com.tencent.mm.plugin.sns.model.n2) {
            com.tencent.mm.plugin.sns.model.n2 n2Var = (com.tencent.mm.plugin.sns.model.n2) n1Var;
            n2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getSnsAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            vu5 vu5Var = n2Var.f154728g;
            uu5Var = vu5Var != null ? vu5Var.f412868f : null;
            SnsMethodCalculate.markEndTimeMs("getSnsAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            com.tencent.mm.plugin.sns.model.n2 n2Var2 = (com.tencent.mm.plugin.sns.model.n2) n1Var;
            n2Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("getSnsRspObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            snsObject = n2Var2.f154731m;
            SnsMethodCalculate.markEndTimeMs("getSnsRspObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            com.tencent.mm.plugin.sns.model.n2 n2Var3 = (com.tencent.mm.plugin.sns.model.n2) n1Var;
            n2Var3.getClass();
            SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            snsInfo = n2Var3.f154730i;
            SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        } else if (n1Var instanceof com.tencent.mm.plugin.sns.model.i2) {
            com.tencent.mm.plugin.sns.model.i2 i2Var = (com.tencent.mm.plugin.sns.model.i2) n1Var;
            i2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getSnsAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            vu5 vu5Var2 = i2Var.f154522g;
            uu5Var = vu5Var2 != null ? vu5Var2.f412868f : null;
            SnsMethodCalculate.markEndTimeMs("getSnsAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            com.tencent.mm.plugin.sns.model.i2 i2Var2 = (com.tencent.mm.plugin.sns.model.i2) n1Var;
            i2Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("getSnsObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            snsObject = i2Var2.f154525m;
            SnsMethodCalculate.markEndTimeMs("getSnsObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            com.tencent.mm.plugin.sns.model.i2 i2Var3 = (com.tencent.mm.plugin.sns.model.i2) n1Var;
            i2Var3.getClass();
            SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            if (i2Var3.f154524i == null) {
                vu5 vu5Var3 = i2Var3.f154522g;
                SnsMethodCalculate.markStartTimeMs("getSnsInfoInner", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
                try {
                    snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(vu5Var3.f412866d);
                    if (snsInfoE1 == null && (adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(vu5Var3.f412866d)) != null) {
                        snsInfoE1 = adSnsInfoX0.convertToSnsInfo();
                    }
                    SnsMethodCalculate.markEndTimeMs("getSnsInfoInner", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
                } catch (Throwable unused) {
                    SnsMethodCalculate.markEndTimeMs("getSnsInfoInner", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
                    snsInfoE1 = null;
                }
                i2Var3.f154524i = snsInfoE1;
            }
            snsInfo = i2Var3.f154524i;
            SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
        } else {
            snsInfo = null;
            uu5Var = null;
            snsObject = null;
        }
        if (uu5Var == null || snsObject == null || snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$75");
            return;
        }
        Vibrator vibrator = pw3.x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("getCommentSended", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = uu5Var.f411973n;
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("getCommentSended", "com.tencent.mm.plugin.sns.data.SnsUtil");
        } else {
            String str2 = uu5Var.f411966d;
            LinkedList<mv5> linkedList = snsObject.CommentUserList;
            if (linkedList != null) {
                int size = linkedList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    mv5 mv5Var2 = linkedList.get(size);
                    if (mv5Var2 != null && TextUtils.equals(str2, mv5Var2.f405204d) && TextUtils.equals(mv5Var2.f405208h, str)) {
                        SnsMethodCalculate.markEndTimeMs("getCommentSended", "com.tencent.mm.plugin.sns.data.SnsUtil");
                        mv5Var = mv5Var2;
                        break;
                    }
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("getCommentSended", "com.tencent.mm.plugin.sns.data.SnsUtil");
            }
        }
        if (mv5Var == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$75");
            return;
        }
        Matcher matcher = com.tencent.mm.pluginsdk.ui.span.z.f180870u.matcher(uu5Var.f411973n);
        while (matcher.find()) {
            StringBuilder sb6 = new StringBuilder();
            int i16 = mv5Var.f405210m;
            sb6.append(i16 != 0 ? i16 : mv5Var.f405215r);
            sb6.append("");
            SnsCommentFooter.E(this.f160153e, snsInfo, pw3.x0.n0(mv5Var), sb6.toString(), 3, matcher.group(), this.f160154f);
        }
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        SnsCommentFooter.A1 = es2.n.k(79);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$75");
    }
}
