package fs4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f233218a = new j();

    public final void a(boolean z16) {
        m2.j("MicroMsg.ImageQueryReportProvider", "reportAllImageDone >> " + z16 + ", " + yo.o.f438023a, null);
        if (yo.o.f438023a) {
            return;
        }
        k.f233235q = z16 ? 1 : 2;
    }

    public final void b(boolean z16) {
        m2.j("MicroMsg.ImageQueryReportProvider", "reportImageDone >> " + z16 + ", " + yo.o.f438023a, null);
        if (yo.o.f438023a) {
            return;
        }
        k.f233227i = z16 ? 1 : 2;
    }

    public final void c(int i16) {
        m2.j("MicroMsg.ImageQueryReportProvider", "reportInternalReport >> " + i16 + ", " + yo.o.f438023a, null);
        if (yo.o.f438023a) {
            return;
        }
        k.f233219a.c(i16);
    }

    public final void d(int i16) {
        m2.j("MicroMsg.ImageQueryReportProvider", "reportSearchAllNum >> " + i16 + ",  " + yo.o.f438023a, null);
        if (yo.o.f438023a) {
            return;
        }
        m2.j("MicroMsg.ImageQueryReporter", "setSearchImageCnt >> " + i16 + ' ' + k.f233224f, null);
        if (k.f233224f.length() == 0) {
            return;
        }
        k.f233230l = i16;
    }

    public final void e(int i16) {
        m2.j("MicroMsg.ImageQueryReportProvider", "reportSearchPeopleAllNum >> " + i16 + ",  " + yo.o.f438023a, null);
        if (yo.o.f438023a) {
            return;
        }
        m2.j("MicroMsg.ImageQueryReporter", "setSearchPeopleImageCnt >> " + i16 + ' ' + k.f233224f, null);
        if (k.f233224f.length() == 0) {
            return;
        }
        k.f233231m = i16;
    }

    public final void f(int i16, int i17) {
        m2.j("MicroMsg.ImageQueryReportProvider", "reportSubTabClick >> " + i16 + ", " + i17 + ", " + yo.o.f438023a, null);
        if (!yo.o.f438023a) {
            k.f233233o = i16;
            k.f233219a.c(i17);
            return;
        }
        int i18 = i16 - 1;
        if (yo.p.f438033b != null) {
            m2.j("MicroMsg.ImageQueryComposeOp", "ftsSubTabClickReport >> " + i18, null);
            bz4.a aVar = bz4.a.f18829a;
            m2.j("MicroMsg.FTSMultiReporter", "setCurrentSubType >> " + i18, null);
            bz4.a.f18835g = i18;
            aVar.e(6);
        }
    }

    public final void g(int i16) {
        m2.j("MicroMsg.ImageQueryReportProvider", "reportTecSearchImageNum >> " + i16 + ", " + yo.o.f438023a, null);
        if (yo.o.f438023a) {
            return;
        }
        l.f233258s = i16;
    }
}
