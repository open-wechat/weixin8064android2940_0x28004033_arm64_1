package ae3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import oh5.f0;
import wq4.qh6;

/* loaded from: classes12.dex */
public final class i implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2714a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2715b;

    public i(String str, String str2) {
        this.f2714a = str;
        this.f2715b = str2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        byte[] bArrInitialProtobufBytes;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        t tVar = t.f2739a;
        String str = this.f2714a;
        Integer numValueOf = Integer.valueOf(fVar.f66521b);
        String str2 = fVar.f66522c;
        qh6 qh6Var = (qh6) fVar.f66523d;
        tVar.c("uploadonlineopenresource", str, numValueOf, str2, (qh6Var == null || (bArrInitialProtobufBytes = qh6Var.initialProtobufBytes()) == null) ? null : Integer.valueOf(bArrInitialProtobufBytes.length));
        m2.j("MicroMsg.PalmPrintLogic", "[doUploadFailResult] cgi resp: " + fVar, null);
        String str3 = this.f2715b;
        if (str3 == null || str3.length() == 0) {
            m2.e("MicroMsg.PalmPrintHelper", "[deleteFile] error, path is empty!", null);
        } else if (w6.k(str3)) {
            w6.h(str3);
        } else {
            m2.e("MicroMsg.PalmPrintHelper", "[deleteFile] error, file is not exits, path: " + str3 + '!', null);
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            m2.e("MicroMsg.PalmPrintLogic", "[doUploadFailResult] cgi failed, errCode: " + fVar.f66521b, null);
        }
        return f0.f319900a;
    }
}
