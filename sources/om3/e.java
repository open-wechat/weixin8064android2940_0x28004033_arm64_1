package om3;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;

/* loaded from: classes10.dex */
public final class e implements sm3.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f321039a;

    public e(com.tencent.mm.ipcinvoker.r rVar) {
        this.f321039a = rVar;
    }

    public void a(String str, String str2) {
        if (v9.f182561c) {
            m2.j("MicroMsg.Rtos.IPCASyncInvokeTask_GetLicenceInfo", "invoke GetLicenceInfo deviceId:%s json:%s", str, str2);
        } else {
            m2.j("MicroMsg.Rtos.IPCASyncInvokeTask_GetLicenceInfo", "invoke GetLicenceInfo deviceId:%s json:%s", str, x8.G1(str2));
        }
        Bundle bundle = new Bundle();
        bundle.putString("licence", str2);
        bundle.putString(TPDownloadProxyEnum.USER_DEVICE_ID, str);
        com.tencent.mm.ipcinvoker.r rVar = this.f321039a;
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
