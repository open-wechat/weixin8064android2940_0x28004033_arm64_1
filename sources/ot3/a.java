package ot3;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.df5;
import wq4.yf5;

/* loaded from: classes4.dex */
public abstract class a extends n1 implements l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.o f322328d;

    /* renamed from: e */
    public u0 f322329e;

    public abstract void K(df5 df5Var, Object... objArr);

    public yf5 L() {
        SnsMethodCalculate.markStartTimeMs("getResponse", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
        v0 reqResp = getReqResp();
        if (reqResp instanceof com.tencent.mm.modelbase.o) {
            try {
                yf5 yf5Var = (yf5) ((com.tencent.mm.modelbase.o) reqResp).f66621b.f66604a;
                SnsMethodCalculate.markEndTimeMs("getResponse", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
                return yf5Var;
            } catch (Throwable unused) {
                m2.s("SnsAd.AbsNetScene", "the response result is not the required!!!!", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getResponse", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
        return null;
    }

    public final n1 M(df5 df5Var, yf5 yf5Var, String str, int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("initialize", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
        if (df5Var == null || yf5Var == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("initialize", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
            return null;
        }
        try {
            K(df5Var, objArr);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = df5Var;
            lVar.f66575b = yf5Var;
            lVar.f66576c = str;
            lVar.f66577d = i16;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            this.f322328d = oVarA;
            if (df5Var == oVarA.f66620a.f66594a) {
                m2.j("SnsAd.AbsNetScene", "the request is same as mRequestAndResponse.getRequestProtoBuf()", null);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("initialize", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
        return this;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
        try {
            this.f322329e = u0Var;
            int iDispatch = dispatch(sVar, this.f322328d, this);
            SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
            return iDispatch;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
            return 99999999;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
        com.tencent.mm.modelbase.o oVar = this.f322328d;
        if (oVar != null) {
            int i16 = oVar.f66623d;
            SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
            return i16;
        }
        m2.s("SnsAd.AbsNetScene", "the scene is not initialized, please call initialize method", null);
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
        return 0;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
        try {
            SnsMethodCalculate.markStartTimeMs("beforeSceneEnd", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
            SnsMethodCalculate.markEndTimeMs("beforeSceneEnd", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
            u0 u0Var = this.f322329e;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.netscene.AbsSnsAdNetScene");
    }
}
