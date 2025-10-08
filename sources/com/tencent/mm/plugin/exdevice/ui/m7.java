package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import org.json.JSONObject;
import wq4.c06;

/* loaded from: classes7.dex */
public final class m7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f94026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f94027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f94028f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c06 f94029g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SportHistoryUI f94030h;

    public m7(boolean z16, int i16, JSONObject jSONObject, c06 c06Var, SportHistoryUI sportHistoryUI) {
        this.f94026d = z16;
        this.f94027e = i16;
        this.f94028f = jSONObject;
        this.f94029g = c06Var;
        this.f94030h = sportHistoryUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/SportHistoryUI$HistoryItemConvert$onBindViewHolder$2$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f94026d && this.f94027e == 1) {
            String strOptString = this.f94028f.optString("finder_username");
            ew1.c cVar = ew1.c.f224352a;
            String appName = this.f94029g.f396037e;
            kotlin.jvm.internal.o.f(appName, "appName");
            SportHistoryUI sportHistoryUI = this.f94030h;
            cVar.a(3, 2, appName, 1, 1, sportHistoryUI.f93846h);
            AppCompatActivity context = sportHistoryUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kotlin.jvm.internal.o.d(strOptString);
            Intent intent = new Intent();
            intent.putExtra("finder_username", strOptString);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.t(context, intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/SportHistoryUI$HistoryItemConvert$onBindViewHolder$2$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
