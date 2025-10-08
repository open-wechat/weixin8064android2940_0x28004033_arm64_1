package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g8 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lb f116812a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f116813b;

    public g8(lb lbVar, JSONObject jSONObject) {
        this.f116812a = lbVar;
        this.f116813b = jSONObject;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            fk2.p5 p5Var = fk2.p5.f230556a;
            Activity context = this.f116812a.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "get_red_cover_panel", 0, this.f116813b, false, 16, null);
        }
    }
}
