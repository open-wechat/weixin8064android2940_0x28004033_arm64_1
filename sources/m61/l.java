package m61;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.widget.k0;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f302814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f302815e;

    public l(j jVar, k0 k0Var) {
        this.f302815e = jVar;
        this.f302814d = k0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        HashMap map = new HashMap();
        map.put("confirm", Boolean.FALSE);
        map.put("cancel", Boolean.TRUE);
        dialogInterface.dismiss();
        j jVar = this.f302815e;
        this.f302814d.f86489b.remove(jVar.f302802n);
        jVar.f302795d.a(jVar.f302803o, jVar.f302809u.r("ok", map));
    }
}
