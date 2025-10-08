package m61;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.widget.k0;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class m implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f302816d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f302817e;

    public m(j jVar, k0 k0Var) {
        this.f302817e = jVar;
        this.f302816d = k0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        HashMap map = new HashMap();
        map.put("confirm", Boolean.FALSE);
        map.put("cancel", Boolean.TRUE);
        j jVar = this.f302817e;
        this.f302816d.f86489b.remove(jVar.f302802n);
        jVar.f302795d.a(jVar.f302803o, jVar.f302809u.r("ok", map));
    }
}
