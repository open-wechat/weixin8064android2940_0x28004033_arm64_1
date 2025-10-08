package ne3;

import android.text.TextUtils;
import com.tencent.mm.plugin.performance.diagnostic.d;
import com.tencent.mm.plugin.performance.diagnostic.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Map;

/* loaded from: classes11.dex */
public class a extends f {

    /* renamed from: l, reason: collision with root package name */
    public final String f310798l;

    /* renamed from: m, reason: collision with root package name */
    public final String f310799m;

    /* renamed from: n, reason: collision with root package name */
    public final String f310800n;

    public a(d dVar) {
        super(dVar);
        this.f310798l = dVar.b() + ".$hook";
        this.f310799m = dVar.b() + ".$ignore";
        this.f310800n = dVar.b() + ".$thread";
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.f
    public void a(Map map) {
        super.a(map);
        String str = this.f310798l;
        String str2 = (String) map.get(str);
        if (TextUtils.isEmpty(str2)) {
            m2.e("MicroMsg.PthreadHookConfigStg", "ERROR(PthreadHook): hook regex is blank", null);
            return;
        }
        String str3 = this.f310799m;
        String str4 = (String) map.get(str3);
        String str5 = this.f310800n;
        String str6 = (String) map.get(str5);
        r4 r4Var = this.f144119a;
        r4Var.A(str, str2);
        r4Var.A(str3, str4);
        r4Var.A(str5, str6);
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.f
    public long c() {
        return -1L;
    }
}
