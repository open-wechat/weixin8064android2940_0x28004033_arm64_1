package pe0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lpe0/g;", "Lct4/f0;", "Liu0/b;", "Liu0/c;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "imageloader-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class g extends ct4.f0<iu0.b, iu0.c> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(ct4.z zVar, ft4.b bVar, Continuation continuation) {
        iu0.b bVar2 = (iu0.b) bVar;
        h hVar = (h) zVar.d("Common_HttpParams");
        if (hVar == null) {
            return new iu0.c(bVar2.f272445b, bVar2.f272446c, null, 4, null);
        }
        k kVar = (k) zVar.d("Common_BitmapOptions");
        yu0.b bVarB = new com.tencent.mm.modelimage.loader.impr.c().b(hVar.f326705a, kVar != null ? kVar.f326719i : 0L);
        if (bVarB == null) {
            return new iu0.c(bVar2.f272445b, bVar2.f272446c, null, 4, null);
        }
        int i16 = bVarB.f439712a;
        byte[] bArr = bVarB.f439714c;
        if (!(i16 == 0 && bArr != null)) {
            bVarB = null;
        }
        if (bVarB != null) {
            m2.j("MicroMsg.CommonHttpLoadDataFromRemotePPC", "loadFromNetWork writeResult:" + w6.S(bVar2.f272446c, bVarB.f439714c), null);
        }
        return new iu0.c(bVar2.f272445b, bVar2.f272446c, bArr);
    }
}
