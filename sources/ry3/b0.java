package ry3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uq3.q0 f350679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f350680e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f350681f;

    public b0(d0 d0Var, uq3.q0 q0Var, String str) {
        this.f350681f = d0Var;
        this.f350679d = q0Var;
        this.f350680e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f350681f;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$6");
        try {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            Context context = d0Var.f350687p;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            int iB = is4.a.b(context, 60);
            int height = d0Var.f350793f.getHeight() - d0Var.B.getHeight();
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            Context context2 = d0Var.f350687p;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            int iB2 = height + is4.a.b(context2, 8);
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            FinderLivingAnimWrapper finderLivingAnimWrapper = d0Var.Q;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            finderLivingAnimWrapper.d(this.f350679d, this.f350680e, iB, iB2);
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            FinderLivingAnimWrapper finderLivingAnimWrapper2 = d0Var.Q;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            finderLivingAnimWrapper2.setVisibility(0);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$6");
    }
}
