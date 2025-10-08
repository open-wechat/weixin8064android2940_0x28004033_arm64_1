package sm3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import gl.d4;

/* loaded from: classes10.dex */
public final class j implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f357504d;

    public j(l lVar) {
        this.f357504d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        l lVar = this.f357504d;
        String str = lVar.f357507e;
        String str2 = lVar.f357508f;
        if (x8.K0(str2) && x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "handleStartUpCheck mac:%s username:%s", str, str2);
        Bundle bundle = new Bundle();
        bundle.putString(TPDownloadProxyEnum.USER_MAC, str);
        bundle.putString(d4.COL_USERNAME, str2);
        d0.d(z9.f182653e, bundle, om3.i.class, new g(lVar));
    }
}
