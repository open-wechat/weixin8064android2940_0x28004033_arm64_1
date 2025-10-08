package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class o3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f88794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f88795e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f88796f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeakReference f88797g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f88798h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.y0 f88799i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f88800m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f88801n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f88802o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3 f88803p;

    public o3(k3 k3Var, String str, WeakReference weakReference, WeakReference weakReference2, WeakReference weakReference3, int i16, com.tencent.mm.storage.y0 y0Var, int i17, String str2, long j16) {
        this.f88803p = k3Var;
        this.f88794d = str;
        this.f88795e = weakReference;
        this.f88796f = weakReference2;
        this.f88797g = weakReference3;
        this.f88798h = i16;
        this.f88799i = y0Var;
        this.f88800m = i17;
        this.f88801n = str2;
        this.f88802o = j16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineNewMsgAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qo4.a aVar = new qo4.a();
        aVar.f338459g = false;
        aVar.f338460h = false;
        qo4.m1 m1Var = (qo4.m1) bv4.n0.c(qo4.m1.class);
        k3 k3Var = this.f88803p;
        ((xp4.o) ((xp4.p) m1Var).aa(k3Var.f88741d, this.f88794d, 268, new n3(this), aVar)).f();
        String str = this.f88794d;
        int i16 = this.f88798h;
        com.tencent.mm.storage.y0 y0Var = this.f88799i;
        com.tencent.mm.storage.d2.s(str, 4, i16, y0Var.field_msgId, this.f88800m, k3Var.f88744g, k3Var.f88743f - 1, (int) k3Var.f88745h, this.f88801n, y0Var.field_createTime, this.f88802o);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineNewMsgAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
