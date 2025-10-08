package ot3;

import android.os.Looper;
import bv3.b0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.List;
import rd5.t0;
import rg0.j1;
import wq4.df5;
import wq4.v2;
import wq4.w2;
import wq4.x2;

/* loaded from: classes4.dex */
public class r extends a implements u0 {

    /* renamed from: f, reason: collision with root package name */
    public iu3.h f322355f;

    public r(String str, String str2, v2[] v2VarArr) {
        M(new w2(), new x2(), "/cgi-bin/mmoc-bin/adplayinfo/ad_dynamic_update", 5012, str, str2, v2VarArr);
    }

    @Override // ot3.a
    public void K(df5 df5Var, Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
        w2 w2Var = (w2) df5Var;
        SnsMethodCalculate.markStartTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
        try {
            String str = (String) objArr[0];
            String str2 = (String) objArr[1];
            v2[] v2VarArr = (v2[]) objArr[2];
            if (w2Var != null) {
                w2Var.f413081d = str;
                w2Var.f413082e = str2;
                if (b0.g(v2VarArr)) {
                    Collections.addAll(w2Var.f413083f, v2VarArr);
                }
                w2Var.f413083f.size();
            }
        } catch (Throwable unused) {
            m2.s("SnsAd.AdDynamicUpdate", "fillRequestParam::convert to param throw wrong!!!", null);
        }
        SnsMethodCalculate.markEndTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
        SnsMethodCalculate.markEndTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
    }

    public void N(iu3.h hVar) {
        SnsMethodCalculate.markStartTimeMs("doSend", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
        j1.d().a(5012, this);
        j1.d().g(this);
        this.f322355f = hVar;
        SnsMethodCalculate.markEndTimeMs("doSend", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
    }

    public void O(int i16, String str, List list) {
        SnsMethodCalculate.markStartTimeMs("onResponseFinish", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
        iu3.h hVar = this.f322355f;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            ((t0) t0.f344539d).B(new q(this, hVar, i16, str, list));
        } else if (hVar != null) {
            hVar.a(i16, str, list);
        }
        SnsMethodCalculate.markEndTimeMs("onResponseFinish", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        x2 x2Var;
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
        j1.d().s(5012, this);
        if (i16 == 0 && i17 == 0 && (n1Var instanceof r) && (x2Var = (x2) ((r) n1Var).L()) != null) {
            O(0, x2Var.f413940d, x2Var.f413941e);
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
        } else {
            O(-1, "", null);
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate");
        }
    }
}
