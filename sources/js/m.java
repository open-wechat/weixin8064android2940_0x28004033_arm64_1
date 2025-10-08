package js;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class m implements ap4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f283320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g73.f f283321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f283322c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f283323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bn4.b f283324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f283325f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ro4.e f283326g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f283327h;

    public m(a0 a0Var, g73.f fVar, kotlinx.coroutines.q qVar, String str, bn4.b bVar, com.tencent.mm.pluginsdk.model.app.d dVar, ro4.e eVar, long j16) {
        this.f283320a = a0Var;
        this.f283321b = fVar;
        this.f283322c = qVar;
        this.f283323d = str;
        this.f283324e = bVar;
        this.f283325f = dVar;
        this.f283326g = eVar;
        this.f283327h = j16;
    }

    @Override // ap4.f
    public void a(int i16, String str) {
        StringBuilder sb6 = new StringBuilder();
        a0 a0Var = this.f283320a;
        sb6.append(a0Var.j());
        sb6.append(" parallelUploadFile onUploadFailure errCode:");
        sb6.append(i16);
        sb6.append(" parallelUploadID:");
        sb6.append(str);
        m2.j("MicroMsg.AppMsg.SendFileTask", sb6.toString(), null);
        try {
            a0Var.f283259i.f283269h.put("send_parallel_upload_ret", Integer.valueOf(i16));
            kotlinx.coroutines.q qVar = this.f283322c;
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(-520022));
        } catch (Throwable unused) {
        }
    }

    @Override // ap4.f
    public void b(float f16, long j16) {
        a0 a0Var = this.f283320a;
        Integer numH = i73.c.h(a0Var, false, 1, null);
        if (numH == null) {
            if (a0Var.f268039f == i73.o.f268064g) {
                a0Var.H(((j16 / this.f283327h) * 50.0f) + 40.0f, true);
                return;
            }
            return;
        }
        kotlinx.coroutines.q qVar = this.f283322c;
        numH.intValue();
        ro4.e eVar = this.f283326g;
        ap4.a aVar = ((ap4.e) eVar).f8621a;
        if (aVar != null ? aVar.f8596t : false) {
            m2.j("MicroMsg.AppMsg.SendFileTask", a0Var.j() + " onUploadProgress cancel and stop upload", null);
            ((ap4.e) eVar).f();
            try {
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(-510001));
            } catch (Throwable unused) {
            }
        }
        numH.intValue();
    }

    @Override // ap4.f
    public void c(ap4.k kVar) {
        int iG;
        StringBuilder sb6 = new StringBuilder();
        a0 a0Var = this.f283320a;
        sb6.append(a0Var.j());
        sb6.append(" parallelUploadFile onUploadSuccess fileMd5:");
        sb6.append(kVar != null ? kVar.f8670c : null);
        sb6.append(" msgId:");
        g73.f fVar = this.f283321b;
        sb6.append(fVar.getLong(fVar.f236587d + 0));
        sb6.append(" talker:");
        sb6.append(fVar.getString(fVar.f236587d + 3));
        m2.j("MicroMsg.AppMsg.SendFileTask", sb6.toString(), null);
        if (kVar != null) {
            dm.g gVar = new dm.g();
            gVar.field_aesKey = kVar.f8669b;
            gVar.field_fileId = kVar.f8668a;
            gVar.field_filemd5 = kVar.f8670c;
            gVar.field_fileLength = kVar.f8671d;
            ((wv.a) ((xv.w) n0.c(xv.w.class))).getClass();
            c3.Ka().getClass();
            gVar.field_filecrc = CdnLogic.calcFileCrc32(w6.i(this.f283323d, false));
            iG = a0Var.G(gVar, this.f283324e, this.f283325f);
        } else {
            iG = -520009;
        }
        kotlinx.coroutines.q qVar = this.f283322c;
        try {
            if (iG != 0) {
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Integer.valueOf(iG)));
            } else {
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(0));
            }
        } catch (Throwable unused) {
        }
    }
}
