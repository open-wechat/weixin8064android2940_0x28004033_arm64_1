package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f161141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(v0 v0Var) {
        super(0);
        this.f161141d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$imageContainerList$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$imageContainerList$2");
        ArrayList arrayList = new ArrayList();
        v0 v0Var = this.f161141d;
        ViewGroup viewGroupK = v0Var.K();
        if (viewGroupK != null && (imageView3 = (ImageView) viewGroupK.findViewById(R.id.f39229fw)) != null) {
            arrayList.add(imageView3);
        }
        ViewGroup viewGroupK2 = v0Var.K();
        if (viewGroupK2 != null && (imageView2 = (ImageView) viewGroupK2.findViewById(R.id.f39230fx)) != null) {
            arrayList.add(imageView2);
        }
        ViewGroup viewGroupK3 = v0Var.K();
        if (viewGroupK3 != null && (imageView = (ImageView) viewGroupK3.findViewById(R.id.f39231fy)) != null) {
            arrayList.add(imageView);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$imageContainerList$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$imageContainerList$2");
        return arrayList;
    }
}
