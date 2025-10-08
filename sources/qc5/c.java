package qc5;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final List f335537a = new ArrayList();

    @Override // qc5.b
    public void a(rc5.d dVar) {
        if (dVar.f344357c != 0) {
            return;
        }
        String str = dVar.f344359e;
        if (TextUtils.isEmpty(str) || !"u:r:zygote:s0".equals(str)) {
            return;
        }
        String str2 = dVar.f344358d;
        if (TextUtils.isEmpty(str2) || "zygote".equals(str2) || "zygote64".equals(str2)) {
            return;
        }
        vc5.g.b("JavaProcessAnalyzer match : " + dVar.toString());
        ((ArrayList) this.f335537a).add(dVar);
    }

    @Override // qc5.b
    public boolean b() {
        return ((ArrayList) this.f335537a).size() > 0;
    }
}
