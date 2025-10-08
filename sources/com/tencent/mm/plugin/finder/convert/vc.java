package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class vc extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f99077a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99078b;

    public vc(String str, c75.s0 s0Var) {
        this.f99077a = str;
        this.f99078b = s0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            StringBuilder sb6 = new StringBuilder("reportOriginExpose exposed ");
            String str = this.f99077a;
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
            fk2.p5 p5Var = fk2.p5.f230556a;
            Context context = this.f99078b.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedid", str);
            p5Var.d(al2VarJ3, "link_original_author_profile", false, jSONObject);
        }
    }
}
