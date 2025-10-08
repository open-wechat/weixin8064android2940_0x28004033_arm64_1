package com.tencent.mm.plugin.sns.ui;

import android.content.pm.PackageManager;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class bm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f158232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f158233e;

    public bm(SnsOnlineVideoActivity snsOnlineVideoActivity, String str) {
        this.f158233e = snsOnlineVideoActivity;
        this.f158232d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$8");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsOnlineVideoActivity$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kk3.c cVar = kk3.c.f290903a;
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f158233e;
        boolean zB = cVar.b(snsOnlineVideoActivity.getContext(), "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF");
        int i16 = zB ? R.string.f46385ub : R.string.f46384ua;
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        int i17 = SnsOnlineVideoActivity.f157536t1;
        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        String str = snsOnlineVideoActivity.T;
        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        l0Var.g(str, 2);
        tw4.e1.j(snsOnlineVideoActivity.getContext(), i16, R.string.f46545yv, R.string.f46478x1, R.string.f46319sg, new zl(this, zB), new am(this));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsOnlineVideoActivity$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$8");
    }
}
