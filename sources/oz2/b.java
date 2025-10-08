package oz2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f323270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbsLabelUserDialog f323271e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f323272f;

    public b(View view, long j16, AbsLabelUserDialog absLabelUserDialog, int i16) {
        this.f323270d = view;
        this.f323271e = absLabelUserDialog;
        this.f323272f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$setThrottleOnClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/data/SnsUtilExt$Companion$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f323270d;
        view2.setClickable(false);
        view2.postDelayed(new a(view2), 1000L);
        AbsLabelUserDialog absLabelUserDialog = this.f323271e;
        k5 k5Var = ((v4) absLabelUserDialog.f134712w.get(this.f323272f)).f323457c;
        String str = k5Var != null ? k5Var.f323353a : null;
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbsLabelUserDialog", "showLabelDetailDialog: ".concat(str), null);
            e40.j jVar = (e40.j) bv4.n0.c(e40.j.class);
            Context context = absLabelUserDialog.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((d40.k) jVar).getClass();
            new i5(context, str).show();
            f40.c cVar = absLabelUserDialog.f134709t;
            if (cVar != null) {
                p64.n0 n0Var = (p64.n0) cVar;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("tag", str);
                    string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    try {
                        Result.m311constructorimpl(oh5.f0.f319900a);
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m311constructorimpl(ResultKt.createFailure(th));
                        f64.o.g(f64.o.f226133a, n0Var.f325389a, 98L, string, n0Var.f325390b, 0L, 0L, 0L, 0L, null, null, 0L, 2032, null);
                        ie0.a.h(this, "com/tencent/mm/plugin/sns/data/SnsUtilExt$Companion$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$setThrottleOnClickListener$1");
                    }
                } catch (Throwable th7) {
                    th = th7;
                    string = "";
                }
                f64.o.g(f64.o.f226133a, n0Var.f325389a, 98L, string, n0Var.f325390b, 0L, 0L, 0L, 0L, null, null, 0L, 2032, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/data/SnsUtilExt$Companion$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$setThrottleOnClickListener$1");
    }
}
