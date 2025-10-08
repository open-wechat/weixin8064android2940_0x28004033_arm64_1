package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.Map;

/* loaded from: classes4.dex */
public final class t2 extends o7 {
    public tv0.h K;
    public String L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.L = "";
    }

    @Override // com.tencent.mm.plugin.sns.ui.o7, com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.crj, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.n8c);
        tv0.h hVar = this.K;
        if (hVar != null && hVar.b() != null) {
            int[] iArrC = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.c(mMActivity);
            Object obj = tv0.y.j(iArrC[0], iArrC[1], mMActivity, false).first;
            Integer num = (Integer) obj;
            int iFloatValue = (int) ((((Number) obj).floatValue() * 3.5f) / 3.0f);
            kotlin.jvm.internal.o.d(num);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(num.intValue(), iFloatValue));
            viewInflate.requestLayout();
            kotlin.jvm.internal.o.d(imageView);
            new r2(imageView, this.L).d("");
            imageView.setOnClickListener(new s2(this));
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o7, com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        Map mapC;
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        String stringExtra = mMActivity.getIntent().getStringExtra("sns_kemdia_path");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.L = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_live_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2) && (mapC = com.tencent.mm.sdk.platformtools.da.c(stringExtra2, "finderLive", null)) != null) {
            tv0.h hVar = new tv0.h();
            hVar.d("", mapC);
            this.K = hVar;
        }
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.o7, com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o7
    public void t(com.tencent.mm.plugin.sns.model.h8 h8Var) {
        SnsMethodCalculate.markStartTimeMs("onPrepareCommitPack", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
        tv0.h hVar = this.K;
        if (hVar != null && h8Var != null) {
            h8Var.L(hVar);
        }
        super.t(h8Var);
        SnsMethodCalculate.markEndTimeMs("onPrepareCommitPack", "com.tencent.mm.plugin.sns.ui.FinderPicWidget");
    }
}
