package hn3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import rd5.t0;

/* loaded from: classes4.dex */
public final class e implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final e f263451d = new e();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f263452e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f263453f = new HashMap();

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ScanServerConfigManager", "onSceneEnd errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ((t0) t0.f344539d).h(new c(n1Var, i16, i17, str), "ScanConfigSync");
    }
}
