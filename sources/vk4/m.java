package vk4;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import hu0.x1;
import java.util.HashMap;
import java.util.Map;
import nt0.w1;

/* loaded from: classes6.dex */
public class m {

    /* renamed from: d */
    public String f384065d;

    /* renamed from: e */
    public String f384066e;

    /* renamed from: a */
    public final k f384062a = new k(this, null);

    /* renamed from: b */
    public final Map f384063b = new HashMap();

    /* renamed from: c */
    public final androidx.lifecycle.j0 f384064c = new androidx.lifecycle.j0();

    /* renamed from: f */
    public l f384067f = l.NONE;

    public void a(String str, String str2) {
        this.f384065d = str2;
        this.f384066e = str;
        this.f384067f = l.LOADING;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = x1.b("vestacountavatar", jCurrentTimeMillis, w1.h().h1(), String.valueOf(jCurrentTimeMillis));
        ((HashMap) this.f384063b).put(strB == null ? "" : strB, str);
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_VestImgUploadEngine";
        lVar.f214949f = this.f384062a;
        lVar.field_mediaId = strB;
        lVar.field_fullpath = str;
        lVar.field_fileType = CdnLogic.kMediaTypeSmartHwPage;
        lVar.field_priority = 1;
        lVar.field_needStorage = true;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 200;
        lVar.field_bzScene = 2;
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar)) {
            return;
        }
        m2.e("MicroMsg.VestImgUploadEngine", "hy: cdntra addSendTask failed. clientid:%s", strB);
        this.f384067f = l.FAIL;
    }
}
