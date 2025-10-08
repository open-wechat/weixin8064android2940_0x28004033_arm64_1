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
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f216850d;

    /* renamed from: e */
    public final /* synthetic */ int f216851e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f216852f;

    /* renamed from: g */
    public final /* synthetic */ a0 f216853g;

    /* renamed from: h */
    public final /* synthetic */ c06 f216854h;

    /* renamed from: i */
    public final /* synthetic */ vv1.d f216855i;

    public z(boolean z16, int i16, JSONObject jSONObject, a0 a0Var, c06 c06Var, vv1.d dVar) {
        this.f216850d = z16;
        this.f216851e = i16;
        this.f216852f = jSONObject;
        this.f216853g = a0Var;
        this.f216854h = c06Var;
        this.f216855i = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportRankUIC$handleRankRecordView$1$2$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f216850d && this.f216851e == 1) {
            String strOptString = this.f216852f.optString("finder_username");
            Activity context = this.f216853g.getContext();
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.g(context, "context");
            Intent intent = new Intent();
            intent.putExtra("finder_username", strOptString);
            ((f5) n0.c(f5.class)).getClass();
            a1.f11528a.t(context, intent);
            ew1.c cVar = ew1.c.f224352a;
            String appName = this.f216854h.f396037e;
            kotlin.jvm.internal.o.f(appName, "appName");
            String field_username = this.f216855i.field_username;
            kotlin.jvm.internal.o.f(field_username, "field_username");
            cVar.a(1, 2, appName, 1, 1, field_username);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportRankUIC$handleRankRecordView$1$2$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
