package rv2;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes12.dex */
public class u0 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f349977a;

    public u0(v0 v0Var) {
        this.f349977a = v0Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) {
        v0 v0Var = this.f349977a;
        if (!((HashSet) v0Var.f349985b).contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "onFinish, not in uploadingList, localId: %s", str);
            return;
        }
        ((HashSet) v0Var.f349985b).remove(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "success : %b, errCode: %d, localId : %s, mediaId : %s, mediaUrl : %s, thumbUrl: %s costTime: %d", Boolean.valueOf(z16), Integer.valueOf(i16), str, str2, str3, str4, Long.valueOf(System.currentTimeMillis() - x8.k1((Long) v0Var.f349986c.remove(str), System.currentTimeMillis())));
        iv4.a.a(new t0(this, z16, str, str2, str3, i16, str4));
    }
}
