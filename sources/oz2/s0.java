package oz2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f323430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f323431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f323432f;

    public s0(View view, long j16, u0 u0Var, com.tencent.mm.storage.d3 d3Var) {
        this.f323430d = view;
        this.f323431e = u0Var;
        this.f323432f = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        String string;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$setThrottleOnClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/data/SnsUtilExt$Companion$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f323430d;
        view2.setClickable(false);
        view2.postDelayed(new r0(view2), 1000L);
        u0 u0Var = this.f323431e;
        f40.c cVar = u0Var.f323445e;
        com.tencent.mm.storage.d3 d3Var = this.f323432f;
        if (cVar != null) {
            String strH1 = d3Var.h1();
            p64.n0 n0Var = (p64.n0) cVar;
            String str2 = "";
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject jSONObject = new JSONObject();
                if (strH1 == null) {
                    strH1 = "";
                }
                jSONObject.put("touser", strH1);
                string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                Result.m311constructorimpl(oh5.f0.f319900a);
                str = string;
            } catch (Throwable th7) {
                th = th7;
                str2 = string;
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th));
                str = str2;
                f64.o.g(f64.o.f226133a, n0Var.f325389a, 99L, str, n0Var.f325390b, 0L, 0L, 0L, 0L, null, null, 0L, 2032, null);
                String strH12 = d3Var.h1();
                kotlin.jvm.internal.o.f(strH12, "getUsername(...)");
                Intent intent = new Intent();
                intent.putExtra("Contact_User", strH12);
                intent.putExtra("Contact_Scene", 0);
                intent.putExtra("CONTACT_INFO_UI_SOURCE", 0);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, u0Var.f323444d);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/data/SnsUtilExt$Companion$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$setThrottleOnClickListener$1");
            }
            f64.o.g(f64.o.f226133a, n0Var.f325389a, 99L, str, n0Var.f325390b, 0L, 0L, 0L, 0L, null, null, 0L, 2032, null);
        }
        String strH122 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH122, "getUsername(...)");
        Intent intent2 = new Intent();
        intent2.putExtra("Contact_User", strH122);
        intent2.putExtra("Contact_Scene", 0);
        intent2.putExtra("CONTACT_INFO_UI_SOURCE", 0);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent2, u0Var.f323444d);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/data/SnsUtilExt$Companion$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$setThrottleOnClickListener$1");
    }
}
