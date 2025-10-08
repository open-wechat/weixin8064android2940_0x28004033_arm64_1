package iv2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a)) {
            return;
        }
        g gVar = new g(this);
        h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
        Context context = a3.f181960a;
        String string = context.getString(R.string.fax);
        String strA = po4.a.a();
        ((g70.f) iVar).getClass();
        RequestFloatWindowPermissionDialog.J6(context, string, gVar, true, strA);
    }
}
