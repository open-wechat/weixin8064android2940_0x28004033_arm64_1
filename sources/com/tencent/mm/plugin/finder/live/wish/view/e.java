package com.tencent.mm.plugin.finder.live.wish.view;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vj3;

/* loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f113849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vj3 f113850e;

    public e(w wVar, vj3 vj3Var) {
        this.f113849d = wVar;
        this.f113850e = vj3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$GiftWallItemConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 3);
        vj3 vj3Var = this.f113850e;
        String string = vj3Var.getString(0);
        if (string == null) {
            string = "";
        }
        jSONObject.put("gift_id", string);
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        w wVar = this.f113849d;
        wVar.l(string2);
        w.e(wVar, new d(vj3Var, wVar));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$GiftWallItemConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
