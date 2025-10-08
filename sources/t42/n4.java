package t42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class n4 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ String f361114a;

    /* renamed from: b */
    public final /* synthetic */ View f361115b;

    public n4(String str, View view) {
        this.f361114a = str;
        this.f361115b = view;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(y00.w0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0 w0Var = (y00.w0) mVarC;
            yc2.n4 n4Var = yc2.n4.f434172e;
            String str = this.f361114a;
            Context context = this.f361115b.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            String strValueOf = String.valueOf(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("notice_type", 2);
            y00.w0.f4(w0Var, n4Var, str, 0L, 0, strValueOf, null, null, null, null, null, null, null, jSONObject.toString(), 0L, 0, null, 61408, null);
        }
    }
}
