package hw3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes4.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f265485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdClickActionInfo f265486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f265487f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f265488g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f265489h;

    public k(p pVar, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, o oVar, Context context) {
        this.f265489h = pVar;
        this.f265485d = snsInfo;
        this.f265486e = adClickActionInfo;
        this.f265487f = oVar;
        this.f265488g = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AdClickActionInfo adClickActionInfo = this.f265486e;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/controller/HalfSubscribeController$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsInfo snsInfo = this.f265485d;
        if (snsInfo != null) {
            try {
                String uxinfo = snsInfo.getUxinfo();
                boolean z16 = x8.f182599a;
                String str = "";
                String str2 = uxinfo == null ? "" : uxinfo;
                String aid = snsInfo.getAid();
                if (aid != null) {
                    str = aid;
                }
                vx3.j jVar = new vx3.j(adClickActionInfo.f152833h, str2, x8.E1(str), adClickActionInfo.f152861v);
                j1.d().a(2810, this.f265487f);
                j1.d().g(jVar);
                x3.h(new j(this));
            } catch (Throwable th6) {
                m2.e("HalfSubscribeController", th6.toString(), null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/controller/HalfSubscribeController$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$3");
    }
}
