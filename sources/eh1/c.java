package eh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.n1;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class c implements n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f221318a;

    public c(String str) {
        this.f221318a = str;
    }

    @Override // com.tencent.wechat.aff.affroam.n1
    public final void complete(int i16) throws JSONException {
        StringBuilder sb6 = new StringBuilder("on connectInfo gotten, deviceId=");
        String deviceId = this.f221318a;
        sb6.append(deviceId);
        sb6.append(", ret=");
        sb6.append(i16);
        m2.j("MicroMsg.RoamBackup.AppBrandJsApiRoamApiHandler", sb6.toString(), null);
        i iVar = i.f221325a;
        o.f(deviceId, "$deviceId");
        iVar.b(deviceId, i16 == 0);
    }
}
