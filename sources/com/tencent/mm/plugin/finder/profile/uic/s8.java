package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117317d;

    public s8(lb lbVar) {
        this.f117317d = lbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleOriginCount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.m5 m5Var = com.tencent.mm.plugin.finder.assist.m5.f96902a;
        AppCompatActivity context = this.f117317d.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(gl.d4.COL_USERNAME, np2.c.e(context));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m5Var.d(context, "wxalite17bb73d0180cae18320aefbf49ecd90d", "pages/home/entry", string, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleOriginCount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
