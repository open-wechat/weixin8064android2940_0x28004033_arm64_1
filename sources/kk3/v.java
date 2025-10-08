package kk3;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import d80.t1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f291006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f291007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f291008f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f291009g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f291010h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f291011i;

    public v(boolean z16, String str, String str2, boolean z17, boolean z18, boolean z19) {
        this.f291006d = z16;
        this.f291007e = str;
        this.f291008f = str2;
        this.f291009g = z17;
        this.f291010h = z18;
        this.f291011i = z19;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f291006d) {
            c0.f290904a.j(this.f291007e);
        }
        String str = this.f291008f;
        if (!w6.k(str)) {
            m2.j("MicroMsg.MediaFileUtil", "file is no exist >> " + str, null);
            return;
        }
        boolean zO = j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, true);
        m2.j("MicroMsg.MediaFileUtil", "videoState : " + zO + ' ', null);
        if (zO) {
            boolean z16 = this.f291009g;
            if (z16 || (!z16 && this.f291010h && this.f291011i)) {
                String strH = s63.d.h("mp4");
                if (!z16) {
                    strH = mt4.c.b("mp4");
                }
                m2.j("MicroMsg.MediaFileUtil", "auto save video :" + strH, null);
                ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).fa(a3.f181960a, str, strH);
                mt4.c.f(strH, a3.f181960a);
                ((t1) ((e80.t0) bv4.n0.c(e80.t0.class))).fa(str);
            }
        }
    }
}
