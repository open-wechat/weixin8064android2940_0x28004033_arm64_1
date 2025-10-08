package h54;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.status.StatusStorageManager;
import gf5.m90;

/* loaded from: classes10.dex */
public final class l implements StatusStorageManager.cleanExpireDBCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final l f259206a = new l();

    @Override // com.tencent.wechat.aff.status.StatusStorageManager.cleanExpireDBCallback
    public final void complete(m90 m90Var) {
        m2.j("MicroMsg.TextStatus.StatusDBWrapper", "clean finish >> code: " + m90Var.f242260e + " result: " + m90Var.f242259d, null);
    }
}
