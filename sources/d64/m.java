package d64;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import e64.b0;
import e64.g2;
import e64.h2;
import kotlin.jvm.internal.o;
import oh5.f0;
import qr.c1;
import so3.r;
import wk5.n0;

/* loaded from: classes10.dex */
public final class m implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f208438a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f208439b;

    public m(long j16, n nVar) {
        this.f208438a = j16;
        this.f208439b = nVar;
    }

    public void a(int i16, boolean z16, dm.g gVar) {
        f0 f0Var;
        StringBuilder sb6 = new StringBuilder("onUploadEnd cost");
        sb6.append(System.currentTimeMillis() - this.f208438a);
        sb6.append(".errorCode");
        sb6.append(i16);
        sb6.append(",isOk");
        sb6.append(z16);
        sb6.append(",mediaType");
        n nVar = this.f208439b;
        b0 b0Var = nVar.f208440a.f219105d;
        sb6.append(b0Var != null ? Integer.valueOf(b0Var.f219017f) : null);
        sb6.append(",sceneResult");
        sb6.append(gVar);
        m2.j("MicroMsg.TextStatus.UploadTask", sb6.toString(), null);
        g2 postInfo = nVar.f208440a;
        if (z16 && gVar != null) {
            String str = gVar.field_fileUrl;
            if (!(str == null || n0.K(str))) {
                String str2 = gVar.field_thumbUrl;
                if (!(str2 == null || n0.K(str2))) {
                    b0 b0Var2 = postInfo.f219105d;
                    b0Var2.f219019h = gVar.field_fileUrl;
                    b0Var2.f219021m = gVar.field_thumbUrl;
                    v.V(new a(new b(postInfo)));
                    return;
                }
            }
        }
        j jVar = j.f208434a;
        o.g(postInfo, "postInfo");
        m2.j("MicroMsg.TextStatus.UploadManager", "makeCdnFail " + jVar.a(postInfo), null);
        postInfo.f219110i = postInfo.f219110i + 1;
        jVar.g(postInfo);
        String str3 = postInfo.f219115q;
        if (str3 != null) {
            ((r) ((c1) bv4.n0.c(c1.class))).fa(8, "StatusTextPost_".concat(str3), h2.class, new f64.l(str3, 2L, "", ""));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("MicroMsg.TextStatus.tsReport", "postReport: cliPostID is null", null);
        }
        jVar.f(postInfo);
    }
}
