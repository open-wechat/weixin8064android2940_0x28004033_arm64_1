package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public final class n2 extends o2 {

    /* renamed from: s, reason: collision with root package name */
    public final int f159997s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f159997s = 43;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o2
    public int o() {
        SnsMethodCalculate.markStartTimeMs("getSnsType", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        SnsMethodCalculate.markEndTimeMs("getSnsType", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        return this.f159997s;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o2
    public void p(MMActivity context, com.tencent.mm.plugin.sns.model.h8 packHelper) {
        SnsMethodCalculate.markStartTimeMs("onPrepareCommitPack", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(packHelper, "packHelper");
        Intent intent = context.getIntent();
        kotlin.jvm.internal.o.d(intent);
        j2 j2Var = new j2(packHelper);
        SnsMethodCalculate.markStartTimeMs("safeGet", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        q(intent, "Ksnsupload_title", new m2(j2Var));
        SnsMethodCalculate.markEndTimeMs("safeGet", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        k2 k2Var = new k2(packHelper);
        SnsMethodCalculate.markStartTimeMs("safeGet", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        q(intent, "Ksnsupload_link", new m2(k2Var));
        SnsMethodCalculate.markEndTimeMs("safeGet", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        q(intent, "Ksnsupload_imgurl", new l2(packHelper));
        super.p(context, packHelper);
        SnsMethodCalculate.markEndTimeMs("onPrepareCommitPack", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
    }

    public final String q(Intent intent, String str, di5.l lVar) {
        SnsMethodCalculate.markStartTimeMs("safeGet", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        String stringExtra = intent.getStringExtra(str);
        String str2 = null;
        if (stringExtra != null) {
            if (!(!wk5.n0.K(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                lVar.invoke(stringExtra);
                str2 = stringExtra;
            }
        }
        SnsMethodCalculate.markEndTimeMs("safeGet", "com.tencent.mm.plugin.sns.ui.Festival2021Widget");
        return str2;
    }
}
