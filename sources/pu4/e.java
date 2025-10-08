package pu4;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sticker.loader.StickerLoadInfo;
import rg0.j1;
import wq4.dw3;
import wq4.fw3;
import wq4.p83;
import xv.z;

/* loaded from: classes10.dex */
public final class e extends o implements u0 {

    /* renamed from: h, reason: collision with root package name */
    public final String f330797h;

    /* renamed from: i, reason: collision with root package name */
    public final dm.l f330798i;

    /* renamed from: m, reason: collision with root package name */
    public String f330799m;

    /* renamed from: n, reason: collision with root package name */
    public String f330800n;

    /* renamed from: o, reason: collision with root package name */
    public int f330801o;

    /* renamed from: p, reason: collision with root package name */
    public ru4.a f330802p;

    /* renamed from: q, reason: collision with root package name */
    public final String f330803q;

    /* renamed from: r, reason: collision with root package name */
    public final String f330804r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(StickerLoadInfo info) {
        super(info);
        kotlin.jvm.internal.o.g(info, "info");
        this.f330797h = "MicroMsg.StickerTask";
        this.f330799m = info.f183207f;
        this.f330800n = info.f183208g;
        this.f330801o = info.f183209h;
        this.f330803q = i.f330806a.b(info.f183206e);
        this.f330804r = i.f330809d + info.f183206e;
        dm.l lVar = new dm.l();
        this.f330798i = lVar;
        lVar.f214947d = "task_StickerFileIdTask";
        lVar.f214949f = new d(this);
    }

    @Override // pj0.d
    public void a() {
        StickerLoadInfo stickerLoadInfo = this.f330818f;
        boolean z16 = stickerLoadInfo.f183206e.length() == 0;
        String str = this.f330797h;
        if (z16) {
            m2.s(str, "call: lensId is " + stickerLoadInfo.f183206e, null);
            e(false);
            return;
        }
        ou4.g gVar = ou4.j.f322567l;
        String str2 = this.f330803q;
        if (gVar.a(str2)) {
            m2.j(str, "call: file exists " + str2, null);
            e(true);
            return;
        }
        if (!(this.f330799m.length() == 0)) {
            if (!(this.f330800n.length() == 0)) {
                f();
                return;
            }
        }
        this.f330802p = new ru4.a();
        j1.n().f345592b.a(3903, this);
        j1.n().f345592b.g(this.f330802p);
    }

    @Override // pj0.d
    public String d() {
        return this.f330818f.f183206e;
    }

    @Override // pu4.o
    public void e(boolean z16) {
        m2.j(this.f330797h, "onResult: " + z16, null);
        super.e(z16);
    }

    public final void f() {
        if (!(this.f330799m.length() == 0)) {
            if (!(this.f330800n.length() == 0)) {
                dm.l lVar = this.f330798i;
                lVar.field_fileType = 5;
                lVar.field_needStorage = true;
                lVar.field_mediaId = "lensInfo_" + this.f330818f.f183206e;
                lVar.field_fileId = this.f330799m;
                lVar.field_aesKey = this.f330800n;
                lVar.field_totalLen = this.f330801o;
                lVar.field_fullpath = this.f330804r;
                ((wv.l) ((z) n0.c(z.class))).aa(lVar);
                return;
            }
        }
        e(false);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        p83 p83Var;
        fw3 fw3Var;
        fw3 fw3Var2;
        fw3 fw3Var3;
        if (kotlin.jvm.internal.o.b(n1Var, this.f330802p)) {
            j1.n().f345592b.s(3903, this);
            ru4.a aVar = this.f330802p;
            String str2 = null;
            if (aVar != null) {
                com.tencent.mm.protobuf.f fVar = aVar.f349697e.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetLensInfoResponse");
                p83Var = (p83) fVar;
            } else {
                p83Var = null;
            }
            int i18 = 0;
            if (i16 != 0 || i17 != 0 || p83Var == null) {
                e(false);
                return;
            }
            dw3 dw3Var = p83Var.f407184d;
            String str3 = (dw3Var == null || (fw3Var3 = dw3Var.f397708h) == null) ? null : fw3Var3.f399448d;
            if (str3 == null) {
                str3 = "";
            }
            this.f330799m = str3;
            if (dw3Var != null && (fw3Var2 = dw3Var.f397708h) != null) {
                str2 = fw3Var2.f399449e;
            }
            this.f330800n = str2 != null ? str2 : "";
            if (dw3Var != null && (fw3Var = dw3Var.f397708h) != null) {
                i18 = fw3Var.f399450f;
            }
            this.f330801o = i18;
            f();
        }
    }
}
