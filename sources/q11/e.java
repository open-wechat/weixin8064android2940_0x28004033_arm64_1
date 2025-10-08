package q11;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.h9;
import ht4.i0;
import ht4.l0;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class e extends gc1.e {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f332183e = {l0.getCreateSQLs(f.f332185y, "PredownloadIssueLaunchWxaAppResponse")};

    public e(i0 i0Var) {
        super(i0Var, f.f332185y, "PredownloadIssueLaunchWxaAppResponse", h9.f249908n);
    }

    public boolean x0(byte[] bArr, String str, List list, long j16, long j17) {
        if (x8.M0(bArr) || x8.K0(str)) {
            m2.j("MicroMsg.AppBrand.Predownload.DuplicateLaunchWxaAppCacheStorage", "setLaunchData, invalid input %s", str);
            return false;
        }
        if (x8.L0(list)) {
            m2.e("MicroMsg.AppBrand.Predownload.DuplicateLaunchWxaAppCacheStorage", "setLaunchData, appId %s, empty sceneList", str);
            return false;
        }
        Iterator it = list.iterator();
        boolean zUpdate = true;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            f fVar = new f();
            fVar.field_appId = str;
            fVar.field_scene = iIntValue;
            boolean z16 = get(fVar, new String[0]);
            fVar.field_launchProtoBlob = bArr;
            fVar.field_startTime = j16;
            fVar.field_endTime = j17;
            zUpdate &= z16 ? update(fVar, new String[0]) : insert(fVar);
        }
        m2.j("MicroMsg.AppBrand.Predownload.DuplicateLaunchWxaAppCacheStorage", "setLaunchData, appId %s, sceneList %d, setOk %b", str, Integer.valueOf(list.size()), Boolean.valueOf(zUpdate));
        return zUpdate;
    }
}
