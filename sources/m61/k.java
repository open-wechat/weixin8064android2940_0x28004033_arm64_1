package m61;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.widget.k0;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wd1.b f302811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f302812e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f302813f;

    public k(j jVar, wd1.b bVar, k0 k0Var) {
        this.f302813f = jVar;
        this.f302811d = bVar;
        this.f302812e = k0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        HashMap map = new HashMap();
        map.put("confirm", Boolean.TRUE);
        map.put("cancel", Boolean.FALSE);
        j jVar = this.f302813f;
        if (jVar.f302800i) {
            map.put("content", this.f302811d.h());
        }
        this.f302812e.f86489b.remove(jVar.f302802n);
        jVar.f302795d.a(jVar.f302803o, jVar.f302809u.r("ok", map));
    }
}
