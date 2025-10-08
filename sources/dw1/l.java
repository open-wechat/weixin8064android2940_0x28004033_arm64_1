package dw1;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import b32.a1;
import bv4.n0;
import java.util.ArrayList;
import org.json.JSONObject;
import pp2.f5;
import wq4.c06;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f216812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f216813e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f216814f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f216815g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c06 f216816h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f216817i;

    public l(boolean z16, int i16, JSONObject jSONObject, s sVar, c06 c06Var, String str) {
        this.f216812d = z16;
        this.f216813e = i16;
        this.f216814f = jSONObject;
        this.f216815g = sVar;
        this.f216816h = c06Var;
        this.f216817i = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f216812d && this.f216813e == 1) {
            String strOptString = this.f216814f.optString("finder_username");
            Activity context = this.f216815g.getContext();
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.g(context, "context");
            Intent intent = new Intent();
            intent.putExtra("finder_username", strOptString);
            ((f5) n0.c(f5.class)).getClass();
            a1.f11528a.t(context, intent);
            ew1.c cVar = ew1.c.f224352a;
            String appName = this.f216816h.f396037e;
            kotlin.jvm.internal.o.f(appName, "appName");
            cVar.a(2, 2, appName, 1, 1, this.f216817i);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
