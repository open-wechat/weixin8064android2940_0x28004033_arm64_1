package im2;

import b32.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes9.dex */
public final class j0 extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final String f270983f;

    /* renamed from: g, reason: collision with root package name */
    public final String f270984g;

    /* renamed from: h, reason: collision with root package name */
    public final String f270985h;

    /* renamed from: i, reason: collision with root package name */
    public final i0 f270986i;

    public j0(String path, String userName) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f270983f = path;
        this.f270984g = userName;
        this.f270985h = "Finder.FinderUploadCoverImageTask";
        this.f270986i = new i0(this);
    }

    public static final void e(j0 j0Var, String str, boolean z16) {
        j0Var.getClass();
        m2.j(j0Var.f270985h, "updateContact " + str + ", " + z16, null);
        b32.g gVar = b32.h.f11556a;
        s1 s1VarB = gVar.b(j0Var.f270984g);
        if (s1VarB != null) {
            if (z16) {
                j1.u().d().x(y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, "");
            } else {
                j1.u().d().x(y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, "");
            }
            gVar.o(s1VarB);
        }
    }

    @Override // pj0.d
    public void a() {
        String str = this.f270983f;
        if (!w6.k(str)) {
            b(pj0.u.f327775g);
            return;
        }
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_FinderUploadCoverImageTask";
        lVar.f214949f = this.f270986i;
        lVar.field_mediaId = z2.a(str);
        lVar.field_fullpath = str;
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        lVar.field_thumbpath = w00.e.pb((w00.e) mVarC, str, null, 2, null);
        lVar.field_talker = "";
        lVar.field_needStorage = true;
        lVar.field_fileType = 20201;
        lVar.field_appType = 100;
        lVar.field_bzScene = 1;
        lVar.A = 60;
        lVar.B = 300;
        lVar.field_priority = 2;
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
    }

    @Override // pj0.d
    public String d() {
        return this.f270983f;
    }
}
