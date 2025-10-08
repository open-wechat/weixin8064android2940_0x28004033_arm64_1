package g72;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import od2.f9;
import org.json.JSONException;
import r82.o2;
import tw4.t4;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class r implements t4 {

    /* renamed from: d */
    public final /* synthetic */ w f236569d;

    /* renamed from: e */
    public final /* synthetic */ sq1 f236570e;

    public r(w wVar, sq1 sq1Var) {
        this.f236569d = wVar;
        this.f236570e = sq1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        if (menuItem.getItemId() == 1) {
            w wVar = this.f236569d;
            wVar.getClass();
            StringBuilder sb6 = new StringBuilder("stop play song ");
            sq1 sq1Var = this.f236570e;
            sb6.append(sq1Var.f410093e);
            sb6.append(", name: ");
            sb6.append(sq1Var.f410100o.f412736d.f411871e);
            m2.j("LiveKtvVoiceSettingPanel", sb6.toString(), null);
            o2 o2Var = (o2) wVar.I.controller(o2.class);
            if (o2Var != null) {
                o2Var.S3(sq1Var, new s(wVar));
            }
            w.Q(wVar, 2, f9.f318162n, 2, sq1Var.f410100o.f412736d);
        }
    }
}
