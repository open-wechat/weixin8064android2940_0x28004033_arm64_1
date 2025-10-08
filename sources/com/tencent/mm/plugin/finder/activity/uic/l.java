package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f96415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderContact f96416e;

    public l(o oVar, FinderContact finderContact) {
        this.f96415d = oVar;
        this.f96416e = finderContact;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$showBottomSheet$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f96415d;
        Activity context = oVar.getContext();
        String username = this.f96416e.getUsername();
        if (username == null) {
            username = "";
        }
        String str = username;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(oa.b.SOURCE, 2);
        String string = jSONObject.toString();
        vr2 vr2Var = (vr2) oVar.f11289d;
        sw0 sw0Var = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
        o oVar2 = this.f96415d;
        kotlin.jvm.internal.o.d(string);
        oVar2.M3(context, sw0Var, str, string, "link_editnote_avatar_profile", 1, 2, 131);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$showBottomSheet$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
