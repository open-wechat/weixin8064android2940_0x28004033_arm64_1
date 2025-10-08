package pa0;

import com.tencent.mm.sdk.platformtools.r4;
import gf5.vz;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class y1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vz f326107d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(vz vzVar, Continuation continuation) {
        super(2, continuation);
        this.f326107d = vzVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y1(this.f326107d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ta0.a0 a0Var = ta0.a0.f362758a;
        String filePath = this.f326107d.getFilePath();
        kotlin.jvm.internal.o.f(filePath, "getFilePath(...)");
        int iE = a0Var.e();
        r4 r4Var = ta0.a0.f362759b;
        String str = null;
        if (iE != 2 && r4Var.f(a0Var.a(filePath))) {
            String strT = r4Var.t(a0Var.a(filePath), "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingLocalFileUtil", "getAuthor cacheResult " + strT, null);
            return strT;
        }
        fo.d dVar = new fo.d();
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                dVar.setDataSource(filePath);
                String strExtractMetadata = dVar.extractMetadata(2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingLocalFileUtil", "getAuthor artist " + strExtractMetadata + ", cost " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                r4Var.A(a0Var.a(filePath), strExtractMetadata);
                dVar.release();
                str = strExtractMetadata;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingLocalFileUtil", "getAuthor ex " + e16.getMessage(), null);
                dVar.release();
            }
            return str;
        } catch (Throwable th6) {
            dVar.release();
            throw th6;
        }
    }
}
