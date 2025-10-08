package iz0;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import xv.z;

/* loaded from: classes7.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final g f275165a;

    /* renamed from: b, reason: collision with root package name */
    public final String f275166b;

    /* renamed from: c, reason: collision with root package name */
    public final String f275167c;

    /* renamed from: d, reason: collision with root package name */
    public final long f275168d;

    /* renamed from: e, reason: collision with root package name */
    public final dm.j f275169e = new f(this);

    public h(String str, g gVar) {
        this.f275168d = 0L;
        this.f275168d = System.currentTimeMillis();
        this.f275166b = str;
        this.f275165a = gVar;
        String strG = x8.K0(str) ? "" : rj.k.g(str.getBytes());
        this.f275167c = strG;
        m2.j("MicroMsg.Aa.AAImagUpload", "AAImagUpload imgPath:%s mediaId:%s", str, strG);
    }

    public boolean a() {
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_AAImagUpload";
        lVar.f214949f = this.f275169e;
        String str = this.f275167c;
        lVar.field_mediaId = str;
        lVar.field_fullpath = this.f275166b;
        lVar.field_thumbpath = "";
        lVar.field_fileType = 20301;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = true;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = mc.CTRL_INDEX;
        lVar.field_bzScene = 2;
        if (((wv.l) ((z) n0.c(z.class))).fa(lVar)) {
            return true;
        }
        m2.e("MicroMsg.Aa.AAImagUpload", "cdntra addSendTask failed. mediaId:%s", str);
        return false;
    }
}
