package rv2;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class z2 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a */
    public final /* synthetic */ d3 f350040a;

    public z2(d3 d3Var) {
        this.f350040a = d3Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) {
        d3 d3Var = this.f350040a;
        if (!((HashSet) d3Var.f349793f).contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "onFinish, not in uploadingList, localId: %s", str);
            return;
        }
        ((HashSet) d3Var.f349793f).remove(str);
        long jCurrentTimeMillis = System.currentTimeMillis() - x8.k1((Long) d3Var.f349798k.remove(str), System.currentTimeMillis());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "success : %b, errCode: %d, localId : %s, mediaId : %s, mediaUrl : %s, costTime: %d", Boolean.valueOf(z16), Integer.valueOf(i16), str, str2, str3, Long.valueOf(jCurrentTimeMillis));
        if (d3Var.f349797j) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "uploadMediaFile, has cancel", null);
        } else {
            iv4.a.a(new y2(this, str, jCurrentTimeMillis, z16, str3, str4, i16));
        }
    }
}
