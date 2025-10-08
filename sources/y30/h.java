package y30;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import qr.e1;
import xv.w;

/* loaded from: classes7.dex */
public final class h implements ap4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l30.g f428881a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l30.d f428882b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ on4.d f428883c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l30.d f428884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f428885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l30.d f428886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f428887g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f428888h;

    public h(l30.g gVar, l30.d dVar, on4.d dVar2, l30.d dVar3, List list, l30.d dVar4, boolean z16, q qVar) {
        this.f428881a = gVar;
        this.f428882b = dVar;
        this.f428883c = dVar2;
        this.f428884d = dVar3;
        this.f428885e = list;
        this.f428886f = dVar4;
        this.f428887g = z16;
        this.f428888h = qVar;
    }

    @Override // ap4.f
    public void a(int i16, String str) {
        StringBuilder sb6 = new StringBuilder("parallelUploadImg[");
        l30.g gVar = this.f428881a;
        sb6.append(gVar.f295486a);
        sb6.append("] onUploadFailure errCode:");
        sb6.append(i16);
        sb6.append(" parallelUploadID:");
        sb6.append(str);
        m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", sb6.toString(), null);
        gVar.f295493h.put("up_parallel_task_ret", Integer.valueOf(i16));
        try {
            q qVar = this.f428888h;
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new l30.h(l30.i.f295508i, this.f428883c, gVar)));
        } catch (Throwable unused) {
        }
    }

    @Override // ap4.f
    public void b(float f16, long j16) {
    }

    @Override // ap4.f
    public void c(ap4.k kVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        on4.c cVarY;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        StringBuilder sb6 = new StringBuilder("parallelUploadImg[");
        l30.g gVar = this.f428881a;
        sb6.append(gVar.f295486a);
        sb6.append("] onUploadSuccess fileMd5:");
        sb6.append(kVar != null ? kVar.f8670c : null);
        m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", sb6.toString(), null);
        l30.d dVar = this.f428882b;
        dVar.f295470e = 0;
        on4.d dVar2 = this.f428883c;
        on4.a aVarO = dVar2.o();
        if (kVar == null || (str = kVar.f8670c) == null) {
            str = "";
        }
        aVarO.l0(str);
        on4.a aVarO2 = dVar2.o();
        if (kVar == null || (str2 = kVar.f8669b) == null) {
            str2 = "";
        }
        aVarO2.a0(str2);
        on4.a aVarO3 = dVar2.o();
        if (kVar == null || (str3 = kVar.f8668a) == null) {
            str3 = "";
        }
        aVarO3.d0(str3);
        dVar2.o().c0(w6.l(this.f428884d.f295472g));
        on4.a aVarO4 = dVar2.o();
        if (kVar == null || (str4 = kVar.f8669b) == null) {
            str4 = "";
        }
        aVarO4.R(str4);
        int i16 = gVar.f295491f;
        l30.d dVar3 = this.f428886f;
        if (i16 == 1) {
            for (l30.d dVar4 : this.f428885e) {
                if (dVar4.f295467b == l30.c.f295462h) {
                    on4.a aVarO5 = dVar2.o();
                    if (kVar == null || (str7 = kVar.f8668a) == null) {
                        str7 = "";
                    }
                    aVarO5.Y(str7);
                    dVar2.o().k0(w6.l(dVar3.f295472g));
                    on4.a aVarO6 = dVar2.o();
                    if (kVar == null || (str8 = kVar.f8668a) == null) {
                        str8 = "";
                    }
                    aVarO6.S(str8);
                    dVar2.o().g0(w6.l(dVar4.f295472g));
                    w wVar = (w) n0.c(w.class);
                    String str11 = dVar4.f295472g;
                    ((wv.a) wVar).getClass();
                    c3.Ka().getClass();
                    dVar.f295471f = CdnLogic.calcFileCrc32(w6.i(str11, false));
                    if (e1.a(dVar2)) {
                        on4.c cVarY2 = dVar2.o().y();
                        if (cVarY2 != null) {
                            if (kVar == null || (str10 = kVar.f8668a) == null) {
                                str10 = "";
                            }
                            cVarY2.x(str10);
                        }
                        on4.c cVarY3 = dVar2.o().y();
                        if (cVarY3 != null) {
                            if (kVar == null || (str9 = kVar.f8668a) == null) {
                                str9 = "";
                            }
                            cVarY3.w(str9);
                        }
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        on4.a aVarO7 = dVar2.o();
        if (kVar == null || (str5 = kVar.f8668a) == null) {
            str5 = "";
        }
        aVarO7.Y(str5);
        dVar2.o().k0(w6.l(dVar3.f295472g));
        dVar2.o().S("");
        dVar2.o().g0(0L);
        w wVar2 = (w) n0.c(w.class);
        String str12 = dVar3.f295472g;
        ((wv.a) wVar2).getClass();
        c3.Ka().getClass();
        dVar.f295471f = CdnLogic.calcFileCrc32(w6.i(str12, false));
        if (e1.a(dVar2) && (cVarY = dVar2.o().y()) != null) {
            if (kVar == null || (str6 = kVar.f8668a) == null) {
                str6 = "";
            }
            cVarY.w(str6);
        }
        if (this.f428887g) {
            dVar2.o().h0(w6.l(dVar3.f295473h));
        } else {
            dVar2.o().h0(0L);
        }
        if (dVar.f295466a) {
            dVar2.o().e0(dVar2.o().O());
            dVar2.o().Z(dVar2.o().Q());
            dVar2.o().b0(dVar2.o().K());
            dVar2.o().X(dVar2.o().G());
            if (gVar.f295491f == 1) {
                dVar2.o().W(dVar2.o().Q());
                dVar2.o().U(dVar2.o().G());
            } else {
                dVar2.o().W(0);
                dVar2.o().U(0);
            }
            dVar2.o().y0(0);
            dVar2.o().B0(0);
            dVar2.o().v0(0);
            dVar2.o().s0(0);
            dVar2.o().o0("");
            dVar2.o().u0("");
            dVar2.o().x0("");
            dVar2.o().A0("");
            dVar2.o().r0("");
            dVar2.o().w0(0L);
            dVar2.o().t0(0L);
            dVar2.o().p0(0L);
        }
        try {
            q qVar = this.f428888h;
            Result.Companion companion = Result.INSTANCE;
            ((r) qVar).resumeWith(Result.m311constructorimpl(new l30.h(l30.i.f295503d, dVar2, gVar)));
        } catch (Throwable unused) {
        }
    }
}
