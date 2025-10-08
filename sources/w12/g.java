package w12;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityParticipateUIC;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import d05.z;
import fk2.x1;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import oh5.n;
import org.json.JSONObject;
import ph5.c1;
import pp2.k9;
import wq4.al2;
import wq4.hm6;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a */
    public static final g f388338a = new g();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(w12.g r18, android.content.Context r19, java.lang.String r20, int r21, int r22, int r23, wq4.sw0 r24, com.tencent.mm.plugin.finder.activity.uic.y1 r25, int r26, java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w12.g.c(w12.g, android.content.Context, java.lang.String, int, int, int, wq4.sw0, com.tencent.mm.plugin.finder.activity.uic.y1, int, java.lang.Object):void");
    }

    public static void d(g gVar, Activity activity, View view, String viewId, int i16, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            i16 = 8;
        }
        gVar.getClass();
        o.g(activity, "activity");
        o.g(view, "view");
        o.g(viewId, "viewId");
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Map mapB = x1.f230685a.b(((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3(), null);
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.pe(view, viewId);
        kq1.a aVar2 = (kq1.a) aVar.ae(view, i16, 25496);
        aVar2.Xd(view, mapB);
        aVar2.da(view, new f(viewId, activity));
    }

    public final void a(Context context, Intent intent, long j16, int i16) {
        o.g(context, "context");
        o.g(intent, "intent");
        try {
            String str = np2.c.e(context) + '-' + j16;
            String stringExtra = intent.getStringExtra("key_udf_kv");
            JSONObject jSONObject = stringExtra != null ? new JSONObject(stringExtra) : new JSONObject();
            jSONObject.put("vst_id", str);
            jSONObject.put("activity_entry_type", i16);
            intent.putExtra("key_udf_kv", jSONObject.toString());
            intent.putExtra("start_time", j16);
            intent.putExtra("vst_id", str);
            intent.putExtra("activity_entry_type", i16);
        } catch (lf0.f unused) {
        }
    }

    public final Map b(Activity activity) {
        hm6 hm6Var;
        hm6 hm6Var2;
        hm6 hm6Var3;
        hm6 hm6Var4;
        vr2 vr2Var;
        o.g(activity, "activity");
        u uVar = u.f207372a;
        al2 al2VarJ3 = ((jz) ((k9) uVar.b(activity).c(k9.class))).J3();
        int intExtra = activity.getIntent().getIntExtra("key_ref_comment_scene", 0);
        FinderActivityTabUIC finderActivityTabUIC = (FinderActivityTabUIC) uVar.b(activity).a(FinderActivityTabUIC.class);
        String string = null;
        sw0 sw0Var = (finderActivityTabUIC == null || (vr2Var = (vr2) finderActivityTabUIC.f11280w) == null) ? null : (sw0) vr2Var.getCustom(16);
        String strT = ah0.v.t(activity.getIntent().getLongExtra("key_activity_id", 0L));
        StringBuilder sb6 = new StringBuilder("[getPageParams] activityId:");
        sb6.append(strT);
        sb6.append(" templateType:");
        sb6.append((sw0Var == null || (hm6Var4 = (hm6) sw0Var.getCustom(26)) == null) ? null : Integer.valueOf(hm6Var4.getInteger(1)));
        sb6.append(" templateId:");
        sb6.append((sw0Var == null || (hm6Var3 = (hm6) sw0Var.getCustom(26)) == null) ? null : hm6Var3.getString(2));
        m2.j("FinderActivityReporter", sb6.toString(), null);
        l[] lVarArr = new l[11];
        lVarArr[0] = new l("ref_commentscene", Integer.valueOf(intExtra));
        lVarArr[1] = new l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5)));
        lVarArr[2] = new l("behaviour_session_id", al2VarJ3.getString(0));
        lVarArr[3] = new l("finder_context_id", al2VarJ3.getString(1));
        lVarArr[4] = new l("finder_tab_context_id", al2VarJ3.getString(2));
        lVarArr[5] = new l("tab_type", Integer.valueOf(activity.getIntent().getIntExtra("KEY_ENTER_MEDIA_TAB_TYPE", 0)));
        FinderActivityParticipateUIC finderActivityParticipateUIC = (FinderActivityParticipateUIC) uVar.b(activity).e(FinderActivityParticipateUIC.class);
        lVarArr[6] = new l("activity_enter_source", finderActivityParticipateUIC != null ? (String) ((n) finderActivityParticipateUIC.f96335u).getValue() : null);
        lVarArr[7] = new l("page_activityid", strT);
        lVarArr[8] = new l("template_type", (sw0Var == null || (hm6Var2 = (hm6) sw0Var.getCustom(26)) == null) ? null : Integer.valueOf(hm6Var2.getInteger(1)));
        if (sw0Var != null && (hm6Var = (hm6) sw0Var.getCustom(26)) != null) {
            string = hm6Var.getString(2);
        }
        lVarArr[9] = new l("templateid", string);
        lVarArr[10] = new l("page_activityname", activity.getIntent().getStringExtra("key_activity_name"));
        return c1.j(lVarArr);
    }
}
