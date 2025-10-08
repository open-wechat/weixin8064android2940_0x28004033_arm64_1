package ls0;

import com.tencent.maas.MJMaasCore;

/* loaded from: classes6.dex */
public final class b4 implements MJMaasCore.LoginParamsCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final b4 f299460a = new b4();

    @Override // com.tencent.maas.MJMaasCore.LoginParamsCallback
    public final MJMaasCore.LoginParams onGetLoginParams() {
        oh5.l lVar = (oh5.l) kotlinx.coroutines.l.f(null, new a4(null), 1, null);
        return new MJMaasCore.LoginParams((String) lVar.f319907d, (String) lVar.f319908e, MJMaasCore.LoginParams.LoginType.ThirdApp);
    }
}
