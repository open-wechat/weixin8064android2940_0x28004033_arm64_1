package tf3;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.r0;
import java.util.ArrayList;
import java.util.Collections;
import mx0.d0;
import mx0.e0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class e implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f364257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d3 f364258b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f364259c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f364260d;

    public e(e0 e0Var, d3 d3Var, d0 d0Var, Context context) {
        this.f364257a = e0Var;
        this.f364258b = d3Var;
        this.f364259c = d0Var;
        this.f364260d = context;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        String strOptString;
        e0 e0Var = this.f364257a;
        try {
            strOptString = new JSONObject(e0Var.f307433e).optString("mailto");
        } catch (JSONException e16) {
            m2.n("MicroMsg.Profile.OpenIMProfileLogic", e16, "loadProfile", new Object[0]);
            strOptString = "";
        }
        g0.INSTANCE.c(15319, this.f364258b.V0(), Integer.valueOf(e0Var.f307432d), this.f364259c.f307427a);
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:" + strOptString));
        try {
            Context context = this.f364260d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/profile/logic/OpenIMProfileLogic$3", "onPreferenceClick", "(Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/profile/logic/OpenIMProfileLogic$3", "onPreferenceClick", "(Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        } catch (Exception e17) {
            m2.e("MicroMsg.Profile.OpenIMProfileLogic", "onPreferenceClick OPENIM_ACTION_OPEN_MAIL_BOX Exception:%s %s", e17.getClass().getSimpleName(), e17.getMessage());
            return true;
        }
    }
}
