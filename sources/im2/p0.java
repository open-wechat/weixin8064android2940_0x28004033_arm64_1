package im2;

import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import pp2.f5;

/* loaded from: classes9.dex */
public final class p0 extends pj0.d {

    /* renamed from: f */
    public final String f271012f;

    /* renamed from: g */
    public final String f271013g;

    /* renamed from: h */
    public String f271014h;

    /* renamed from: i */
    public final o0 f271015i;

    public p0(String coverPath) {
        kotlin.jvm.internal.o.g(coverPath, "coverPath");
        this.f271012f = coverPath;
        this.f271013g = "Finder.FinderUploadMediaCoverTask";
        this.f271014h = "";
        this.f271015i = new o0(this);
    }

    @Override // pj0.d
    public void a() {
        this.f271014h = "";
        String str = this.f271012f;
        if (!w6.k(str)) {
            b(pj0.u.f327775g);
            return;
        }
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_FinderUploadCoverImageTask";
        lVar.f214949f = this.f271015i;
        lVar.field_mediaId = z2.a(str);
        lVar.field_fullpath = str;
        lVar.field_thumbpath = str;
        lVar.field_talker = "";
        lVar.field_needStorage = true;
        lVar.field_fileType = 20304;
        lVar.field_appType = 251;
        lVar.field_priority = 2;
        lVar.field_bzScene = 2;
        lVar.N = ((to2.j) ((np2.e) d05.u.f207372a.e(f5.class).c(np2.e.class))).C3(np2.d.f313280e);
        lVar.A = 120;
        lVar.B = 300;
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
    }

    @Override // pj0.d
    public String d() {
        return this.f271012f;
    }
}
