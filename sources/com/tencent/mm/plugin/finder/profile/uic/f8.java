package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f116756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lb f116757e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f116758f;

    public f8(String str, lb lbVar, JSONObject jSONObject) {
        this.f116756d = str;
        this.f116757e = lbVar;
        this.f116758f = jSONObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleLuckMoneyCoverLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        String strD = y42.t2.f429717a.d(this.f116756d, "commentScene=32");
        intent.putExtra("rawUrl", strD);
        lb lbVar = this.f116757e;
        oq4.l.j(lbVar.getActivity(), "webview", ".ui.tools.WebViewUI", intent, null);
        fk2.p5 p5Var = fk2.p5.f230556a;
        Activity context = lbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "get_red_cover_panel", 1, this.f116758f, false, 16, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "[handleLuckMoneyCoverLayout] jump url:".concat(strD), null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleLuckMoneyCoverLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
