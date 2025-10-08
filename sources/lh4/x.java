package lh4;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x f298238d = new x();

    public x() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        kh4.n nVar = kh4.w.f289556y;
        ih4.i iVar = ih4.i.f270105a;
        oh5.g gVar = ih4.i.f270108d;
        boolean z16 = ((Number) ((oh5.n) gVar).getValue()).intValue() == 1;
        String str = null;
        if (((Number) ((oh5.n) gVar).getValue()).intValue() == 1) {
            w8 w8VarA = iVar.a("wx97b7aebac2183fd2", 2);
            if (w8VarA != null) {
                str = w8VarA.field_pkgPath;
            }
        } else if (!x8.K0("wx97b7aebac2183fd2")) {
            w8 w8VarA2 = iVar.a("wx97b7aebac2183fd2", 0);
            if (w8VarA2 == null) {
                m2.j("MicroMsg.WebCanvasPackageDownManager", "geReleasePkgPath pkgInfo is null", null);
            } else if (w6.k(w8VarA2.field_pkgPath)) {
                ((r4) ((oh5.n) ih4.i.f270107c).getValue()).x("LastUseVersion_".concat("wx97b7aebac2183fd2"), w8VarA2.field_version);
                iVar.b("wx97b7aebac2183fd2", w8VarA2.field_version);
                str = w8VarA2.field_pkgPath;
            } else {
                m2.j("MicroMsg.WebCanvasPackageDownManager", "geReleasePkgPath pkgInfo " + w8VarA2.field_pkgPath + " not exist", null);
            }
        }
        return kh4.n.b(nVar, nVar.a("prefetcher.wspkg", z16, str, "wx97b7aebac2183fd2"), w.f298237d, null, false, 12, null);
    }
}
