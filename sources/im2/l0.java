package im2;

import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public final class l0 extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final String f270999f;

    /* renamed from: g, reason: collision with root package name */
    public final String f271000g;

    /* renamed from: h, reason: collision with root package name */
    public String f271001h;

    /* renamed from: i, reason: collision with root package name */
    public String f271002i;

    /* renamed from: m, reason: collision with root package name */
    public dm.g f271003m;

    /* renamed from: n, reason: collision with root package name */
    public final k0 f271004n;

    public l0(String path, String userName) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f270999f = path;
        this.f271000g = "Finder.FinderUploadCryptoLiveCoverImageTask";
        this.f271001h = "";
        this.f271002i = "";
        this.f271004n = new k0(this);
    }

    @Override // pj0.d
    public void a() {
        String str = this.f270999f;
        if (!w6.k(str)) {
            b(pj0.u.f327775g);
            return;
        }
        dm.l lVar = new dm.l();
        lVar.f214949f = this.f271004n;
        lVar.field_mediaId = z2.a(str);
        lVar.field_fullpath = str;
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        lVar.field_thumbpath = w00.e.pb((w00.e) mVarC, str, null, 2, null);
        lVar.field_talker = "";
        lVar.field_needStorage = true;
        lVar.field_fileType = 20304;
        lVar.field_appType = 292;
        lVar.field_bzScene = 2;
        lVar.A = 60;
        lVar.B = 300;
        lVar.field_priority = 2;
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
    }

    @Override // pj0.d
    public String d() {
        return this.f270999f;
    }
}
