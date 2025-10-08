package o14;

import android.app.Activity;
import android.content.DialogInterface;
import bu0.z;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.sport.model.t;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.tools.u0;
import java.io.IOException;
import org.json.JSONException;
import rg0.j1;
import vj.o;
import vj.r6;

/* loaded from: classes7.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f315946d;

    public b(c cVar) {
        this.f315946d = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws JSONException, IOException {
        c cVar = this.f315946d;
        o oVarB = z.b(cVar.f315949e.h1());
        r6 r6Var = (r6) n0.c(r6.class);
        Activity activity = (Activity) cVar.f315948d;
        d3 d3Var = cVar.f315949e;
        ((f7) r6Var).getClass();
        u0.a(oVarB, activity, d3Var, false, 0);
        cVar.a();
        t.b(false);
        l3.Ma().R0(j1.b().k());
    }
}
