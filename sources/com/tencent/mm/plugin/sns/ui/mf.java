package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mf implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f159921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nf f159922e;

    public mf(nf nfVar, int i16) {
        this.f159922e = nfVar;
        this.f159921d = i16;
    }

    @Override // a45.e
    public void K5(String str) {
        SnsMethodCalculate.markStartTimeMs("doWhenLess", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$14$1");
        SnsMethodCalculate.markEndTimeMs("doWhenLess", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$14$1");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0199  */
    @Override // a45.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f1(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.mf.f1(java.lang.String):void");
    }

    @Override // a45.e
    public void z0(String str) {
        SnsMethodCalculate.markStartTimeMs("doWhenMore", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$14$1");
        nf nfVar = this.f159922e;
        Integer numValueOf = Integer.valueOf(com.tencent.mm.ui.tools.q3.f(SnsCommentFooter.h(nfVar.f160028e).getText().toString()));
        int i16 = this.f159921d;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentFooter", "comment send failed, count over, currentCharacterCount:%d, maxCount:%d", numValueOf, Integer.valueOf(i16));
        SnsCommentFooter snsCommentFooter = nfVar.f160028e;
        Context context = snsCommentFooter.getContext();
        String strR = is4.a.r(SnsCommentFooter.e(snsCommentFooter), R.string.j9s);
        SnsMethodCalculate.markStartTimeMs("characterCount2TextCount", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        int iCeil = (int) Math.ceil(i16 / 2.0d);
        SnsMethodCalculate.markEndTimeMs("characterCount2TextCount", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        tw4.u7.m(context, String.format(strR, Integer.valueOf(iCeil)));
        SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        gx3.u0 u0Var = snsCommentFooter.E;
        SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        u0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("hitWordLimitToast", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        u0Var.f256922h++;
        SnsMethodCalculate.markEndTimeMs("hitWordLimitToast", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        SnsMethodCalculate.markEndTimeMs("doWhenMore", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$14$1");
    }
}
