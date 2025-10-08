package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class v4 extends z2 implements Serializable {
    public final nx3.o0 B;

    public v4(Context context, nx3.o0 o0Var, ViewGroup viewGroup) {
        super(context, o0Var, viewGroup);
        this.B = o0Var;
        vx3.h hVar = this.f155650t;
        String str = o0Var.f315201s1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        hVar.b("emotionProductId", str == null ? "" : str);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageEmojiBtnComp");
        try {
            String strN = s().n();
            if (TextUtils.isEmpty(strN)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageEmojiBtnComp", "doBtnClick, updatedUxInfo==null, src=" + s().l() + ", originSource=" + s().g(), null);
                strN = s().o();
            }
            e0(this.f155306d, this.B.f315201s1, strN);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageEmojiBtnComp", "doBtnClick, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageEmojiBtnComp");
    }

    public void e0(Context context, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("jumpEmojiDetail", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageEmojiBtnComp");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageEmojiBtnComp", "jumpEmojiDetail, productID=" + str + ", uxinfo=" + str2, null);
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("jumpEmojiDetail", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageEmojiBtnComp");
            return;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        vj.c0 c0Var = new vj.c0(str);
        c0Var.f383223f = 22;
        c0Var.f383170a = 33;
        if (str2 == null) {
            str2 = "";
        }
        c0Var.f383231n = str2;
        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageEmojiBtnComp", "emoticon liteapp service not found", null);
            SnsMethodCalculate.markEndTimeMs("jumpEmojiDetail", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageEmojiBtnComp");
        } else {
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(context, c0Var);
            SnsMethodCalculate.markEndTimeMs("jumpEmojiDetail", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageEmojiBtnComp");
        }
    }
}
