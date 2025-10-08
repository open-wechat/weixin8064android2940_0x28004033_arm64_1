package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes.dex */
public final class s4 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f97060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97061b;

    public s4(Context context, BaseFinderFeed baseFinderFeed) {
        this.f97060a = context;
        this.f97061b = baseFinderFeed;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            fk2.p5 p5Var = fk2.p5.f230556a;
            Context context = this.f97060a;
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedid", ah0.v.t(this.f97061b.getItemId()));
            fk2.p5.e(p5Var, al2VarJ3, "speedplay", 0, jSONObject, false, 16, null);
        }
    }
}
