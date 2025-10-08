package uk2;

import java.io.ByteArrayOutputStream;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b3 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f373614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f373615e;

    public b3(kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f373614d = c0Var;
        this.f373615e = continuation;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "fetchEcResource mediaId " + mediaId + " startRet " + i16 + " sceneResult " + gVar + " onlyCheckExist " + z16, null);
        Continuation continuation = this.f373615e;
        kotlin.jvm.internal.c0 c0Var = this.f373614d;
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "fetchEcResource skip fetch pag callback, sceneResult == null", null);
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            }
            return 0;
        }
        if (gVar.field_retCode == 0) {
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                Result.Companion companion2 = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            }
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.s("ShoppingUtil", "fetchEcResource skip fetch pag callback, fetch pag fail:" + gVar.field_retCode, null);
        if (!c0Var.f292771d) {
            c0Var.f292771d = true;
            Result.Companion companion3 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
