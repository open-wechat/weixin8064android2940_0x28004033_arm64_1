package ll4;

import android.app.Activity;
import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;
import dl4.q;
import fl4.u;
import fl4.y;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class a extends w implements u {
    @Override // fl4.w
    public void Cb(Activity activity, String str) {
        ((dl4.u) ((y) n0.c(y.class))).getClass();
        jl4.a aVarB = q.f214902c.b(str);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str2 = aVarB.field_WeAppUser;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str2;
        jxVar.f213337b = aVarB.field_WeAppPath;
        jxVar.f213339d = 1051;
        jxVar.f213338c = aVarB.field_WeAppDebugMode;
        jxVar.f213340e = String.format("%s:%s:%s:%s", (String) j1.u().d().l(2, null), aVarB.field_expId, aVarB.field_LabsAppId, Long.valueOf(System.currentTimeMillis() / 1000));
        startAppBrandUIFromOuterEvent.e();
    }

    @Override // fl4.w
    public String Yc(String str) {
        return null;
    }

    @Override // fl4.w
    public String p9(String str) {
        return null;
    }
}
