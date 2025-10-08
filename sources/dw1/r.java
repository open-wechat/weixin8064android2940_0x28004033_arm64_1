package dw1;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f216824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f216825e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f216826f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f216827g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f216828h;

    public r(s sVar, String str, String str2, String str3, String str4) {
        this.f216824d = sVar;
        this.f216825e = str;
        this.f216826f = str2;
        this.f216827g = str3;
        this.f216828h = str4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$6$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ew1.g gVar = ew1.g.f224358a;
        Activity context = this.f216824d.getContext();
        String liteAppId = this.f216825e;
        kotlin.jvm.internal.o.f(liteAppId, "$liteAppId");
        gVar.b(context, liteAppId, this.f216826f, this.f216827g, this.f216828h);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$6$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
