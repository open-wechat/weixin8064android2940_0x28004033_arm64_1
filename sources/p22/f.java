package p22;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.y0;
import d05.z;
import fk2.f3;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes2.dex */
public final class f implements y0 {

    /* renamed from: d */
    public final /* synthetic */ h f323764d;

    public f(h hVar) {
        this.f323764d = hVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("click_option", "cancel");
        bv4.m mVarC = n0.c(f3.class);
        o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        AppCompatActivity context = this.f323764d.f441035d;
        o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a(context).a(jz.class) : null;
        f3.Ma(f3Var, 1, "poi_detail_panel", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
    }
}
