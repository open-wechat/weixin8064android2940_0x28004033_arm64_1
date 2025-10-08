package com.tencent.mm.plugin.finder.profile;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import org.json.JSONException;
import wq4.fx4;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f116475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f116476e;

    public m(w wVar, h0 h0Var) {
        this.f116475d = wVar;
        this.f116476e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/FinderProfilePoiHandler$handleProfilePoi$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f116475d;
        Activity activity = wVar.f117582a;
        fx4 fx4Var = ((zw5) this.f116476e.f292782d).f416444d;
        wVar.j(activity, fx4Var != null ? fx4Var.f399475d : null);
        CharSequence text = wVar.g().getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        wVar.k(1, string, wVar.f117591j);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/FinderProfilePoiHandler$handleProfilePoi$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
