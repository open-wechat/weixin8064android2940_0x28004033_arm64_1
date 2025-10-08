package w12;

import ah0.v;
import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;
import wq4.hm6;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class f implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f388336a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f388337b;

    public f(String str, Activity activity) {
        this.f388336a = str;
        this.f388337b = activity;
    }

    @Override // tq1.a
    public final Map b(String str) {
        hm6 hm6Var;
        hm6 hm6Var2;
        hm6 hm6Var3;
        hm6 hm6Var4;
        vr2 vr2Var;
        String viewId = this.f388336a;
        o.g(viewId, "viewId");
        Activity activity = this.f388337b;
        o.g(activity, "activity");
        z zVar = z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderActivityTabUIC finderActivityTabUIC = (FinderActivityTabUIC) zVar.a((AppCompatActivity) activity).a(FinderActivityTabUIC.class);
        String string = null;
        sw0 sw0Var = (finderActivityTabUIC == null || (vr2Var = (vr2) finderActivityTabUIC.f11280w) == null) ? null : (sw0) vr2Var.getCustom(16);
        long longExtra = activity.getIntent().getLongExtra("key_activity_id", 0L);
        if (sw0Var != null) {
            longExtra = sw0Var.getLong(0);
        }
        String strT = v.t(longExtra);
        StringBuilder sb6 = new StringBuilder("[getReportMap] viewId:");
        sb6.append(viewId);
        sb6.append(" activityId:");
        sb6.append(strT);
        sb6.append(" templateType:");
        sb6.append((sw0Var == null || (hm6Var4 = (hm6) sw0Var.getCustom(26)) == null) ? null : Integer.valueOf(hm6Var4.getInteger(1)));
        sb6.append(" templateId:");
        sb6.append((sw0Var == null || (hm6Var3 = (hm6) sw0Var.getCustom(26)) == null) ? null : hm6Var3.getString(2));
        m2.j("FinderActivityReporter", sb6.toString(), null);
        l[] lVarArr = new l[3];
        lVarArr[0] = new l("page_activityid", strT);
        lVarArr[1] = new l("template_type", (sw0Var == null || (hm6Var2 = (hm6) sw0Var.getCustom(26)) == null) ? null : Integer.valueOf(hm6Var2.getInteger(1)));
        if (sw0Var != null && (hm6Var = (hm6) sw0Var.getCustom(26)) != null) {
            string = hm6Var.getString(2);
        }
        lVarArr[2] = new l("templateid", string);
        return c1.j(lVarArr);
    }
}
