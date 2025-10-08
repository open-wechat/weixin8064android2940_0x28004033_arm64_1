package h25;

import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;

/* loaded from: classes3.dex */
public final class m implements a53.o {

    /* renamed from: a, reason: collision with root package name */
    public final l43.k f258590a;

    /* renamed from: b, reason: collision with root package name */
    public final a53.o f258591b;

    public m(l43.k info, k43.l legoUIC, a53.o oVar) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(legoUIC, "legoUIC");
        this.f258590a = info;
        this.f258591b = oVar;
    }

    @Override // a53.o
    public void a(a53.q type, String userName) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(userName, "userName");
        a53.o oVar = this.f258591b;
        if (oVar != null) {
            oVar.a(type, userName);
        }
    }

    @Override // a53.o
    public void b(a53.q type) {
        kotlin.jvm.internal.o.g(type, "type");
        a53.o oVar = this.f258591b;
        if (oVar != null) {
            oVar.b(type);
        }
        if (l.f258589a[type.ordinal()] == 1) {
            GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
            galleryTranslateReportStruct.f55481e = 3L;
            galleryTranslateReportStruct.f55482f = 5L;
            b53.i iVarD = this.f258590a.d();
            if (iVarD != null) {
                galleryTranslateReportStruct.q(iVarD.f12680b);
                galleryTranslateReportStruct.p(iVarD.f12681c);
            }
            galleryTranslateReportStruct.k();
        }
    }
}
